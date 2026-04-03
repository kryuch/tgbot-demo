package ru.irlix.partners.model;

import lombok.Data;

@Data
public class State {

    private Long Id;

    private RegisterStateValue regValue;

    private String value;

    private String param;
}