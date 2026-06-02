package com.examle.qr_club.service;

import com.examle.qr_club.models.Participant;
import com.examle.qr_club.models.QrCode;
import com.examle.qr_club.repository.ParticipantRepository;
import com.examle.qr_club.repository.QrCodeRepository;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
@Primary
public class ParticipantServiceImp implements ParticipantsService {

    private final ParticipantRepository participantRepository;
    private final QrCodeRepository qrCodeRepository;

    @Override
    public Optional<Participant> getParticipantById(Long ID) {
        return participantRepository.getParticipantById(ID);
    }

    @Transactional
    @Override
    public Participant save(Participant participant) {

        Participant savedParticipant = participantRepository.save(participant);

        QrCode qrCode = new QrCode();
        qrCode.setQrUuid(UUID.randomUUID());
        qrCode.setParticipant(savedParticipant);
        qrCodeRepository.save(qrCode);

        return savedParticipant;
    }

    @Transactional
    public void deleteById(Long id) {
        participantRepository.deleteById(id);
    }

    @Override
    public Page<Participant> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return participantRepository.findAll(pageable);
    }

    @Override
    public Participant update(Participant participant) {
        return participantRepository.save(participant);
    }
}
