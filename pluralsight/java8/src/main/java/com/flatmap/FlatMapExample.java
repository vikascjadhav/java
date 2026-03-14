
package com.flatmap;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class FlatMapExample {

    public static void main(String[] args) throws IOException {
        // Define the directory containing the text files
        Path filesDir = Paths.get("src/main/java/com/flatmap/files");

        // Create a stream of file paths for the three Tom Sawyer files
        Stream<Path> filePaths = Stream.of("TomSawyer01.txt", "TomSawyer02.txt", "TomSawyer03.txt")
                .map(filesDir::resolve);

        // Read all lines from all files into a single stream of lines
        // Files.lines() returns a stream that should be closed, but since we're chaining operations,
        // the streams will be closed when the terminal operation (count()) is executed
        Stream<String> allLines = filePaths.flatMap(path -> {
            try {
                return Files.lines(path);
            } catch (IOException e) {
                // In case of IO error, return empty stream to continue processing
                return Stream.<String>empty();
            }
        });

        // Function to split a line into words using space as delimiter
        Function<String, Stream<String>> lineSplitter = line -> Pattern.compile(" ").splitAsStream(line);

        // Process the stream: split lines into words, convert to uppercase,
        // filter words with length >= 4, remove duplicates, and count them
        long wordCount = allLines
                .flatMap(lineSplitter)  // Flatten each line into individual words
                .map(String::toUpperCase)  // Convert each word to uppercase
                .filter(word -> word.length() >= 4)  // Keep only words with 4 or more characters
                .distinct()  // Remove duplicate words
                .count();  // Count the remaining unique words

        // Print the result
        System.out.println("Number of unique words with 4+ characters: " + wordCount);
    }
}
