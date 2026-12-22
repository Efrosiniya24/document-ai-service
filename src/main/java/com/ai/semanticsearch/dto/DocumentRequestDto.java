package com.ai.semanticsearch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

/**
 * @author yefrosiniya zinkovskaya
 * @since 11.12.2026
 */
public record DocumentRequestDto(
    @NotBlank
    String text,

    @NotNull
    Map<String, Object> metadata
) {
}
