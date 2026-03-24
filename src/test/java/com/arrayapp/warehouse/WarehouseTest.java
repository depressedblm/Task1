package com.arrayapp.warehouse;

import com.arrayapp.entity.IntArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WarehouseTest {

    @BeforeEach
    void setUp() {
        Warehouse.resetInstance();
    }

    @Test
    void testSingleton() {
        Warehouse instance1 = Warehouse.getInstance();
        Warehouse instance2 = Warehouse.getInstance();

        assertSame(instance1, instance2);
    }

    @Test
    void testUpdateAndGetStatistics() {
        Warehouse warehouse = Warehouse.getInstance();
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3, 4, 5});

        warehouse.update(array);

        ArrayStatistics stats = warehouse.getStatistics(1);

        assertNotNull(stats);
        assertEquals(1, stats.getArrayId());
        assertEquals(15, stats.getSum());
        assertEquals(1, stats.getMin());
        assertEquals(5, stats.getMax());
        assertEquals(3.0, stats.getAverage(), 0.01);
    }

    @Test
    void testRemove() {
        Warehouse warehouse = Warehouse.getInstance();
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});

        warehouse.update(array);
        warehouse.remove(1);

        ArrayStatistics stats = warehouse.getStatistics(1);

        assertNull(stats);
    }

    @Test
    void testUpdateNullArray() {
        Warehouse warehouse = Warehouse.getInstance();

        assertThrows(IllegalArgumentException.class, () -> {
            warehouse.update(null);
        });
    }

    @Test
    void testStatisticsCalculation() {
        Warehouse warehouse = Warehouse.getInstance();
        IntArray array = new IntArray(1, "Test", new int[]{-10, 0, 10});

        warehouse.update(array);

        ArrayStatistics stats = warehouse.getStatistics(1);

        assertEquals(0, stats.getSum());
        assertEquals(-10, stats.getMin());
        assertEquals(10, stats.getMax());
        assertEquals(0.0, stats.getAverage(), 0.01);
    }

    @Test
    void testStatisticsAfterUpdate() {
        Warehouse warehouse = Warehouse.getInstance();
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});

        warehouse.update(array);
        assertEquals(6, warehouse.getStatistics(1).getSum());

        array.setArray(new int[]{10, 20, 30});
        warehouse.update(array);
        assertEquals(60, warehouse.getStatistics(1).getSum());
    }
}