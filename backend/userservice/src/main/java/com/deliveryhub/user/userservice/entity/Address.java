package com.deliveryhub.user.userservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name="addresses")
@Getter
@Setter
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 50)
    private String label;

    @Column(nullable = false, length = 500)
    private String street;

    @Column(nullable = false, length = 100)
    private String city;

    @Column(length = 20)
    private String postal_code;

    @Column(nullable = false)
    private float latitude;

    @Column(nullable = false)
    private float longitude;

    private Boolean is_default;

    @Column(nullable = false)
    private long user_id;

    private Date created_at;
    private Date updated_at;
}
