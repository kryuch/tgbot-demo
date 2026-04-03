package ru.irlix.partners.data.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "vacancy")
@Getter
@Setter
public class VacancyEntity extends BaseEntity implements Serializable {

    private String title;

    private String text;

    @ManyToOne
    @JoinColumn(name = "technology_id")
    private TechnologyEntity technology;

    private Integer status;

}