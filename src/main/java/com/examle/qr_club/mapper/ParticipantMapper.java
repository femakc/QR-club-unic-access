package com.examle.qr_club.mapper;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.DTO.ParticipantDtoWithoutId;
import com.examle.qr_club.models.Participant;

public class ParticipantMapper {
    public static ParticipantDto toParticipantDto(Participant participant) {
        return new ParticipantDto(
                participant.getId(),
                participant.getFirstName(),
                participant.getLastName(),
                participant.getMiddleName()
        );
    }

    public static ParticipantDtoWithoutId toParticipantDtoWithoutId(Participant participant) {
        return new ParticipantDtoWithoutId(
                participant.getFirstName(),
                participant.getLastName(),
                participant.getMiddleName()
        );
    }
}