package com.udacity.exercises.m23;

import com.udacity.exercises.m23.service.DocumentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoRunner.class);

    private final DocumentService documentService;

    public DemoRunner(DocumentService documentService) {
        this.documentService = documentService;
    }

    // This runner is provided for you. It drives all three behaviors so you can run the
    // app and watch the console after each task. You do not edit it; it simply calls the
    // service the way the instructions describe.
    @Override
    public void run(String... args) {
        log.info("--- document vault demo ---");

        // Reads the computed storage path (task 1).
        log.info("Computed storage path: {}", documentService.getDefaultStoragePath());
        log.info("Documents over {} bytes are never cached", documentService.getMaxCacheableBytes());

        // Reads a small document twice; once getDocument is real and cached
        // (tasks 2 and 3), only the first read should log a STORE LOAD line.
        log.info("Reading doc-1 twice (small, cacheable):");
        documentService.getDocument("doc-1");
        documentService.getDocument("doc-1");

        // Reads a large document twice; once the size veto is in place (task 4),
        // BOTH reads should log a STORE LOAD line, because the large one is never cached.
        log.info("Reading doc-3 twice (large, not cacheable):");
        documentService.getDocument("doc-3");
        documentService.getDocument("doc-3");

        // Tries the same delete under three identities. Once the authorization rule is in
        // place (tasks 5 and 6), the owner and the admin are allowed and the third user is
        // denied. Skipped until getDocument returns a real document.
        var doc1 = documentService.getDocument("doc-1");
        if (doc1 == null) {
            log.info("(skipping the delete demo: implement getDocument first so there is a document to delete)");
        } else {
            tryDelete("alice", "ROLE_USER", doc1);     // owner   -> allowed
            tryDelete("admin", "ROLE_ADMIN", doc1);    // admin   -> allowed
            tryDelete("mallory", "ROLE_USER", doc1);   // neither -> denied
        }

        log.info("--- demo complete ---");
    }

    private void tryDelete(String username, String role, com.udacity.exercises.m23.Document document) {
        authenticateAs(username, role);
        try {
            documentService.deleteDocument(document);
            log.info("{} ({}) was ALLOWED to delete {}", username, role, document.id());
        } catch (AccessDeniedException denied) {
            log.info("{} ({}) was DENIED deleting {}", username, role, document.id());
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

    private void authenticateAs(String username, String role) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                username, "n/a", AuthorityUtils.createAuthorityList(role));
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
    }
}
