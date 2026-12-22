package com.ai.semanticsearch.dto;

import lombok.Builder;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
@Builder
public record SearchResponseDto(
    String documentName,
    String documentBody,
    Double similarityScore
) {
}
