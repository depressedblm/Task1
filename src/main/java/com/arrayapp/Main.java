package com.arrayapp;

import com.arrayapp.entity.IntArray;
import com.arrayapp.exception.ArrayException;
import com.arrayapp.exception.Calculation;
import com.arrayapp.factory.Factory;
import com.arrayapp.service.MinMax;
import com.arrayapp.service.Sort;
import com.arrayapp.service.Sum;
import com.arrayapp.util.Reader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;

public class Main {

    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Запуск приложения");

        try {
            String filePath = "data/arrays.txt";

            List<int[]> arraysData = Reader.readArraysFromFile(filePath);

            for (int[] data : arraysData) {
                IntArray intArray = Factory.createFromArray(data);

                logger.info("Обработка массива ID=" + intArray.getId());

                MinMax minMax = new MinMax();
                int min = minMax.findMin(intArray);
                int max = minMax.findMax(intArray);
                logger.info("Min: " + min + ", Max: " + max);

                Sum sum = new Sum();
                long total = sum.calculateSum(intArray);
                logger.info("Sum: " + total);

                Sort sort = new Sort();
                int[] sortedBubble = sort.sortByBubble(intArray);
                int[] sortedInsertion = sort.sortByInsertion(intArray);

                logger.info("Sorted (bubble): " + Arrays.toString(sortedBubble));
                logger.info("Sorted (insertion): " + Arrays.toString(sortedInsertion));

                logger.info("=== Array ID=" + intArray.getId() + " ===");
                logger.info("Original: " + Arrays.toString(intArray.getArray()));
                logger.info("Min: " + min + ", Max: " + max + ", Sum: " + total);
                logger.info("Sorted (bubble): " + Arrays.toString(sortedBubble));
                logger.info("Sorted (insertion): " + Arrays.toString(sortedInsertion));
                logger.info("");
            }

        } catch (ArrayException | Calculation e) {
            logger.error("Ошибка выполнения: " + e.getMessage(), e);
        }

        logger.info("Приложение завершено");
    }
}