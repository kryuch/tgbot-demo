package ru.irlix.partners.data.entity;

import lombok.Getter;
import lombok.Setter;
import ru.irlix.partners.model.statistic.ClickCommandType;

import javax.persistence.*;

@Entity
@Table(name = "logs")
@Getter
@Setter
public class LogEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    private ClickCommandType command;

    private String parameter;
}
