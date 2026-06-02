package com.examle.qr_club.controller;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.exception.QrNotFoundException;
import com.examle.qr_club.models.QrCode;
import com.examle.qr_club.service.QrCodeService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/qr")
@AllArgsConstructor
public class QrCodeController {

    private QrCodeService qrCodeService;

    @GetMapping
    public Page<QrCode> findAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10")  int size
    ) {
        return qrCodeService.findAll(page, size);
    }

    @GetMapping("/{uuid}")
    public ParticipantDto getQrCode(@PathVariable("uuid") UUID uuid) {
        return qrCodeService.getQrCodeByUuidWithoutId(uuid)
                .orElseThrow(() -> new QrNotFoundException(
                        "QrCode with uuid " + uuid  + " not found"
        ));
    }
}
