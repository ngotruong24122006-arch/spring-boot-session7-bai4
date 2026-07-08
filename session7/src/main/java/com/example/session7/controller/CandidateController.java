package com.example.session7.controller;

import com.example.session7.model.dto.request.CandidateCreateDTO;
import com.example.session7.model.dto.request.CandidateUpdateDTO;
import com.example.session7.model.entity.Candidate;
import com.example.session7.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public Candidate createCandidate(@Valid @RequestBody CandidateCreateDTO dto) {
        return candidateService.create(dto);
    }

    @PutMapping("/update/{id}")
    public Candidate updateCandidate(
            @PathVariable Integer id,
            @Valid @ModelAttribute CandidateUpdateDTO dto) {

        return candidateService.update(id, dto);
    }
}
