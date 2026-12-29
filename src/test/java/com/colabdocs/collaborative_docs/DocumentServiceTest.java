package com.colabdocs.collaborative_docs;

import com.colabdocs.collaborative_docs.entity.Document;
import com.colabdocs.collaborative_docs.exception.DocumentNotFoundException;
import com.colabdocs.collaborative_docs.repository.DocumentRepository;
import com.colabdocs.collaborative_docs.service.DocumentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DocumentServiceTest {

    @Mock
    private DocumentRepository repository;

    private DocumentService service;

    @BeforeEach
    void setUp() {
        service = new DocumentService(repository);
    }

    @Test
    void getDocumentById_returnsDocument_whenItExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        Document document = new Document("Title", "Content");
        when(repository.findById(id)).thenReturn(Optional.of(document));

        // Act
        Document result = service.getDocumentById(id);
        // Assert
        assertSame(document, result);
    }

    @Test
    void getDocumentById_throws_whenDocumentIsMissing() {
        UUID id = UUID.randomUUID();
        Document document = new Document("Title", "content");
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows( DocumentNotFoundException.class , () -> service.getDocumentById(id));
    }

    @Test
    void updateDocument_changesTitleAndContent() {

        UUID id = UUID.randomUUID();
        Document document = new Document("Old title", "Old content");
        when(repository.findById(id)).thenReturn(Optional.of(document));

        Document result = service.updateDocument(id, "New title", "New content");

        assertEquals("New title", result.getTitle());
        assertEquals("New content", result.getContent());
    }

    @Test
    void deleteDocument_throws_andDeletesNothing_whenDocumentIsMissing() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThrows(DocumentNotFoundException.class, () -> service.deleteDocument(id));

        verify(repository, never()).delete(any());
    }

}
