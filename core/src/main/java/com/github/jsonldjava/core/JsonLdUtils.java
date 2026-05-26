package com.github.jsonldjava.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import com.github.jsonldjava.utils.Obj;

public class JsonLdUtils {

    private static final int MAX_CONTEXT_URLS = 10;

    /**
     * Returns whether or not the given value is a keyword (or a keyword alias).
     *
     * @param v
     *            the value to check.
     * @param [ctx]
     *            the active context to check against.
     *
     * @return true if the value is a keyword, false if not.
     */
    static boolean isKeyword(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean deepCompare(Object v1, Object v2, Boolean listOrderMatters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean deepCompare(Object v1, Object v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean deepContains(List<Object> values, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void mergeValue(Map<String, Object> obj, String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void laxMergeValue(Map<String, Object> obj, String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAbsoluteIri(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a subject with properties.
     *
     * @param v
     *            the value to check.
     *
     * @return true if the value is a subject with properties, false if not.
     */
    static boolean isNode(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a subject reference.
     *
     * @param v
     *            the value to check.
     *
     * @return true if the value is a subject reference, false if not.
     */
    static boolean isNodeReference(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: fix this test
    public static boolean isRelativeIri(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes the @preserve keywords as the last step of the framing algorithm.
     *
     * @param ctx
     *            the active context used to compact the input.
     * @param input
     *            the framed, compacted output.
     * @param options
     *            the compaction options used.
     *
     * @return the resulting output.
     * @throws JsonLdError
     */
    static Object removePreserve(Context ctx, Object input, JsonLdOptions opts) throws JsonLdError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes the @id member of each node object where the member value is a
     * blank node identifier which appears only once in any property value
     * within input.
     *
     * @param input
     *            the framed output before compaction
     */
    static void pruneBlankNodes(final Object input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the objects on which we'll prune the blank node ID
     *
     * @param input
     *            the framed output before compaction
     * @param toPrune
     *            the resulting object.
     */
    static void fillNodesToPrune(Object input, final Map<String, Object> toPrune) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compares two strings first based on length and then lexicographically.
     *
     * @param a
     *            the first string.
     * @param b
     *            the second string.
     *
     * @return -1 if a < b, 1 if a > b, 0 if a == b.
     */
    static int compareShortestLeast(String a, String b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compares two JSON-LD values for equality. Two JSON-LD values will be
     * considered equal if:
     *
     * 1. They are both primitives of the same type and value. 2. They are
     * both @values with the same @value, @type, and @language, OR 3. They both
     * have @ids they are the same.
     *
     * @param v1
     *            the first value.
     * @param v2
     *            the second value.
     *
     * @return true if v1 and v2 are considered equal, false if not.
     */
    static boolean compareValues(Object v1, Object v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a blank node.
     *
     * @param v
     *            the value to check.
     *
     * @return true if the value is a blank node, false if not.
     */
    static boolean isBlankNode(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object clone(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a JSON-LD Array
     *
     * @param v
     *            the value to check.
     * @return
     */
    static Boolean isArray(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a JSON-LD List
     *
     * @param v
     *            the value to check.
     * @return
     */
    static Boolean isList(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a JSON-LD Object
     *
     * @param v
     *            the value to check.
     * @return
     */
    static Boolean isObject(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a JSON-LD value
     *
     * @param v
     *            the value to check.
     * @return
     */
    static Boolean isValue(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the given value is a JSON-LD string
     *
     * @param v
     *            the value to check.
     * @return
     */
    static Boolean isString(Object v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
