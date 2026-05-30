package com.examle.qr_club.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;


@Data
@Entity
public class QrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.REMOVE)
    @JoinColumn(name = "participant_id")
    private Participant participant;

    @Column(nullable = false, unique = true)
    private UUID qrUuid;
}
