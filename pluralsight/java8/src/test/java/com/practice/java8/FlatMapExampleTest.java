package com.practice.java8;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

/**
 * Unit tests for FlatMapExample.
 */
public class FlatMapExampleTest {

    @Test
    public void testMainFlattensList() {
        // Redirect System.out
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        FlatMapExample.main(new String[]{});

        // Reset System.out
        System.setOut(System.out);

        // Parse the output
        String[] lines = outContent.toString().split("\\r?\\n");
        List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5, 6, 3, 4, 5, 7, 8);

        assertEquals(expected.size(), lines.length);

        for (int i = 0; i < lines.length; i++) {
            if (lines[i].isEmpty()) {
                // Skip empty lines (could be at the end if newline at end)
                continue;
            }
            assertEquals(expected.get(i).toString(), lines[i]);
        }
    }
}