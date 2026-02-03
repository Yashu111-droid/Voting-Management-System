package com.Votezy.service;

import com.Votezy.entity.Candidate;
import com.Votezy.entity.Vote;
import com.Votezy.entity.Voter;
import com.Votezy.exception.ResourceNotFoundException;
import com.Votezy.exception.VoteNotAllowedException;
import com.Votezy.repository.CandidateRepository;
import com.Votezy.repository.VoteRepository;
import com.Votezy.repository.VoterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VotingService {

    private VoteRepository voteRepository;
    private CandidateRepository candidateRepository;
    private VoterRepository voterRepository;

    @Autowired
    public VotingService(VoteRepository voteRepository, CandidateRepository candidateRepository, VoterRepository voterRepository) {
        this.voteRepository = voteRepository;
        this.candidateRepository = candidateRepository;
        this.voterRepository = voterRepository;
    }

    @Transactional
    public Vote castVote(Long voterId,Long candidateId){
        if (!voterRepository.existsById(voterId)){
            throw new ResourceNotFoundException("Voter not found with id : "+voterId+" voterId");
        }

        if (!candidateRepository.existsById(candidateId)){
            throw new ResourceNotFoundException("Candidate not found with id : "+candidateId+" candidateId");
        }

        Voter voter=voterRepository.findById(voterId).get();
        if (voter.isHasVoted()){
            throw new VoteNotAllowedException("Voter ID : "+voterId+" has already casted vote");
        }
        Candidate candidate=candidateRepository.findById(candidateId).get();
        Vote vote=new Vote();
        vote.setVoter(voter);
        vote.setCandidate(candidate);
        voter.setVote(vote);
        //voteRepository.save(vote);

        candidate.setVoteCount(candidate.getVoteCount()+1);
        candidateRepository.save(candidate);

        voter.setHasVoted(true);
        voterRepository.save(voter);
        return vote;
    }

    public List<Vote> getAllVotes(){
        return voteRepository.findAll();
    }
}
