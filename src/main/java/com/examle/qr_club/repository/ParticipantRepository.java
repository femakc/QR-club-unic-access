package com.examle.qr_club.repository;

import com.examle.qr_club.models.Participant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    Participant getParticipantById(Long id);
}
