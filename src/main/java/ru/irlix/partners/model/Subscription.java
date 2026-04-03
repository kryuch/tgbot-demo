package ru.irlix.partners.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class Subscription {

    private final Long id;

    private final User user;

    private final Technology technology;

    private final Boolean actual;

}
