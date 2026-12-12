package com.deliveryhub.user.userservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name="profiles")
@Getter
@Setter
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 20)
    private String phone;

    @Column(length = 500)
    private String avatar_url;

    private Date birth_date;

    @Column(nullable = false, unique = true)
    private long user_id;

    private Date created_at;

    private Date updated_at;
}
