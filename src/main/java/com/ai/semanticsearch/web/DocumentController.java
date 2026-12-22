package com.ai.semanticsearch.web;

import com.ai.semanticsearch.dto.DocumentRequestDto;
import com.ai.semanticsearch.dto.DocumentResponseDto;
import com.ai.semanticsearch.service.DocumentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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
@RequestMapping("/document")
public class DocumentController {
    private final DocumentService documentService;

    @PostMapping
    public ResponseEntity<DocumentResponseDto> addDocument(
        @NotEmpty @Valid @RequestBody final List<DocumentRequestDto> documents
    ) {
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(documentService.addDocuments(documents));
    }
}
