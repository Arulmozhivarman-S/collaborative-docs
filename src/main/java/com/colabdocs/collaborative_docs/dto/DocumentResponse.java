package com.colabdocs.collaborative_docs.dto;

import com.colabdocs.collaborative_docs.entity.Document;

import java.time.Instant;
import java.util.UUID;

public record DocumentResponse(UUID id, String title, String content, Instant createdAt, Instant updatedAt) {

    public static DocumentResponse from(Document document){
        return new DocumentResponse(document.getId(), document.getTitle(), document.getContent(), document.getCreatedAt(), document.getUpdatedAt());
    }

}
