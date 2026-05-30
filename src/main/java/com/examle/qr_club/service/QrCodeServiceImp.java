package com.examle.qr_club.service;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.exception.ParticipantNotFoundException;
import com.examle.qr_club.exception.QrNotFoundException;
import com.examle.qr_club.models.Participant;
import com.examle.qr_club.models.QrCode;
import com.examle.qr_club.repository.QrCodeRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Primary
public class QrCodeServiceImp implements QrCodeService {

    private final QrCodeRepository qrCodeRepository;

    @Transactional
    @Override
    public ParticipantDto getQrCodeByUuidWithoutId(UUID qrUuid) {
        QrCode qrCode = qrCodeRepository.getQrCodeByQrUuid(qrUuid);

        if (qrCode == null) {
            throw new QrNotFoundException(
                    "qrCode not found with uuid " + qrUuid.toString()
            );
        }

        Participant participant = qrCode.getParticipant();

        if  (participant == null) {
            throw new ParticipantNotFoundException(
                    "participant not found with uuid " + qrUuid.toString()
            );
        }

        qrCode.setQrUuid(UUID.randomUUID());

        return new ParticipantDto(
                participant.getFirstName(),
                participant.getLastName(),
                participant.getMiddleName()
        );
    }

    @Override
    public List<QrCode> findAll() {
        return qrCodeRepository.findAll();
    }
}
