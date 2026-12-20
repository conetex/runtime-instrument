package org.conetex.runtime.instrument.collection;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AvlTreeLocalTest {

    @Test
    void setSupportsOrderedInsertionLookupAndRemoval() {
        AvlSet<Integer> set = new AvlSet<>();
        set.insertIntoTree(3);
        set.insertIntoTree(1);
        set.insertIntoTree(2);
        set.insertIntoTree(2);

        assertTrue(set.contains(1));
        assertFalse(set.contains(4));
        assertEquals(List.of(1, 2, 3), collectSet(set));
        assertTrue(set.remove(2));
        assertFalse(set.contains(2));
        assertEquals(List.of(1, 3), collectSet(set));
    }

    @Test
    void mapSupportsInsertionUpdateLookupAndOrderedIteration() {
        AvlMap<String, Integer> map = new AvlMap<>();
        map.insertIntoTree("second", 2);
        map.insertIntoTree("first", 1);
        map.insertIntoTree("second", () -> 0, existing -> existing + 1);

        assertEquals(3, map.get("second"));
        assertEquals(1, map.get("first"));
        List<String> keys = new ArrayList<>();
        for (String key : map.keySet()) {
            keys.add(key);
        }
        assertEquals(List.of("first", "second"), keys);

        List<String> entries = new ArrayList<>();
        for (AvlTree.Entry<String, Integer> entry : map) {
            entries.add(entry.key() + "=" + entry.value());
        }
        assertEquals(List.of("first=1", "second=3"), entries);

        assertEquals(3, map.remove("second"));
        assertNull(map.get("second"));
    }

    private static <T extends Comparable<T>> List<T> collectSet(AvlSet<T> set) {
        List<T> values = new ArrayList<>();
        for (T value : set) {
            values.add(value);
        }
        return values;
    }
}
