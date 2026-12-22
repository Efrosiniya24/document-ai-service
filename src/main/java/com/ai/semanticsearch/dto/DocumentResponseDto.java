package com.ai.semanticsearch.dto;

import lombok.Builder;

import java.util.List;

/**
 * @author yefrosiniya zinkovskaya
 * @since 13.12.2026
 */
@Builder
public record DocumentResponseDto(
    int createdCount,
    List<String> documentIds
) {
}
