package com.examle.qr_club.controller;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.models.Participant;
import com.examle.qr_club.repository.ParticipantRepository;
import com.examle.qr_club.service.ParticipantsService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/participant")
@AllArgsConstructor
public class ParticipantController {
    private ParticipantsService participantsService;

    @GetMapping
    public List<Participant> getAllParticipants() {

        return participantsService.findAll();
    }

    @GetMapping("/{id}")
    public Participant getParticipantById(@PathVariable Long id) {
        return participantsService.getParticipantById(id);
    }

    @PutMapping("/update-participant")
    public Participant updateParticipant(@RequestBody Participant participant) {
        return participantsService.update(participant);
    }

    @PostMapping("/save_participant")
    public Participant createParticipant(@RequestBody Participant participant) {
        return participantsService.save(participant);
    }

    @DeleteMapping("/delete-participant/{id}")
    public void deleteParticipant(@PathVariable Long id) {
        participantsService.deleteById(id);
    }
}
