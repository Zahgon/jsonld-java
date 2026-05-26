package com.github.jsonldjava.core;

import static com.github.jsonldjava.core.JsonLdConsts.RDF_FIRST;
import static com.github.jsonldjava.core.JsonLdConsts.RDF_LANGSTRING;
import static com.github.jsonldjava.core.JsonLdConsts.RDF_NIL;
import static com.github.jsonldjava.core.JsonLdConsts.RDF_REST;
import static com.github.jsonldjava.core.JsonLdConsts.RDF_TYPE;
import static com.github.jsonldjava.core.JsonLdConsts.XSD_BOOLEAN;
import static com.github.jsonldjava.core.JsonLdConsts.XSD_DECIMAL;
import static com.github.jsonldjava.core.JsonLdConsts.XSD_DOUBLE;
import static com.github.jsonldjava.core.JsonLdConsts.XSD_INTEGER;
import static com.github.jsonldjava.core.JsonLdConsts.XSD_STRING;
import static com.github.jsonldjava.core.JsonLdUtils.isKeyword;
import static com.github.jsonldjava.core.JsonLdUtils.isList;
import static com.github.jsonldjava.core.JsonLdUtils.isObject;
import static com.github.jsonldjava.core.JsonLdUtils.isString;
import static com.github.jsonldjava.core.JsonLdUtils.isValue;
import static com.github.jsonldjava.utils.Obj.newMap;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Starting to migrate away from using plain java Maps as the internal RDF
 * dataset store. Currently each item just wraps a Map based on the old format
 * so everything doesn't break. Will phase this out once everything is using the
 * new format.
 *
 * @author Tristan
 */
public class RDFDataset extends LinkedHashMap<String, Object> {

    private static final long serialVersionUID = 2796344994239879165L;

    private static final Pattern PATTERN_INTEGER = Pattern.compile("^[\\-+]?[0-9]+$");

    private static final Pattern PATTERN_DOUBLE = Pattern.compile("^(\\+|-)?([0-9]+(\\.[0-9]*)?|\\.[0-9]+)([Ee](\\+|-)?[0-9]+)?$");

    public static class Quad extends LinkedHashMap<String, Object> implements Comparable<Quad> {

        private static final long serialVersionUID = -7021918051975883082L;

        public Quad(final String subject, final String predicate, final String object, final String graph) {
            this(subject, predicate, object.startsWith("_:") ? new BlankNode(object) : new IRI(object), graph);
        }

        public Quad(final String subject, final String predicate, final String value, final String datatype, final String language, final String graph) {
            this(subject, predicate, new Literal(value, datatype, language), graph);
        }

        private Quad(final String subject, final String predicate, final Node object, final String graph) {
            this(subject.startsWith("_:") ? new BlankNode(subject) : new IRI(subject), new IRI(predicate), object, graph);
        }

        public Quad(final Node subject, final Node predicate, final Node object, final String graph) {
            super();
            put("subject", subject);
            put("predicate", predicate);
            put("object", object);
            if (graph != null && !"@default".equals(graph)) {
                // TODO: i'm not yet sure if this should be added or if the
                // graph should only be represented by the keys in the dataset
                put("name", graph.startsWith("_:") ? new BlankNode(graph) : new IRI(graph));
            }
        }

