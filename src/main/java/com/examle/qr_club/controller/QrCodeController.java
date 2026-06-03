package com.examle.qr_club.controller;

import com.examle.qr_club.DTO.ParticipantDtoWithoutId;
import com.examle.qr_club.DTO.QrCodeDto;
import com.examle.qr_club.exception.QrNotFoundException;
import com.examle.qr_club.mapper.QrCodeMapper;
import com.examle.qr_club.service.QrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/qr")
@RequiredArgsConstructor
public class QrCodeController {

    final private QrCodeService qrCodeService;

    @GetMapping
    public Page<QrCodeDto> findAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10")  int size
    ) {
        return qrCodeService.findAll(page, size)
                .map(QrCodeMapper::qrCodeToQrCodeDto);
    }

    @GetMapping("/{uuid}")
    public Optional<ParticipantDtoWithoutId> getQrCode(@PathVariable("uuid") UUID uuid) {
        return qrCodeService.getQrCodeByUuidWithoutId(uuid);
    }
}
