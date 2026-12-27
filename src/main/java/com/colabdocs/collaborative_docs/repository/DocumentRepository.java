package com.colabdocs.collaborative_docs.repository;

import com.colabdocs.collaborative_docs.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;


public interface DocumentRepository extends JpaRepository<Document, UUID> {
}
