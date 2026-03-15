package com.practice.java8;

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Unit tests for ParallelStream.
 */
public class ParallelStreamTest {

    @Test
    public void testParallelStreamPerformance() {
        // Redirect System.out
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        ParallelStream.main(new String[]{});

        // Reset System.out
        System.setOut(System.out);

        // Check that the output is as expected
        String[] lines = outContent.toString().split("\\r?\\n");
        List<String> expected = Arrays.asList("Parallel Stream Example", "Sequential Stream Example", "Parallel Stream Result", "Sequential Stream Result");

        assertEquals(expected.size(), lines.length);
        for (int i = 0; i < lines.length; i++) {
            assertEquals(expected.get(i), lines[i]);
        }
    }
