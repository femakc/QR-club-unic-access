package com.examle.qr_club.controller;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.models.QrCode;
import com.examle.qr_club.service.QrCodeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/qr")
@AllArgsConstructor
public class QrCodeController {

    private QrCodeService qrCodeService;

    @GetMapping
    public List<QrCode> findAll() {
        return qrCodeService.findAll();
    }

    @GetMapping("/{uuid}")
    public ParticipantDto getQrCode(@PathVariable("uuid") UUID uuid) {
        return qrCodeService.getQrCodeByUuidWithoutId(uuid);
    }
}
