package com.example.util;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class MyHashMapTest {

    @Test
    void simpleTest() {
        MyMap<String, String> map = new MyHashMap<>();
        assertNull(map.get("a"));
        map.put("a", "aa");
        map.put("b", "bb");
        assertEquals("aa", map.get("a"));
        map.remove("a");
        assertNull(map.get("a"));
        assertEquals("bb", map.get("b"));
    }

    @Test
    void multipleInBucketTest(){
        MyMap<TestKeyClass, String> map = new MyHashMap<>();

        TestKeyClass a = new TestKeyClass("a");
        TestKeyClass b = new TestKeyClass("b");
        TestKeyClass c = new TestKeyClass("c");
        TestKeyClass aa = new TestKeyClass("aa");

        map.put(a, "a");
        map.put(b, "b");
        map.put(c, "c");
        map.put(aa, "aa");

        assertEquals("aa", map.get(aa));
        assertEquals("c", map.get(c));

        map.remove(a);
        map.remove(b);
        map.remove(c);
        map.remove(aa);
    }


    private static class TestKeyClass{
        private final String value;

        public TestKeyClass(String value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object o) {
           return this.value.equals(((TestKeyClass)o).value);
        }

        @Override
        public int hashCode() {
            return value.length();
        }
    }


    @Test
    void testPutAndGet() {
        MyMap<String, Integer> map = new MyHashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        assertEquals(1, map.get("a"));
        assertEquals(2, map.get("b"));
    }

    @Test
    void testOverwriteValue() {
        MyMap<String, Integer> map = new MyHashMap<>();
        map.put("a", 1);
        map.put("a", 42);
        assertEquals(42, map.get("a"));
    }

    @Test
    void testRemove() {
        MyMap<String, Integer> map = new MyHashMap<>();
        map.put("a", 1);
        assertTrue(map.remove("a"));
        assertNull(map.get("a"));
        assertFalse(map.remove("a"));
    }

    @Test
    void testIteration() {
        MyMap<String, Integer> map = new MyHashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        int count = 0;
        for (Integer value : map) count += value;
        assertEquals(3, count);
    }

    @Test
    void testResize() {
        MyMap<Integer, String> map = new MyHashMap<>();
        for (int i = 0; i < 100; i++) map.put(i, "v" + i);
        for (int i = 0; i < 100; i++) assertEquals("v" + i, map.get(i));
    }

}