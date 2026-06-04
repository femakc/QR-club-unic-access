package com.examle.qr_club.repository;

import com.examle.qr_club.models.Participant;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
    Optional<Participant> getParticipantById(Long id);

    Page<Participant> findAll(@NonNull Pageable pageable);
}
