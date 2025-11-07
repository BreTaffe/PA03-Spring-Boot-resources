package edu.famu.cop3060.resources.dto;

import java.util.List;

/**
 * Simple DTO for Part 1.
 * Using a Java record to keep DTO immutable and concise.
 */
public record ResourceDTO(
        String id,
        String name,
        String category,
        String location,
        String url,
        List<String> tags
) {}

