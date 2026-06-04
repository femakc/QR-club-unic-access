package com.examle.qr_club.DTO;

import com.examle.qr_club.models.Participant;

import java.util.UUID;

public record QrCodeDto(
        Long id,
        Participant participant,
        UUID qrUuid
) {}
