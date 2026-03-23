package com.arrayapp.validation;

import com.arrayapp.exception.Validation;

import java.util.ArrayList;
import java.util.List;

public class DataParser {

    public static int[] parseAndValidate(String data) throws Validation {
        if (data == null || data.trim().isEmpty()) {
            throw new Validation("Пустая строка");
        }

        String trimmed = data.trim();
        String normalized = trimmed.replace(";", ",");

        String[] parts = normalized.split(",");
        List<Integer> numbers = new ArrayList<>();

        for (String part : parts) {
            if (part.trim().isEmpty()) {
                continue;
            }
            try {
                int value = Integer.parseInt(part.trim());
                numbers.add(value);
            } catch (NumberFormatException e) {
                throw new Validation("Некорректное число: " + part);
            }
        }

        if (numbers.isEmpty()) {
            throw new Validation("Массив не может быть пустым");
        }

        int[] result = new int[numbers.size()];
        for (int i = 0; i < numbers.size(); i++) {
            result[i] = numbers.get(i);
        }

        return result;
    }
}