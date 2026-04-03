package ru.irlix.partners.model;


import lombok.Data;
import org.joda.time.LocalDateTime;

import java.io.Serializable;

@Data
public class Response extends BaseModel implements Serializable {

    private User user;
    private Vacancy vacancy;
    private Long id;
    private Integer rate;
    private String cvUrl;
}
