package com.colabdocs.collaborative_docs.controller;

import com.colabdocs.collaborative_docs.dto.DocumentRequest;
import com.colabdocs.collaborative_docs.dto.DocumentResponse;
import com.colabdocs.collaborative_docs.entity.Document;
import com.colabdocs.collaborative_docs.service.DocumentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;


@RequestMapping("/api/documents")
@RestController
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService){
        this.documentService = documentService;
    }

    @PostMapping
    public ResponseEntity<DocumentResponse> addDocument(@Valid @RequestBody DocumentRequest request){
        Document document = documentService.createDocument(request.title(), request.content());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(document.getId())
                .toUri();
        return ResponseEntity.created(location).body(DocumentResponse.from(document));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentResponse> getDocument(@PathVariable UUID id){
        Document document = documentService.getDocumentById(id);
        return ResponseEntity.ok().body(DocumentResponse.from(document));
    }

    @GetMapping
    public ResponseEntity<List<DocumentResponse>> getAllDocuments(){
        return ResponseEntity.ok().body(documentService.getAllDocuments().stream()
                .map(DocumentResponse::from)
                .toList()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentResponse> updateDocument(@PathVariable UUID id,@Valid @RequestBody DocumentRequest documentRequest){
        Document updated = documentService.updateDocument(id, documentRequest.title(), documentRequest.content());
        return ResponseEntity.ok().body(DocumentResponse.from(updated));    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable UUID id){
        documentService.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }


}
