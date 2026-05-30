package com.examle.qr_club.service;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.models.QrCode;

import java.util.List;
import java.util.UUID;

public interface QrCodeService {
    ParticipantDto getQrCodeByUuidWithoutId(UUID UUID);
    List<QrCode> findAll();
}
