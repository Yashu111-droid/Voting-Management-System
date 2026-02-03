package com.Votezy.controller;

import com.Votezy.dto.VoteRequestDTO;
import com.Votezy.dto.VoteResponseDTO;
import com.Votezy.entity.Vote;
import com.Votezy.service.VotingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin
public class VotingController {

    private VotingService votingService;

    @Autowired
    public VotingController(VotingService votingService) {
        this.votingService = votingService;
    }

    @PostMapping("/cast")
    public ResponseEntity<VoteResponseDTO> castVote(@RequestBody @Valid VoteRequestDTO voteRequestDTO){
       Vote vote=votingService.castVote(voteRequestDTO.getVoterId(),voteRequestDTO.getCandidateId());
       VoteResponseDTO voteResponse=new VoteResponseDTO("Vote casted Successfully",true,vote.getVoterId(),vote.getCandidateId());
       return new ResponseEntity<VoteResponseDTO>(voteResponse, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Vote>> getAllVotes(){
        List<Vote> votes=votingService.getAllVotes();
        return new ResponseEntity<List<Vote>>(votes,HttpStatus.OK);
    }


}
