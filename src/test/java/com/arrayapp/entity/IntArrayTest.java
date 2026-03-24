package com.arrayapp.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntArrayTest {

    @Test
    void testConstructor() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});

        assertEquals(1, array.getId());
        assertEquals("Test", array.getName());
        assertEquals(3, array.size());
    }

    @Test
    void testGetArrayReturnsCopy() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        int[] result = array.getArray();
        result[0] = 100;

        assertEquals(1, array.get(0));
    }

    @Test
    void testSetArray() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        array.setArray(new int[]{10, 20, 30});

        assertEquals(3, array.size());
        assertEquals(10, array.get(0));
    }

    @Test
    void testConstructorWithNullArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IntArray(1, "Test", null);
        });
    }

    @Test
    void testConstructorWithEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IntArray(1, "Test", new int[]{});
        });
    }

    @Test
    void testSetArrayWithNull() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});

        assertThrows(IllegalArgumentException.class, () -> {
            array.setArray(null);
        });
    }

    @Test
    void testEquals() {
        IntArray array1 = new IntArray(1, "First", new int[]{1, 2, 3});
        IntArray array2 = new IntArray(1, "Second", new int[]{4, 5, 6});
        IntArray array3 = new IntArray(2, "Third", new int[]{1, 2, 3});

        assertEquals(array1, array2);
        assertNotEquals(array1, array3);
    }

    @Test
    void testHashCode() {
        IntArray array1 = new IntArray(1, "Test", new int[]{1, 2, 3});
        IntArray array2 = new IntArray(1, "Test", new int[]{4, 5, 6});

        assertEquals(array1.hashCode(), array2.hashCode());
    }

    @Test
    void testToString() {
        IntArray array = new IntArray(1, "Test", new int[]{1, 2, 3});
        String result = array.toString();

        assertTrue(result.contains("id=1"));
        assertTrue(result.contains("name='Test'"));
        assertTrue(result.contains("array="));
    }
}