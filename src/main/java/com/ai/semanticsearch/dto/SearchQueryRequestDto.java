package com.ai.semanticsearch.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
public record SearchQueryRequestDto(
    @NotBlank
    String query
) {
}
