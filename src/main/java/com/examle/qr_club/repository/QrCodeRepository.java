package com.examle.qr_club.repository;

import com.examle.qr_club.models.QrCode;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Long> {
    Optional<QrCode> getQrCodeByQrUuid(UUID qrUuid);
    Page<QrCode> findAll(@NonNull Pageable pageable);
}