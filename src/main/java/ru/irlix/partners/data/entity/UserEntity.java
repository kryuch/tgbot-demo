package ru.irlix.partners.data.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "users")
@Getter
@Setter
public class UserEntity extends BaseEntity implements Serializable {

    private String firstname;

    private String lastname;

    private String organisation;

    private Long telegramId;

    private String username;

    private String email;

    private Long permissions;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "state_id")
    private StateEntity state;

    private boolean comebackFlag = true;
}