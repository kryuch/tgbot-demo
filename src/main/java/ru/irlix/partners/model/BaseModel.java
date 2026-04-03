package ru.irlix.partners.model;

import lombok.Data;
import lombok.NonNull;
import org.joda.time.LocalDateTime;


@Data
public class BaseModel {

    protected LocalDateTime createdAt;

    protected LocalDateTime updatedAt;

    protected Boolean actual;
}
