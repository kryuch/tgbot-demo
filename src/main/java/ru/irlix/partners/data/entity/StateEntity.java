package ru.irlix.partners.data.entity;

import lombok.Getter;
import lombok.Setter;
import ru.irlix.partners.model.RegisterStateValue;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "state")
@Getter
@Setter
public class StateEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RegisterStateValue regValue;

    private String value;

    private String param;
}