package com.ai.semanticsearch.web;

import com.ai.semanticsearch.dto.SearchQueryRequestDto;
import com.ai.semanticsearch.dto.SearchResponseDto;
import com.ai.semanticsearch.service.SearchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/search")
public class SearchController {
    private final SearchService searchService;

    @PostMapping
    public ResponseEntity<List<SearchResponseDto>> search(@Valid @RequestBody final SearchQueryRequestDto query) {
        return ResponseEntity.ok(searchService.search(query));
    }
}
