package com.examle.qr_club.repository;

import com.examle.qr_club.models.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {
    QrCode getQrCodeByQrUuid(UUID qrUuid);
}
