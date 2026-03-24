package com.arrayapp;

import com.arrayapp.entity.IntArray;
import com.arrayapp.repository.ArrayRepository;
import com.arrayapp.warehouse.Warehouse;
import com.arrayapp.warehouse.ArrayStatistics;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Comparator;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Starting Array Application ===");

        ArrayRepository repository = new ArrayRepository();

        logger.info("Creating arrays...");
        IntArray arr1 = new IntArray(1, "First", new int[]{1, 2, 3});
        IntArray arr2 = new IntArray(2, "Second", new int[]{10, 20, 30, 40});
        IntArray arr3 = new IntArray(3, "Third", new int[]{-5, 0, 5, 10, 15});

        logger.info("Adding arrays to repository...");
        repository.add(arr1);
        repository.add(arr2);
        repository.add(arr3);

        logger.info("All arrays in repository:");
        for (IntArray arr : repository.getAll()) {
            logger.info("  {}", arr);
        }

        logger.info("=== Search Operations ===");
        logger.info("Find arrays with sum > 20:");
        List<IntArray> bySum = repository.findBySum(20, ">");
        for (IntArray arr : bySum) {
            logger.info("  {}", arr.getName());
        }

        logger.info("Find arrays with average < 10:");
        List<IntArray> byAvg = repository.findByAverage(10, "<");
        for (IntArray arr : byAvg) {
            logger.info("  {}", arr.getName());
        }

        logger.info("Find arrays with min < 0:");
        List<IntArray> byMin = repository.findByMin(0, "<");
        for (IntArray arr : byMin) {
            logger.info("  {}", arr.getName());
        }

        logger.info("=== Sort Operations ===");
        repository.sort(Comparator.comparingInt(IntArray::size));
        logger.info("Sorted by size:");
        for (IntArray arr : repository.getAll()) {
            logger.info("  {} (size: {})", arr.getName(), arr.size());
        }

        logger.info("=== Statistics ===");
        Warehouse warehouse = Warehouse.getInstance();

        for (int i = 1; i <= 3; i++) {
            ArrayStatistics stats = warehouse.getStatistics(i);
            if (stats != null) {
                logger.info("Array {}: sum={}, min={}, max={}, avg={}",
                        i, stats.getSum(), stats.getMin(), stats.getMax(),
                        String.format("%.2f", stats.getAverage()));
            }
        }

        logger.info("=== Update Array ===");
        logger.info("Updating array 1...");
        arr1.setArray(new int[]{100, 200, 300});
        repository.updateArray(arr1);

        ArrayStatistics stats = warehouse.getStatistics(1);
        logger.info("Updated statistics for array 1: sum={}, min={}, max={}, avg={}",
                stats.getSum(), stats.getMin(), stats.getMax(),
                String.format("%.2f", stats.getAverage()));

        logger.info("=== Remove Array ===");
        repository.remove(2);
        logger.info("After removing array 2, remaining arrays:");
        for (IntArray arr : repository.getAll()) {
            logger.info("  {}", arr.getName());
        }

        logger.info("=== Application Finished ===");
    }
}