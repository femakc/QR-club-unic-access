package com.examle.qr_club.service;

import com.examle.qr_club.models.Participant;

import java.util.List;

public interface ParticipantsService {

    Participant getParticipantById(Long ID);
    Participant save(Participant participant);
    List<Participant> findAll();
    Participant update(Participant participant);
    void deleteById(Long id);
}
