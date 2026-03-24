package com.arrayapp.repository;

import com.arrayapp.entity.IntArray;
import com.arrayapp.warehouse.Warehouse;
import java.util.*;
import java.util.stream.Collectors;

public class ArrayRepository implements Repository {
    private final Map<Integer, IntArray> arrays;  // Было HashMap, теперь LinkedHashMap
    private final Warehouse warehouse;

    public ArrayRepository() {
        this.arrays = new LinkedHashMap<>();  // LinkedHashMap сохраняет порядок!
        this.warehouse = Warehouse.getInstance();
    }

    @Override
    public void add(IntArray array) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        arrays.put(array.getId(), array);
        warehouse.update(array);
    }

    @Override
    public void remove(int id) {
        arrays.remove(id);
        warehouse.remove(id);
    }

    @Override
    public IntArray getById(int id) {
        return arrays.get(id);
    }

    @Override
    public IntArray getByName(String name) {
        if (name == null) {
            return null;
        }
        for (IntArray arr : arrays.values()) {
            if (name.equals(arr.getName())) {
                return arr;
            }
        }
        return null;
    }

    @Override
    public List<IntArray> getAll() {
        return new ArrayList<>(arrays.values());
    }

    @Override
    public List<IntArray> findBySum(double value, String operation) {
        return filterByStatistic(value, operation, arr -> warehouse.getStatistics(arr.getId()).getSum());
    }

    @Override
    public List<IntArray> findByAverage(double value, String operation) {
        return filterByStatistic(value, operation, arr -> warehouse.getStatistics(arr.getId()).getAverage());
    }

    @Override
    public List<IntArray> findByMin(int value, String operation) {
        return filterByStatistic(value, operation, arr -> (double) warehouse.getStatistics(arr.getId()).getMin());
    }

    @Override
    public List<IntArray> findByMax(int value, String operation) {
        return filterByStatistic(value, operation, arr -> (double) warehouse.getStatistics(arr.getId()).getMax());
    }

    @Override
    public List<IntArray> findBySize(int value, String operation) {
        return filterByStatistic(value, operation, arr -> (double) arr.size());
    }

    private List<IntArray> filterByStatistic(double value, String operation, ToDoubleFunction<IntArray> extractor) {
        List<IntArray> result = new ArrayList<>();
        for (IntArray arr : arrays.values()) {
            double actual = extractor.applyAsDouble(arr);
            if (compare(actual, value, operation)) {
                result.add(arr);
            }
        }
        return result;
    }

    private boolean compare(double actual, double value, String operation) {
        if (operation == null) {
            throw new IllegalArgumentException("Operation cannot be null");
        }
        switch (operation) {
            case ">":
                return actual > value;
            case "<":
                return actual < value;
            case "=":
                return actual == value;
            case ">=":
                return actual >= value;
            case "<=":
                return actual <= value;
            default:
                throw new IllegalArgumentException("Invalid operation: " + operation);
        }
    }

    @Override
    public void sort(Comparator<IntArray> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        List<IntArray> sorted = getAll();
        sorted.sort(comparator);
        arrays.clear();
        for (IntArray arr : sorted) {
            arrays.put(arr.getId(), arr);  // Сохраняем оригинальный ID
        }
    }

    @Override
    public void updateArray(IntArray array) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        arrays.put(array.getId(), array);
        warehouse.update(array);
    }

    public static void reset() {
        Warehouse.resetInstance();
    }

    @FunctionalInterface
    private interface ToDoubleFunction<T> {
        double applyAsDouble(T value);
    }
}