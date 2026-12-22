package com.ai.semanticsearch.service;

import com.ai.semanticsearch.dto.DocumentRequestDto;
import com.ai.semanticsearch.dto.DocumentResponseDto;

import java.util.List;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
public interface DocumentService {
    /**
     * Adds documents to vector store
     *
     * @param documentsRequest document data
     * @return the count of added documents and their ids
     */
    DocumentResponseDto addDocuments(List<DocumentRequestDto> documentsRequest);
}
