package com.examle.qr_club.service;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.models.Participant;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface ParticipantsService {

    Optional<ParticipantDto> getParticipantById(Long ID);
    ParticipantDto save(Participant participant);
    Page<Participant> findAll(int page, int size);
    ParticipantDto update(Participant participant);
    void deleteById(Long id);
}
