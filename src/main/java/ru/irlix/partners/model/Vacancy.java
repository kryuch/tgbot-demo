package ru.irlix.partners.model;

import lombok.Data;
import org.joda.time.LocalDateTime;

@Data
public class Vacancy extends BaseModel {

    private Long id;

    private String title;

    private String text;

    private Technology technology;

    private Integer status;

}