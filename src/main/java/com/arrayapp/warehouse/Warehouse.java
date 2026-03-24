package com.arrayapp.warehouse;

import com.arrayapp.entity.IntArray;
import java.util.HashMap;
import java.util.Map;

public class Warehouse {
    private static Warehouse instance;
    private final Map<Integer, ArrayStatistics> statistics;

    private Warehouse() {
        this.statistics = new HashMap<>();
    }

    public static synchronized Warehouse getInstance() {
        if (instance == null) {
            instance = new Warehouse();
        }
        return instance;
    }

    public void update(IntArray array) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        statistics.put(array.getId(), new ArrayStatistics(array.getId(), array.getArray()));
    }

    public ArrayStatistics getStatistics(int arrayId) {
        return statistics.get(arrayId);
    }

    public void remove(int arrayId) {
        statistics.remove(arrayId);
    }

    public static void resetInstance() {
        instance = null;
    }
}