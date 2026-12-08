package com.udacity.exercises.m23.service;

import com.udacity.exercises.m23.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DocumentService {

    private static final Logger log = LoggerFactory.getLogger(DocumentService.class);

    // TODO 1
    @Value("#{'${storage.base-path}' + '/' + '${storage.app-name}'}")
    private String defaultStoragePath;

    // TODO 4
    @Value("${cache.max-cacheable-bytes}")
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

    // TODO 2
    // TODO 3
    // TODO 4
    @Cacheable(cacheNames = "documents", key = "'document:' + #id",
            unless = "#result == null or #result.sizeBytes > #root.target.maxCacheableBytes")
    public Document getDocument(String id) {
        log.info("STORE LOAD: reading {} from the backing store", id);
        return backingStore.get(id);
    }

    // TODO 5
    // TODO 6
    @PreAuthorize("hasRole('ADMIN') or #document.owner == authentication.name")
    public void deleteDocument(Document document) {
        log.info("DELETE: removed {} owned by {}", document.id(), document.owner());
        backingStore.remove(document.id());
    }
}