        public Node getSubject() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Node getPredicate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Node getObject() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Node getGraph() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compareTo(Quad o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static abstract class Node extends LinkedHashMap<String, Object> implements Comparable<Node> {

        private static final long serialVersionUID = 1460990331795672793L;

        public abstract boolean isLiteral();

        public abstract boolean isIRI();

        public abstract boolean isBlankNode();

        public String getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getDatatype() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getLanguage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compareTo(Node o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Converts an RDF triple object to a JSON-LD object.
         *
         * @param o
         *            the RDF triple object to convert.
         * @param useNativeTypes
         *            true to output native types, false not to.
         *
         * @return the JSON-LD object.
         * @throws JsonLdError
         */
        Map<String, Object> toObject(Boolean useNativeTypes) throws JsonLdError {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Literal extends Node {

        private static final long serialVersionUID = 8124736271571220251L;

        public Literal(String value, String datatype, String language) {
            super();
            put("type", "literal");
            put("value", value);
            put("datatype", datatype != null ? datatype : XSD_STRING);
            if (language != null) {
                put("language", language);
            }
        }

        @Override
        public boolean isLiteral() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isIRI() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isBlankNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static int nullSafeCompare(String a, String b) {
            if (a == null && b == null) {
                return 0;
            }
            if (a == null) {
                return 1;
            }
            if (b == null) {
                return -1;
            }
            return a.compareTo(b);
        }

        @Override
        public int compareTo(Node o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class IRI extends Node {

        private static final long serialVersionUID = 1540232072155490782L;

        public IRI(String iri) {
            super();
            put("type", "IRI");
            put("value", iri);
        }

        @Override
        public boolean isLiteral() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isIRI() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isBlankNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class BlankNode extends Node {

        private static final long serialVersionUID = -2842402820440697318L;

        public BlankNode(String attribute) {
            super();
            put("type", "blank node");
            put("value", attribute);
        }

        @Override
        public boolean isLiteral() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isIRI() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isBlankNode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Node first = new IRI(RDF_FIRST);

    private static final Node rest = new IRI(RDF_REST);

    private static final Node nil = new IRI(RDF_NIL);

    private final Map<String, String> context;

    // private UniqueNamer namer;
    private JsonLdApi api;

    public RDFDataset() {
        super();
        put("@default", new ArrayList<Quad>());
        context = new LinkedHashMap<String, String>();
        // put("@context", context);
    }

    /*
     * public RDFDataset(String blankNodePrefix) { this(new
     * UniqueNamer(blankNodePrefix)); }
     *
     * public RDFDataset(UniqueNamer namer) { this(); this.namer = namer; }
     */
    public RDFDataset(JsonLdApi jsonLdApi) {
        this();
        this.api = jsonLdApi;
    }

    public void setNamespace(String ns, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNamespace(String ns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * clears all the namespaces in this dataset
     */
    public void clearNamespaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getNamespaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a valid context containing any namespaces set
     *
     * @return The context map
     */
    public Map<String, Object> getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * parses a context object and sets any namespaces found within it
     *
     * @param contextLike
     *            The context to parse
     * @throws JsonLdError
     *             If the context can't be parsed
     */
    public void parseContext(Object contextLike) throws JsonLdError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a triple to the @default graph of this dataset
     *
     * @param subject
     *            the subject for the triple
     * @param predicate
     *            the predicate for the triple
     * @param value
     *            the value of the literal object for the triple
     * @param datatype
     *            the datatype of the literal object for the triple (null values
     *            will default to xsd:string)
     * @param language
     *            the language of the literal object for the triple (or null)
     */
    public void addTriple(final String subject, final String predicate, final String value, final String datatype, final String language) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a triple to the specified graph of this dataset
     *
     * @param s
     *            the subject for the triple
     * @param p
     *            the predicate for the triple
     * @param value
     *            the value of the literal object for the triple
     * @param datatype
     *            the datatype of the literal object for the triple (null values
     *            will default to xsd:string)
     * @param graph
     *            the graph to add this triple to
     * @param language
     *            the language of the literal object for the triple (or null)
     */
    public void addQuad(final String s, final String p, final String value, final String datatype, final String language, String graph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a triple to the default graph of this dataset
     *
     * @param subject
     *            the subject for the triple
     * @param predicate
     *            the predicate for the triple
     * @param object
     *            the object for the triple
     */
    public void addTriple(final String subject, final String predicate, final String object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a triple to the specified graph of this dataset
     *
     * @param subject
     *            the subject for the triple
     * @param predicate
     *            the predicate for the triple
     * @param object
     *            the object for the triple
     * @param graph
     *            the graph to add this triple to
     */
    public void addQuad(final String subject, final String predicate, final String object, String graph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an array of RDF triples for the given graph.
     *
     * @param graphName
     *            The graph URI
     * @param graph
     *            the graph to create RDF triples for.
     */
    void graphToRDF(String graphName, Map<String, Object> graph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a JSON-LD value object to an RDF literal or a JSON-LD string or
     * node object to an RDF resource.
     *
     * @param item
     *            the JSON-LD value or node object.
     * @return the RDF literal or RDF resource.
     */
    private Node objectToRDF(Object item) {
        // convert value object to RDF
        if (isValue(item)) {
            final Object value = ((Map<String, Object>) item).get("@value");
            final Object datatype = ((Map<String, Object>) item).get("@type");
            // convert to XSD datatypes as appropriate
            if (value instanceof Boolean || value instanceof Number) {
                // convert to XSD datatype
                if (value instanceof Boolean) {
                    return new Literal(value.toString(), datatype == null ? XSD_BOOLEAN : (String) datatype, null);
                } else if (value instanceof Double || value instanceof Float || XSD_DOUBLE.equals(datatype)) {
                    if (value instanceof Double && !Double.isFinite((double) value)) {
                        return new Literal(Double.toString((double) value), datatype == null ? XSD_DOUBLE : (String) datatype, null);
                    } else if (value instanceof Float && !Float.isFinite((float) value)) {
                        return new Literal(Float.toString((float) value), datatype == null ? XSD_DOUBLE : (String) datatype, null);
                    } else {
                        // Only canonicalize representation if datatype is not XSD_DECIMAL
                        if (XSD_DECIMAL.equals(datatype)) {
                            return new Literal(value.toString(), XSD_DECIMAL, null);
                        }
                        final DecimalFormat df = new DecimalFormat("0.0###############E0");
                        df.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.US));
                        return new Literal(df.format(value), datatype == null ? XSD_DOUBLE : (String) datatype, null);
                    }
                } else {
                    final DecimalFormat df = new DecimalFormat("0");
                    return new Literal(df.format(value), datatype == null ? XSD_INTEGER : (String) datatype, null);
                }
            } else if (((Map<String, Object>) item).containsKey("@language")) {
                return new Literal((String) value, datatype == null ? RDF_LANGSTRING : (String) datatype, (String) ((Map<String, Object>) item).get("@language"));
            } else {
                return new Literal((String) value, datatype == null ? XSD_STRING : (String) datatype, null);
            }
        } else // convert string/node object to RDF
        {
            final String id;
            if (isObject(item)) {
                id = (String) ((Map<String, Object>) item).get("@id");
                if (JsonLdUtils.isRelativeIri(id)) {
                    return null;
                }
            } else {
                id = (String) item;
            }
            if (id.indexOf("_:") == 0) {
                // NOTE: once again no need to rename existing blank nodes
                return new BlankNode(id);
            } else {
                return new IRI(id);
            }
        }
    }

    public Set<String> graphNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Quad> getQuads(String graphName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
