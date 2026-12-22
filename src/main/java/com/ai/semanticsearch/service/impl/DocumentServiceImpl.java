package com.ai.semanticsearch.service.impl;

import com.ai.semanticsearch.dto.DocumentRequestDto;
import com.ai.semanticsearch.dto.DocumentResponseDto;
import com.ai.semanticsearch.service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {
    private final VectorStore vectorStore;

    @Override
    public DocumentResponseDto addDocuments(final List<DocumentRequestDto> documentsRequest) {
        final List<Document> documents = formDocuments(documentsRequest);
        vectorStore.add(documents);

        List<String> documentIds = documents.stream()
            .map(Document::getId)
            .toList();

        return DocumentResponseDto.builder()
            .createdCount(documents.size())
            .documentIds(documentIds)
            .build();

    }

    private List<Document> formDocuments(final List<DocumentRequestDto> documentsRequest) {
        return documentsRequest.stream()
            .map(document -> Document.builder()
                .text(document.text())
                .metadata(document.metadata())
                .build())
            .toList();
    }
}
