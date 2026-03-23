package com.arrayapp.util;

import com.arrayapp.exception.ArrayException;
import com.arrayapp.exception.Validation;
import com.arrayapp.validation.DataParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Reader {

    private static final Logger logger = LogManager.getLogger(Reader.class);

    public static List<int[]> readArraysFromFile(String filePath) throws ArrayException {
        List<int[]> arrays = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    logger.warn("Пустая строка в файле, номер строки: " + lineNumber);
                    continue;
                }

                try {
                    int[] array = DataParser.parseAndValidate(line);
                    arrays.add(array);
                    logger.info("Успешно прочитан массив из строки " + lineNumber + ": " + line);
                } catch (Validation e) {
                    logger.error("Ошибка валидации в строке " + lineNumber + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            logger.error("Ошибка чтения файла: " + e.getMessage());
            throw new ArrayException("Не удалось прочитать файл: " + filePath, e);
        }

        if (arrays.isEmpty()) {
            throw new ArrayException("Не найдено корректных данных в файле");
        }

        return arrays;
    }
}