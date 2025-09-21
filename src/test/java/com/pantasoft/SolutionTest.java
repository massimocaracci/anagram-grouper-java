package com.pantasoft;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SolutionTest {

    @Test
    void groupsAnagrams_fromFile_printsExpected() throws Exception {
        // Create a temp file with example content (no duplicate "fun" to keep the expected simple)
        Path tmp = Files.createTempFile("example", ".txt");
        Files.write(tmp, Arrays.asList(
                "abc",
                "fun",
                "bac",
                "unf",
                "cba",
                "hello"
        ), StandardCharsets.UTF_8);

        // Capture stdout
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(baos, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            Solution.main(new String[]{ tmp.toString() });
        } finally {
            System.setOut(originalOut);
        }

        // Build expected output with correct line separators
        String ls = System.lineSeparator();
        String expected = String.join(ls, Arrays.asList(
                "abc,bac,cba",
                "fun,unf",
                "hello",
                "" // final newline from println
        ));

        String actual = baos.toString(StandardCharsets.UTF_8);
        assertEquals(expected, actual);
    }
}