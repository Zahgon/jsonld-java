package com.github.jsonldjava.core;

import com.github.jsonldjava.core.JsonLdConsts.Embed;

/**
 * The JsonLdOptions type as specified in the
 * <a href="http://www.w3.org/TR/json-ld-api/#the-jsonldoptions-type">JSON-LD-
 * API specification</a>.
 *
 * @author tristan
 */
public class JsonLdOptions {

    public static final String JSON_LD_1_0 = "json-ld-1.0";

    public static final String JSON_LD_1_1 = "json-ld-1.1";

    public static final boolean DEFAULT_COMPACT_ARRAYS = true;

    /**
     * Constructs an instance of JsonLdOptions using an empty base.
     */
    public JsonLdOptions() {
        this("");
    }

    /**
     * Constructs an instance of JsonLdOptions using the given base.
     *
     * @param base
     *            The base IRI for the document.
     */
    public JsonLdOptions(String base) {
        this.setBase(base);
    }

    /**
     * Creates a shallow copy of this JsonLdOptions object.
     *
     * It will share the same DocumentLoader unless that is overridden, and
     * other mutable objects, so it isn't immutable.
     *
     * @return A copy of this JsonLdOptions object.
     */
    public JsonLdOptions copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Base options : http://www.w3.org/TR/json-ld-api/#idl-def-JsonLdOptions
    /**
     * http://www.w3.org/TR/json-ld-api/#widl-JsonLdOptions-base
     */
    private String base = null;

    /**
     * http://www.w3.org/TR/json-ld-api/#widl-JsonLdOptions-compactArrays
     */
    private Boolean compactArrays = DEFAULT_COMPACT_ARRAYS;

    /**
     * http://www.w3.org/TR/json-ld-api/#widl-JsonLdOptions-expandContext
     */
    private Object expandContext = null;

    /**
     * http://www.w3.org/TR/json-ld-api/#widl-JsonLdOptions-processingMode
     */
    private String processingMode = JSON_LD_1_0;

    /**
     * http://www.w3.org/TR/json-ld-api/#widl-JsonLdOptions-documentLoader
     */
    private DocumentLoader documentLoader = new DocumentLoader();

    // Frame options : http://json-ld.org/spec/latest/json-ld-framing/
    private Embed embed = Embed.LAST;

    private Boolean explicit = null;

    private Boolean omitDefault = null;

    private Boolean omitGraph = false;

    private Boolean frameExpansion = false;

    private Boolean pruneBlankNodeIdentifiers = false;

    private Boolean requireAll = false;

    private Boolean allowContainerSetOnType = false;

    // RDF conversion options :
    // http://www.w3.org/TR/json-ld-api/#serialize-rdf-as-json-ld-algorithm
    Boolean useRdfType = false;

    Boolean useNativeTypes = false;

    private boolean produceGeneralizedRdf = false;

    public String getEmbed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Embed getEmbedVal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEmbed(Boolean embed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEmbed(String embed) throws JsonLdError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEmbed(Embed embed) throws JsonLdError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getExplicit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExplicit(Boolean explicit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getOmitDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOmitDefault(Boolean omitDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getFrameExpansion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFrameExpansion(Boolean frameExpansion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getOmitGraph() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOmitGraph(Boolean omitGraph) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getPruneBlankNodeIdentifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPruneBlankNodeIdentifiers(Boolean pruneBlankNodeIdentifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getRequireAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequireAll(Boolean requireAll) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllowContainerSetOnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllowContainerSetOnType(Boolean allowContainerSetOnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getCompactArrays() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCompactArrays(Boolean compactArrays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getExpandContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpandContext(Object expandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getProcessingMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProcessingMode(String processingMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBase(String base) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getUseRdfType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUseRdfType(Boolean useRdfType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getUseNativeTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUseNativeTypes(Boolean useNativeTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getProduceGeneralizedRdf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProduceGeneralizedRdf(Boolean produceGeneralizedRdf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DocumentLoader getDocumentLoader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDocumentLoader(DocumentLoader documentLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: THE FOLLOWING ONLY EXIST SO I DON'T HAVE TO DELETE A LOT OF CODE,
    // REMOVE IT WHEN DONE
    public String format = null;

    public Boolean useNamespaces = false;

    public String outputForm = null;
}
