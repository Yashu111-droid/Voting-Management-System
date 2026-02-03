package com.Votezy.repository;

import com.Votezy.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate,Long> {

    List<Candidate> findAllByOrderByVoteCountDesc();
}