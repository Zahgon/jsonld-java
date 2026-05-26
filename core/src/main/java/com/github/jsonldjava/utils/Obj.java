package com.github.jsonldjava.utils;

import java.util.LinkedHashMap;
import java.util.Map;

public class Obj {

    /**
     * Helper function for creating maps and tuning them as necessary.
     *
     * @return A new {@link Map} instance.
     */
    public static Map<String, Object> newMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper function for creating maps and tuning them as necessary.
     *
     * @param key
     *            A key to add to the map on creation.
     * @param value
     *            A value to attach to the key in the new map.
     * @return A new {@link Map} instance.
     */
    public static Map<String, Object> newMap(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to make getting values from maps embedded in maps embedded in maps
     * easier TODO: roll out the loops for efficiency
     *
     * @param map
     *            The map to get a key from
     * @param keys
     *            The list of keys to attempt to get from the map. The first key
     *            found with a non-null value is returned, or if none are found,
     *            the original map is returned.
     * @return The key from the map, or the original map if none of the keys are
     *         found.
     */
    public static Object get(Map<String, Object> map, String... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object put(Object map, String key1, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object put(Object map, String key1, String key2, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object put(Object map, String key1, String key2, String key3, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object put(Object map, String key1, String key2, String key3, String key4, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean contains(Object map, String... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object remove(Object map, String k1, String k2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A null-safe equals check using v1.equals(v2) if they are both not null.
     *
     * @param v1
     *            The source object for the equals check.
     * @param v2
     *            The object to be checked for equality using the first objects
     *            equals method.
     * @return True if the objects were both null. True if both objects were not
     *         null and v1.equals(v2). False otherwise.
     */
    public static boolean equals(Object v1, Object v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
