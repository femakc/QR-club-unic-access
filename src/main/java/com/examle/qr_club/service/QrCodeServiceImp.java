package com.examle.qr_club.service;

import com.examle.qr_club.DTO.ParticipantDtoWithoutId;
import com.examle.qr_club.exception.ParticipantNotFoundException;
import com.examle.qr_club.exception.QrNotFoundException;
import com.examle.qr_club.mapper.ParticipantMapper;
import com.examle.qr_club.models.Participant;
import com.examle.qr_club.models.QrCode;
import com.examle.qr_club.repository.QrCodeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Primary
public class QrCodeServiceImp implements QrCodeService {

    private final QrCodeRepository qrCodeRepository;

    @Transactional
    @Override
    public Optional<ParticipantDtoWithoutId> getQrCodeByUuidWithoutId(UUID qrUuid) {
        QrCode qrCode = qrCodeRepository.getQrCodeByQrUuid(qrUuid)
                .orElseThrow(() -> new QrNotFoundException(
                        "qrCode not found with uuid " + qrUuid.toString()
                ));

        Participant participant = Optional.ofNullable(qrCode.getParticipant())
                .orElseThrow(
                        () -> new ParticipantNotFoundException(
                                "participant  not found with uuid " + qrUuid.toString()
                        )
                );

        qrCode.setQrUuid(UUID.randomUUID());

        return Optional.of(ParticipantMapper.toParticipantDtoWithoutId(participant));
    }

    @Override
    public Page<QrCode> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return qrCodeRepository.findAll(pageable);
    }
}
