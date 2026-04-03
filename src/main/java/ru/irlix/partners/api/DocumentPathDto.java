package ru.irlix.partners.api;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DocumentPathDto(
        @JsonProperty("file_id")
        String fileId,
        @JsonProperty("file_unique_id")
        String fileUniqueId,
        @JsonProperty("file_size")
        String fileSize,
        @JsonProperty("file_path")
        String filePath
) {
}
