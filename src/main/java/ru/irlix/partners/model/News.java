package ru.irlix.partners.model;

import lombok.Data;
import org.joda.time.LocalDateTime;

@Data
public class News extends BaseModel {

    private Long id;

    private String title;

    private String text;

    private Integer status;

    private LocalDateTime publishedAt;
}
