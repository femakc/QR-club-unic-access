package com.examle.qr_club.service;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.exception.ParticipantNotFoundException;
import com.examle.qr_club.mapper.ParticipantMapper;
import com.examle.qr_club.models.Participant;
import com.examle.qr_club.models.QrCode;
import com.examle.qr_club.repository.ParticipantRepository;
import com.examle.qr_club.repository.QrCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Primary
public class ParticipantServiceImp implements ParticipantsService {

    private final ParticipantRepository participantRepository;
    private final QrCodeRepository qrCodeRepository;

    @Override
    public Optional<ParticipantDto> getParticipantById(Long ID) {
        Participant participant = participantRepository.getParticipantById(ID)
                .orElseThrow(() -> new ParticipantNotFoundException(
                        "Participant with id " + ID + " not found"
                ));
        return Optional.of(ParticipantMapper.toParticipantDto(participant));
    }

    @Transactional
    @Override
    public ParticipantDto save(Participant participant) {

        Participant savedParticipant = participantRepository.save(participant);

        QrCode qrCode = new QrCode();
        qrCode.setQrUuid(UUID.randomUUID());
        qrCode.setParticipant(savedParticipant);
        qrCodeRepository.save(qrCode);

        return ParticipantMapper.toParticipantDto(savedParticipant);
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
    public ParticipantDto update(Participant participant) {
        participantRepository.getParticipantById(participant.getId())
                .orElseThrow(() -> new ParticipantNotFoundException(
                        "Participant with id " + participant.getId() + " not found"
                ));

        Participant updateParticipant = participantRepository.save(participant);

        return ParticipantMapper.toParticipantDto(updateParticipant);
    }
}
