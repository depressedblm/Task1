package com.arrayapp.util;

import com.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReaderTest {

    @Test
    void testReadValidFile() throws ArrayException, IOException {
        // given
        Path tempFile = Files.createTempFile("test", ".txt");
        try (FileWriter writer = new FileWriter(tempFile.toFile())) {
            writer.write("1, 2, 3\n");
            writer.write("4; 5; 6\n");
        }

        // when
        List<int[]> result = Reader.readArraysFromFile(tempFile.toString());

        // then
        assertEquals(2, result.size());
        assertArrayEquals(new int[]{1, 2, 3}, result.get(0));
        assertArrayEquals(new int[]{4, 5, 6}, result.get(1));

        // cleanup
        Files.delete(tempFile);
    }

    @Test
    void testReadNonExistentFile() {
        // given
        String filePath = "nonexistent.txt";

        // when & then
        assertThrows(ArrayException.class, () -> Reader.readArraysFromFile(filePath));
    }

    @Test
    void testReadFileWithInvalidData() throws ArrayException, IOException {
        // given
        Path tempFile = Files.createTempFile("test", ".txt");
        try (FileWriter writer = new FileWriter(tempFile.toFile())) {
            writer.write("1, 2, 3\n");
            writer.write("abc\n");
            writer.write("4, 5, 6\n");
        }

        // when
        List<int[]> result = Reader.readArraysFromFile(tempFile.toString());

        // then (должен прочитать только корректные строки)
        assertEquals(2, result.size());

        // cleanup
        Files.delete(tempFile);
    }
}