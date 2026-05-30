package com.examle.qr_club.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Participant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;

    @JsonIgnore
    @OneToOne(mappedBy = "participant", cascade = CascadeType.REMOVE)
    private QrCode qrCode;
}
