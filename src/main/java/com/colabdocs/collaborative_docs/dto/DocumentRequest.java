package com.colabdocs.collaborative_docs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DocumentRequest(@NotBlank @Size(max = 255) String title, String content) {
}
