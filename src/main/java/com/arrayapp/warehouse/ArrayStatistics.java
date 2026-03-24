package com.arrayapp.warehouse;

public class ArrayStatistics {
    private final int arrayId;
    private long sum;
    private int min;
    private int max;
    private double average;

    public ArrayStatistics(int arrayId, int[] array) {
        this.arrayId = arrayId;
        calculate(array);
    }

    public void calculate(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }

        sum = 0;
        min = array[0];
        max = array[0];

        for (int value : array) {
            sum += value;
            if (value < min) min = value;
            if (value > max) max = value;
        }
        average = (double) sum / array.length;
    }

    public int getArrayId() {
        return arrayId;
    }

    public long getSum() {
        return sum;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public double getAverage() {
        return average;
    }
}