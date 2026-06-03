package com.examle.qr_club.service;

import com.examle.qr_club.DTO.ParticipantDtoWithoutId;
import com.examle.qr_club.models.QrCode;
import org.springframework.data.domain.Page;

import java.util.Optional;
import java.util.UUID;

public interface QrCodeService {
    Optional<ParticipantDtoWithoutId> getQrCodeByUuidWithoutId(UUID UUID);
    Page<QrCode> findAll(int page, int size);
}
