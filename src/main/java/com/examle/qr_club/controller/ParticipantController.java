package com.examle.qr_club.controller;

import com.examle.qr_club.DTO.ParticipantDto;
import com.examle.qr_club.mapper.ParticipantMapper;
import com.examle.qr_club.models.Participant;
import com.examle.qr_club.service.ParticipantsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/participant")
@RequiredArgsConstructor
public class ParticipantController {
    final private ParticipantsService participantsService;

    @GetMapping
    public Page<ParticipantDto> getAllParticipants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return participantsService.findAll(page, size)
                .map(ParticipantMapper::toParticipantDto);
    }

    @GetMapping("/{id}")
    public Optional<ParticipantDto> getParticipantById(@PathVariable Long id) {
        return participantsService.getParticipantById(id);
    }

    @PutMapping("/update-participant")
    public ParticipantDto updateParticipant(@RequestBody Participant participant) {
        return participantsService.update(participant);
    }

    @PostMapping("/save_participant")
    public ParticipantDto createParticipant(@RequestBody Participant participant) {
        return participantsService.save(participant);
    }

    @DeleteMapping("/delete-participant/{id}")
    public void deleteParticipant(@PathVariable Long id) {
        participantsService.deleteById(id);
    }
}


//@Service
//public class Myservice{
//    @Transactional
//    public void test1() {
//        test2();
//    }
//
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
//    public void test2() {}
//}