package com.lld.file_system.impl;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class FileNodeTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testIsFile_shouldReturnTrue() {
        FileNode fileNode = new FileNode("test.txt");
        assertTrue(fileNode.isFile());
    }

    @Test
    void testConstructor_extensionParsing() {
        // This will likely fail with the current implementation
        // TODO: Implement test
    }

    @Test
    void testDisplay() {
        // TODO: Implement test
    }

    @Test
    void testGetAndSetContent() {
        // TODO: Implement test
    }

    @Test
    void testGetAndSetExtension() {
        // TODO: Implement test
    }
}
