package com.ai.semanticsearch.service.impl;

import com.ai.semanticsearch.dto.SearchQueryRequestDto;
import com.ai.semanticsearch.dto.SearchResponseDto;
import com.ai.semanticsearch.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStoreRetriever;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {
    private static final int TOP_K = 5;
    private static final Double SIMILARITY_THRESHOLD = 0.0;

    private final VectorStoreRetriever vectorStoreRetriever;

    @Override
    public List<SearchResponseDto> search(final SearchQueryRequestDto query) {
        final String queryRequest = query.query();

        final SearchRequest searchRequest = SearchRequest.builder()
            .topK(TOP_K)
            .query(queryRequest)
            .similarityThreshold(SIMILARITY_THRESHOLD)
            .build();

        final List<Document> documents = vectorStoreRetriever.similaritySearch(searchRequest);
        return documents.stream()
            .map(document ->
                SearchResponseDto.builder()
                    .documentBody(document.getText())
                    .documentName(String.valueOf(
                        document.getMetadata().getOrDefault("name", "Untitled"))
                    )
                    .similarityScore(document.getScore())
                    .build()
            )
            .toList();
    }
}
