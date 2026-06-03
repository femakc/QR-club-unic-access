package com.examle.qr_club.mapper;

import com.examle.qr_club.DTO.QrCodeDto;
import com.examle.qr_club.models.QrCode;

public class QrCodeMapper {
    public static QrCodeDto qrCodeToQrCodeDto (QrCode qrCode) {
        return new QrCodeDto(
                qrCode.getId(),
                qrCode.getParticipant(),
                qrCode.getQrUuid()
        );
    }
}
