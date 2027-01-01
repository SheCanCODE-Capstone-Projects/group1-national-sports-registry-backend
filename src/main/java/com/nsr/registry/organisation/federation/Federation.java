package com.nsr.registry.organisation.federation;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "federations")
@Getter
@Setter
@NoArgsConstructor
public class Federation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long federationId;

    @Column(nullable = false, length = 150)
    private String federationName;

    @Column(unique = true, length = 30)
    private String acronym;

    @Column(unique = true, length = 100)
    private String registrationNumber;

    @Column(length = 150)
    private String email;

    @Column(length = 20)
    private String phoneNumber;

    private String address;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
}