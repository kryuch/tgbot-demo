package ru.irlix.partners.data.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "responce")
@Getter
@Setter
public class ResponseEntity extends BaseEntity implements Serializable {

    private Integer rate;

    private String cvUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vacancy_id")
    private VacancyEntity vacancy;
}
