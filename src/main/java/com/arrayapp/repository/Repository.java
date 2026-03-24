package com.arrayapp.repository;

import com.arrayapp.entity.IntArray;
import java.util.List;
import java.util.Comparator;

public interface Repository {
    void add(IntArray array);
    void remove(int id);
    IntArray getById(int id);
    IntArray getByName(String name);
    List<IntArray> getAll();
    List<IntArray> findBySum(double value, String operation);
    List<IntArray> findByAverage(double value, String operation);
    List<IntArray> findByMin(int value, String operation);
    List<IntArray> findByMax(int value, String operation);
    List<IntArray> findBySize(int value, String operation);
    void sort(Comparator<IntArray> comparator);
    void updateArray(IntArray array);
}