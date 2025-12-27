package com.lld.file_system.impl;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class DirectoryNodeTest {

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
    void testIsFile_shouldReturnFalse() {
        DirectoryNode directoryNode = new DirectoryNode("testDir");
        assertFalse(directoryNode.isFile());
    }

    @Test
    void testDisplay_emptyDirectory() {
        // TODO: Implement test
    }

    @Test
    void testDisplay_withChildren() {
        // TODO: Implement test
    }

    @Test
    void testDisplay_deeplyNestedStructure() {
        // TODO: Implement test
    }
}
