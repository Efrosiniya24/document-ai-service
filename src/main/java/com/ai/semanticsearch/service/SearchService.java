package com.ai.semanticsearch.service;

import com.ai.semanticsearch.dto.SearchQueryRequestDto;
import com.ai.semanticsearch.dto.SearchResponseDto;

import java.util.List;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
public interface SearchService {
    /**
     * Makes search with ai base on documents information
     *
     * @param query user request
     * @return documents with properly similarity
     */
    List<SearchResponseDto> search(SearchQueryRequestDto query);
}
