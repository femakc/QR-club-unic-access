package com.examle.qr_club.controller;

import com.examle.qr_club.exception.ParticipantNotFoundException;
import com.examle.qr_club.models.Participant;
import com.examle.qr_club.service.ParticipantsService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/participant")
@AllArgsConstructor
public class ParticipantController {
    private ParticipantsService participantsService;

    @GetMapping
    public Page<Participant> getAllParticipants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return participantsService.findAll(page, size);
    }

    @GetMapping("/{id}")
    public Participant getParticipantById(@PathVariable Long id) {
        return participantsService.getParticipantById(id)
                .orElseThrow(() -> new ParticipantNotFoundException(
                        "Participant with id " + id + " not found"
                ));
    }

    @PutMapping("/update-participant")
    public Participant updateParticipant(@RequestBody Participant participant) {

        participantsService.getParticipantById(participant.getId())
                .orElseThrow(() -> new ParticipantNotFoundException(
                        "Participant with id " + participant.getId() + " not found"
                ));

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
