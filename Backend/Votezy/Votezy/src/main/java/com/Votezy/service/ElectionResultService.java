package com.Votezy.service;

import com.Votezy.entity.Candidate;
import com.Votezy.entity.ElectionResult;
import com.Votezy.exception.ResourceNotFoundException;
import com.Votezy.repository.CandidateRepository;
import com.Votezy.repository.ElectionResultRepository;
import com.Votezy.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ElectionResultService {

    private ElectionResultRepository electionResultRepository;
    private CandidateRepository candidateRepository;
    private VoteRepository voteRepository;

    @Autowired
    public ElectionResultService(ElectionResultRepository electionResultRepository, CandidateRepository candidateRepository, VoteRepository voteRepository) {
        this.electionResultRepository = electionResultRepository;
        this.candidateRepository = candidateRepository;
        this.voteRepository = voteRepository;
    }

    public ElectionResult declareElectionResult(String electionName){
        Optional<ElectionResult> existingResult=this.electionResultRepository.findByElectionName(electionName);
        if (existingResult.isPresent()){
            return existingResult.get();
        }
        if (voteRepository.count()==0){
            throw new IllegalStateException("Cannot declare the result as not votes casted");
        }
        java.util.List<Candidate> allCandidates =candidateRepository.findAllByOrderByVoteCountDesc();

        if (allCandidates.isEmpty()){
            throw new ResourceNotFoundException("No candidates available");
        }
        Candidate winner=allCandidates.get(0);
        int totalVotes=0;
        for (Candidate candidate:allCandidates){
            totalVotes+=candidate.getVoteCount();
        }
        ElectionResult result=new ElectionResult();
        result.setElectionName(electionName);
        result.setWinner(winner);
        result.setTotalVotes(totalVotes);

        return electionResultRepository.save(result);
    }

    public List<ElectionResult> getAllResult(){
        return electionResultRepository.findAll();
    }


}
