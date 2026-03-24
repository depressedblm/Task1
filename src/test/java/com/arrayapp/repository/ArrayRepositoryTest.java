package com.arrayapp.repository;

import com.arrayapp.entity.IntArray;
import com.arrayapp.warehouse.Warehouse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ArrayRepositoryTest {

    private ArrayRepository repository;

    @BeforeEach
    void setUp() {
        ArrayRepository.reset();
        repository = new ArrayRepository();
    }

    @Test
    void testAddAndGetById() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        repository.add(array);

        IntArray result = repository.getById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Test", result.getName());
        assertEquals(3, result.size());
    }

    @Test
    void testAddAndGetByName() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        repository.add(array);

        IntArray result = repository.getByName("Test");

        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    @Test
    void testGetByNameNotFound() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        repository.add(array);

        IntArray result = repository.getByName("NotFound");

        assertNull(result);
    }

    @Test
    void testGetAll() {
        repository.add(new IntArray(1, "First", new int[]{1, 2}));
        repository.add(new IntArray(2, "Second", new int[]{3, 4, 5}));

        List<IntArray> all = repository.getAll();

        assertEquals(2, all.size());
    }

    @Test
    void testRemove() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        repository.add(array);

        repository.remove(1);

        assertNull(repository.getById(1));
    }

    @Test
    void testFindBySum() {
        repository.add(new IntArray(1, "Small", new int[]{1, 2, 3})); // sum=6
        repository.add(new IntArray(2, "Large", new int[]{10, 20, 30})); // sum=60

        List<IntArray> result = repository.findBySum(30, ">");

        assertEquals(1, result.size());
        assertEquals("Large", result.get(0).getName());
    }

    @Test
    void testFindByAverage() {
        repository.add(new IntArray(1, "Low", new int[]{1, 2, 3})); // avg=2
        repository.add(new IntArray(2, "High", new int[]{10, 20, 30})); // avg=20

        List<IntArray> result = repository.findByAverage(10, "<");

        assertEquals(1, result.size());
        assertEquals("Low", result.get(0).getName());
    }

    @Test
    void testFindByMin() {
        repository.add(new IntArray(1, "Positive", new int[]{1, 2, 3}));
        repository.add(new IntArray(2, "Negative", new int[]{-5, 0, 5}));

        List<IntArray> result = repository.findByMin(0, "<");

        assertEquals(1, result.size());
        assertEquals("Negative", result.get(0).getName());
    }

    @Test
    void testFindByMax() {
        repository.add(new IntArray(1, "Small", new int[]{1, 2, 3}));
        repository.add(new IntArray(2, "Large", new int[]{10, 20, 30}));

        List<IntArray> result = repository.findByMax(10, ">");

        assertEquals(1, result.size());
        assertEquals("Large", result.get(0).getName());
    }

    @Test
    void testFindBySize() {
        repository.add(new IntArray(1, "Short", new int[]{1, 2}));
        repository.add(new IntArray(2, "Long", new int[]{1, 2, 3, 4, 5}));

        List<IntArray> result = repository.findBySize(3, ">");

        assertEquals(1, result.size());
        assertEquals("Long", result.get(0).getName());
    }

    @Test
    void testSortBySize() {
        repository.add(new IntArray(1, "Long", new int[]{1, 2, 3, 4, 5}));
        repository.add(new IntArray(2, "Short", new int[]{1, 2}));

        repository.sort(java.util.Comparator.comparingInt(IntArray::size));

        List<IntArray> all = repository.getAll();

        // После сортировки по возрастанию: первый элемент должен быть меньшим
        assertEquals(2, all.get(0).size());
        assertEquals(5, all.get(1).size());
    }

    @Test
    void testUpdateArray() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        repository.add(array);

        array.setArray(new int[]{10, 20, 30});
        repository.updateArray(array);

        assertEquals(60, Warehouse.getInstance().getStatistics(1).getSum());
    }

    @Test
    void testAddNullArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            repository.add(null);
        });
    }

    @Test
    void testFindByInvalidOperation() {
        repository.add(new IntArray(1, "Test", new int[]{1, 2, 3}));

        assertThrows(IllegalArgumentException.class, () -> {
            repository.findBySum(10, "invalid");
        });
    }
}