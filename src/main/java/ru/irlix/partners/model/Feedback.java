package ru.irlix.partners.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class Feedback extends BaseModel {

    private Long id;

    private User user;

    private String text;

}
