package com.colabdocs.collaborative_docs;

import com.colabdocs.collaborative_docs.entity.Document;
import com.colabdocs.collaborative_docs.repository.DocumentRepository;
import com.colabdocs.collaborative_docs.service.DocumentService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class DocumentServiceIntegrationTest {

    @Autowired
    private DocumentService service;

    @Autowired
    private DocumentRepository repository;

    private UUID documentId;

    @AfterEach
    void cleanUp() {
        if (documentId != null) {
            repository.deleteById(documentId);
        }
    }

    @Test
    void updateDocument_savesChangesToDatabase() {
        Document created = service.createDocument("Old title", "Old content");
        documentId = created.getId();

        service.updateDocument(documentId, "New title", "New content");

        Document reloaded = service.getDocumentById(documentId);
        assertEquals("New title", reloaded.getTitle());
        assertEquals("New content", reloaded.getContent());
    }
}
