package com.udacity.exercises.m23.service;

import com.udacity.exercises.m23.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DocumentService {

    private static final Logger log = LoggerFactory.getLogger(DocumentService.class);

    // LEARNER_TODO 1: Have Spring inject a computed storage path into this field.
    // The value should be a single expression that reads two separate properties
    // (storage.base-path and storage.app-name from application.properties) and joins
    // them with a "/" in between, so this ends up holding "/storage/documents". Use the
    // same value-injection annotation you would use to pull a single property into a
    // field, but give it a SpEL expression instead of a plain placeholder, so each
    // property placeholder is evaluated and the two results are concatenated.
    // Until you do, this field stays null.
    private String defaultStoragePath;

    // LEARNER_TODO 4 (part a of b): Have Spring inject the size threshold into this
    // field by reading the cache.max-cacheable-bytes property. This is a plain
    // property read (no expression needed). The value is used in part b to decide
    // which documents are too large to cache. Until you do, this field stays 0.
    private long maxCacheableBytes;

    private final Map<String, Document> backingStore = new HashMap<>();

    public DocumentService() {
        backingStore.put("doc-1", new Document("doc-1", "roadmap.md", "alice", 4_096));
        backingStore.put("doc-2", new Document("doc-2", "budget.xlsx", "alice", 12_288));
        backingStore.put("doc-3", new Document("doc-3", "backup.zip", "alice", 5_242_880));
    }

    public String getDefaultStoragePath() {
        return defaultStoragePath;
    }

    public long getMaxCacheableBytes() {
        return maxCacheableBytes;
    }

    // LEARNER_TODO 2: Look up and return the document with the given id from the
    // in-memory backingStore (a Map keyed by id). Before returning, log an info line
    // such as "STORE LOAD: reading {} from the backing store" passing the id, so you
    // can SEE in the console whether a real lookup happened or the value came from a
    // cache.
    //
    // LEARNER_TODO 3: Cache the result of this method under a named cache, so a
    // repeated read of the same id is served from the cache instead of running this
    // method again. Add the method-level caching annotation that stores a method's
    // return value, give the cache the name "documents", and build the cache key from
    // the id argument as an expression that produces "document:" followed by the id
    // value (for example, "document:doc-1"). Refer to the method argument by name
    // inside the expression.
    //
    // LEARNER_TODO 4 (part b of b): Extend that same caching annotation so a document
    // larger than the threshold is never cached. The caching annotation has two veto
    // attributes: one evaluated BEFORE the method runs (it sees only the arguments) and
    // one evaluated AFTER the method returns (it can also see the returned value).
    // Because the size lives on the returned document and not in an argument, you need
    // the post-method veto attribute. Use it to skip caching when the result is null,
    // or when the returned document's size in bytes is greater than the maxCacheableBytes
    // field from part a. Reach the returned object and this bean's own field from inside
    // that expression.
    public Document getDocument(String id) {
        // Stub: always returns null and never logs a load, so nothing is ever cached
        // until you implement the lookup above.
        return null;
    }

    // LEARNER_TODO 5 (part a of b): This delete is the method you will protect. Its
    // body is already written (it removes the given document from the backingStore and
    // logs a line); leave the body as-is. Part b lives in the SecurityConfig class,
    // where you switch on the machinery that lets a method-level authorization rule run
    // before this method.
    //
    // LEARNER_TODO 6: Guard this method so it runs only when the caller is allowed to
    // delete this document. Add the method-level annotation that checks an authorization
    // expression BEFORE the method runs, and write the expression to allow the call when
    // EITHER the current user holds the ADMIN role OR the current user's name equals the
    // owner field of the document argument, joined with an "or". For the role half, use
    // the built-in role-check helper that takes the role name (it adds the ROLE_ prefix
    // for you). For the owner half, refer to the method argument by name using the
    // leading-hash form to reach its owner field, and read the signed-in user's name from
    // the authentication object exposed inside the expression. When the rule fails,
    // Spring blocks the call by throwing instead of running this method.
    public void deleteDocument(Document document) {
        log.info("DELETE: removed {} owned by {}", document.id(), document.owner());
        backingStore.remove(document.id());
    }
}
