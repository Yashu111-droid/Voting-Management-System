package com.Votezy.controller;

import com.Votezy.entity.Candidate;
import com.Votezy.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidate")
@CrossOrigin
public class CandidateController {
    private CandidateService candidateService;

    @Autowired
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping("/add")
    public ResponseEntity<Candidate> addCandidate(@RequestBody @Valid Candidate candidate){
        Candidate savedCandidate=candidateService.addCandidate(candidate);
        return new ResponseEntity<Candidate>(savedCandidate, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Candidate>> getAllCandidates(){
        List<Candidate> candidateList=this.candidateService.getAllCandidates();
        return new ResponseEntity<List<Candidate>>(candidateList,HttpStatus.OK);
    }

    @GetMapping("{id}")
    public  ResponseEntity<Candidate> getCandidateById(@PathVariable Long id){
        Candidate candidate=this.candidateService.getCandidateById(id);
        return new ResponseEntity<Candidate>(candidate,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Candidate> updateCandidateById(@PathVariable Long id,@RequestBody Candidate candidate){
        Candidate updatedCandidate=this.candidateService.updateCandidate(id,candidate);
        return new ResponseEntity<Candidate>(candidate,HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCandidateById(@PathVariable Long id){
        this.candidateService.deleteCandidate(id);
        return new ResponseEntity<String>("Candidate with id : "+id+" is deleted",HttpStatus.OK);
    }
}
