package com.github.jsonldjava.core;

import java.util.LinkedHashMap;
import java.util.Map;

class UniqueNamer {

    private final String prefix;

    private int counter;

    private Map<String, String> existing;

    /**
     * Creates a new UniqueNamer. A UniqueNamer issues unique names, keeping
     * track of any previously issued names.
     *
     * @param prefix
     *            the prefix to use ('&lt;prefix&gt;&lt;counter&gt;').
     */
    public UniqueNamer(String prefix) {
        this.prefix = prefix;
        this.counter = 0;
        this.existing = new LinkedHashMap<String, String>();
    }

    /**
     * Copies this UniqueNamer.
     *
     * @return a copy of this UniqueNamer.
     */
    @Override
    public UniqueNamer clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the new name for the given old name, where if no old name is given a
     * new name will be generated.
     *
     * @param oldName
     *            the old name to get the new name for.
     *
     * @return the new name.
     */
    public String getName(String oldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean isNamed(String oldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> existing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
