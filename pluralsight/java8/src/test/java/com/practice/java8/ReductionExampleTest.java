package com.practice.java8;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Unit tests for ReductionExample.
 */
public class ReductionExampleTest {

    @Test
    public void testReductionOperations() {
        // Redirect System.out
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        ReductionExample.main(new String[]{});

        // Reset System.out
        System.setOut(System.out);

        // Check that the output contains expected reduction results
        String output = outContent.toString();
        assertTrue(output.contains("sum of element"));
        assertTrue(output.contains("min elemen"));
        assertTrue(output.contains("30")); // sum of 10 + 20
        assertTrue(output.contains("Optional[10]")); // min of 10, 20
    }
}