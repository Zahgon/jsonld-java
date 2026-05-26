package com.github.jsonldjava.core;

import static com.github.jsonldjava.core.RDFDatasetUtils.parseNQuads;
import static com.github.jsonldjava.core.RDFDatasetUtils.toNQuad;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import com.github.jsonldjava.utils.Obj;

class NormalizeUtils {

    private final UniqueNamer namer;

    private final Map<String, Object> bnodes;

    private final List<Object> quads;

    private final JsonLdOptions options;

    public NormalizeUtils(List<Object> quads, Map<String, Object> bnodes, UniqueNamer namer, JsonLdOptions options) {
        this.options = options;
        this.quads = quads;
        this.bnodes = bnodes;
        this.namer = namer;
    }

    // generates unique and duplicate hashes for bnodes
    public Object hashBlankNodes(Collection<String> unnamed_) throws JsonLdError {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class HashResult {

        String hash;

        UniqueNamer pathNamer;
    }

    /**
     * Produces a hash for the paths of adjacent bnodes for a bnode,
     * incorporating all information about its subgraph of bnodes. This method
     * will recursively pick adjacent bnode permutations that produce the
     * lexicographically-least 'path' serializations.
     *
     * @param id
     *            the ID of the bnode to hash paths for.
     * @param bnodes
     *            the map of bnode quads.
     * @param namer
     *            the canonical bnode namer.
     * @param pathNamer
     *            the namer used to assign names to adjacent bnodes.
     * @param callback
     *            (err, result) called once the operation completes.
     */
    private static HashResult hashPaths(String id, Map<String, Object> bnodes, UniqueNamer namer, UniqueNamer pathNamer) {
        try {
            // create SHA-1 digest
            final MessageDigest md = MessageDigest.getInstance("SHA-1");
            final Map<String, List<String>> groups = new LinkedHashMap<String, List<String>>();
            List<String> groupHashes;
            final List<Object> quads = (List<Object>) ((Map<String, Object>) bnodes.get(id)).get("quads");
            for (int hpi = 0; ; hpi++) {
                if (hpi == quads.size()) {
                    // done , hash groups
                    groupHashes = new ArrayList<String>(groups.keySet());
                    Collections.sort(groupHashes);
                    for (int hgi = 0; ; hgi++) {
                        if (hgi == groupHashes.size()) {
                            final HashResult res = new HashResult();
                            res.hash = encodeHex(md.digest());
                            res.pathNamer = pathNamer;
                            return res;
                        }
                        // digest group hash
                        final String groupHash = groupHashes.get(hgi);
                        md.update(groupHash.getBytes("UTF-8"));
                        // choose a path and namer from the permutations
                        String chosenPath = null;
                        UniqueNamer chosenNamer = null;
                        final Permutator permutator = new Permutator(groups.get(groupHash));
                        while (true) {
                            Boolean contPermutation = false;
                            Boolean breakOut = false;
                            final List<String> permutation = permutator.next();
                            UniqueNamer pathNamerCopy = pathNamer.clone();
                            // build adjacent path
                            String path = "";
                            final List<String> recurse = new ArrayList<String>();
                            for (final String bnode : permutation) {
                                // use canonical name if available
                                if (namer.isNamed(bnode)) {
                                    path += namer.getName(bnode);
                                } else {
                                    // recurse if bnode isn't named in the path
                                    // yet
                                    if (!pathNamerCopy.isNamed(bnode)) {
                                        recurse.add(bnode);
                                    }
                                    path += pathNamerCopy.getName(bnode);
                                }
                                // skip permutation if path is already >= chosen
                                // path
                                if (chosenPath != null && path.length() >= chosenPath.length() && path.compareTo(chosenPath) > 0) {
                                    // return nextPermutation(true);
                                    if (permutator.hasNext()) {
                                        contPermutation = true;
                                    } else {
                                        // digest chosen path and update namer
                                        md.update(chosenPath.getBytes("UTF-8"));
                                        pathNamer = chosenNamer;
                                        // hash the nextGroup
                                        breakOut = true;
                                    }
                                    break;
                                }
                            }
                            // if we should do the next permutation
                            if (contPermutation) {
                                continue;
                            }
                            // if we should stop processing this group
                            if (breakOut) {
                                break;
                            }
                            // does the next recursion
                            for (int nrn = 0; ; nrn++) {
                                if (nrn == recurse.size()) {
                                    // return nextPermutation(false);
                                    if (chosenPath == null || path.compareTo(chosenPath) < 0) {
                                        chosenPath = path;
                                        chosenNamer = pathNamerCopy;
                                    }
                                    if (!permutator.hasNext()) {
                                        // digest chosen path and update namer
                                        md.update(chosenPath.getBytes("UTF-8"));
                                        pathNamer = chosenNamer;
                                        // hash the nextGroup
                                        breakOut = true;
                                    }
                                    break;
                                }
                                // do recursion
                                final String bnode = recurse.get(nrn);
                                final HashResult result = hashPaths(bnode, bnodes, namer, pathNamerCopy);
                                path += pathNamerCopy.getName(bnode) + "<" + result.hash + ">";
                                pathNamerCopy = result.pathNamer;
                                // skip permutation if path is already >= chosen
                                // path
                                if (chosenPath != null && path.length() >= chosenPath.length() && path.compareTo(chosenPath) > 0) {
                                    // return nextPermutation(true);
                                    if (!permutator.hasNext()) {
                                        // digest chosen path and update namer
                                        md.update(chosenPath.getBytes("UTF-8"));
                                        pathNamer = chosenNamer;
                                        // hash the nextGroup
                                        breakOut = true;
                                    }
                                    break;
                                }
                                // do next recursion
                            }
                            // if we should stop processing this group
                            if (breakOut) {
                                break;
                            }
                        }
                    }
                }
                // get adjacent bnode
                final Map<String, Object> quad = (Map<String, Object>) quads.get(hpi);
                String bnode = getAdjacentBlankNodeName((Map<String, Object>) quad.get("subject"), id);
                String direction = null;
                if (bnode != null) {
                    // normal property
                    direction = "p";
                } else {
                    bnode = getAdjacentBlankNodeName((Map<String, Object>) quad.get("object"), id);
                    if (bnode != null) {
                        // reverse property
                        direction = "r";
                    }
                }
                if (bnode != null) {
                    // get bnode name (try canonical, path, then hash)
                    String name;
                    if (namer.isNamed(bnode)) {
                        name = namer.getName(bnode);
                    } else if (pathNamer.isNamed(bnode)) {
                        name = pathNamer.getName(bnode);
                    } else {
                        name = hashQuads(bnode, bnodes, namer);
                    }
                    // hash direction, property, end bnode name/hash
                    final MessageDigest md1 = MessageDigest.getInstance("SHA-1");
                    // String toHash = direction + (String) ((Map<String,
                    // Object>) quad.get("predicate")).get("value") + name;
                    md1.update(direction.getBytes("UTF-8"));
                    md1.update(((String) ((Map<String, Object>) quad.get("predicate")).get("value")).getBytes("UTF-8"));
                    md1.update(name.getBytes("UTF-8"));
                    final String groupHash = encodeHex(md1.digest());
                    if (groups.containsKey(groupHash)) {
                        groups.get(groupHash).add(bnode);
                    } else {
                        final List<String> tmp = new ArrayList<String>();
                        tmp.add(bnode);
                        groups.put(groupHash, tmp);
                    }
                }
            }
        } catch (final NoSuchAlgorithmException e) {
            // TODO: i don't expect that SHA-1 is even NOT going to be
            // available?
            // look into this further
            throw new RuntimeException(e);
        } catch (final UnsupportedEncodingException e) {
            // TODO: i don't expect that UTF-8 is ever not going to be available
            // either
            throw new RuntimeException(e);
        }
    }

    /**
     * Hashes all of the quads about a blank node.
     *
     * @param id
     *            the ID of the bnode to hash quads for.
     * @param bnodes
     *            the mapping of bnodes to quads.
     * @param namer
     *            the canonical bnode namer.
     *
     * @return the new hash.
     */
    private static String hashQuads(String id, Map<String, Object> bnodes, UniqueNamer namer) {
        // return cached hash
        if (((Map<String, Object>) bnodes.get(id)).containsKey("hash")) {
            return (String) ((Map<String, Object>) bnodes.get(id)).get("hash");
        }
        // serialize all of bnode's quads
        final List<Map<String, Object>> quads = (List<Map<String, Object>>) ((Map<String, Object>) bnodes.get(id)).get("quads");
        final List<String> nquads = new ArrayList<String>();
        for (int i = 0; i < quads.size(); ++i) {
            nquads.add(toNQuad((RDFDataset.Quad) quads.get(i), quads.get(i).get("name") != null ? (String) ((Map<String, Object>) quads.get(i).get("name")).get("value") : null, id));
        }
        // sort serialized quads
        Collections.sort(nquads);
        // return hashed quads
        final String hash = sha1hash(nquads);
        ((Map<String, Object>) bnodes.get(id)).put("hash", hash);
        return hash;
    }

    /**
     * A helper class to sha1 hash all the strings in a collection
     *
     * @param nquads
     * @return
     */
    private static String sha1hash(Collection<String> nquads) {
        try {
            // create SHA-1 digest
            final MessageDigest md = MessageDigest.getInstance("SHA-1");
            for (final String nquad : nquads) {
                md.update(nquad.getBytes("UTF-8"));
            }
            return encodeHex(md.digest());
        } catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (final UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    // TODO: this is something to optimize
    private static String encodeHex(final byte[] data) {
        String rval = "";
        for (final byte b : data) {
            rval += String.format("%02x", b);
        }
        return rval;
    }

    /**
     * A helper function that gets the blank node name from an RDF quad node
     * (subject or object). If the node is a blank node and its value does not
     * match the given blank node ID, it will be returned.
     *
     * @param node
     *            the RDF quad node.
     * @param id
     *            the ID of the blank node to look next to.
     *
     * @return the adjacent blank node name or null if none was found.
     */
    private static String getAdjacentBlankNodeName(Map<String, Object> node, String id) {
        return "blank node".equals(node.get("type")) && (!node.containsKey("value") || !Obj.equals(node.get("value"), id)) ? (String) node.get("value") : null;
    }

    private static class Permutator {

        private final List<String> list;

        private boolean done;

        private final Map<String, Boolean> left;

        public Permutator(List<String> list) {
            this.list = (List<String>) JsonLdUtils.clone(list);
            Collections.sort(this.list);
            this.done = false;
            this.left = new LinkedHashMap<String, Boolean>();
            for (final String i : this.list) {
                this.left.put(i, true);
            }
        }

        /**
         * Returns true if there is another permutation.
         *
         * @return true if there is another permutation, false if not.
         */
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the next permutation. Call hasNext() to ensure there is another
         * one first.
         *
         * @return the next permutation.
         */
        public List<String> next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
