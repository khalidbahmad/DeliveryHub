package com.deliveryhub.user.userservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name="adPreferences")
@Getter
@Setter
public class AdPreference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private long user_id;

    private Boolean ads_enabled;

    @Column(nullable = false, length = 500)
    private String accepted_categories;

    private Date updated_at;
}
