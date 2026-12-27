package com.colabdocs.collaborative_docs.exception;

import java.util.UUID;

public class DocumentNotFoundException extends RuntimeException{

    public DocumentNotFoundException(UUID id){
        super(" Document Not Found " + id );
    }

}
