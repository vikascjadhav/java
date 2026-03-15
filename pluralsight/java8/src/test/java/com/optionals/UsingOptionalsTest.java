package com.optionals;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Unit tests for UsingOptionals.
 */
public class UsingOptionalsTest {

    @Test
    public void testOptionalExamples() {
        // Redirect System.out
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        UsingOptionals.main(new String[]{});

        // Reset System.out
        System.setOut(System.out);

        // Check that the output contains expected optional examples
        String output = outContent.toString();
        assertTrue(output.contains("Optional Example"));
        assertTrue(output.contains("Optional.isPresent()"));
        assertTrue(output.contains("Optional.orElse()"));
    }
}