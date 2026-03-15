package com.practice.java8;

import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Unit test for simple App.
 */
public class AppTest
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue()
    {
        assertTrue( true );
    }

    @Test
    public void testMainPrintsHelloWorld() {
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        App.main(new String[]{});

        // Reset the System.out to avoid affecting other tests
        System.setOut(System.out);

        // Check that the output is "Hello World!" followed by a newline
        assertEquals("Hello World!" + System.lineSeparator(), outContent.toString());
    }
}