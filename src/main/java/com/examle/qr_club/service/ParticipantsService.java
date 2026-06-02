package com.examle.qr_club.service;

import com.examle.qr_club.models.Participant;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface ParticipantsService {

    Optional<Participant> getParticipantById(Long ID);
    Participant save(Participant participant);
    Page<Participant> findAll(int page, int size);
    Participant update(Participant participant);
    void deleteById(Long id);
}
