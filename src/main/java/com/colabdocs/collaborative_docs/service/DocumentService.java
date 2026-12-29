package com.colabdocs.collaborative_docs.service;

import com.colabdocs.collaborative_docs.entity.Document;
import com.colabdocs.collaborative_docs.exception.DocumentNotFoundException;
import com.colabdocs.collaborative_docs.repository.DocumentRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository){
        this.repository = repository;
    }

    public Document createDocument(String title, String content){
        return repository.save(new Document(title, content));
    }

    public Document getDocumentById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new DocumentNotFoundException(id));
    }

    public List<Document> getAllDocuments(){
        return repository.findAll();
    }

    @Transactional
    public Document updateDocument(UUID id, String title, String content){

        Document document = getDocumentById(id);

        document.setTitle(title);
        document.setContent(content);
        return document;
    }

    @Transactional
    public void deleteDocument(UUID id){
            Document document = getDocumentById(id);
            repository.delete(document);
    }


}
