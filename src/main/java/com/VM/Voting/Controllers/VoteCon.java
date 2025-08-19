package com.VM.Voting.Controllers;

import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Services.VoteSer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/Vote")
public class VoteCon {
    @Autowired
    private VoteSer voteSer;
    @PostMapping("/VoteToCandidate")
//    Their i have to apply check that only approved candidates can we voted
    public ResponseEntity<?> VoteToCandidate(@RequestParam("candidateID")Long candidateID){
        return voteSer.VoteToCandidate(candidateID);
    }
    @GetMapping("/GetStudentVotesForParticularPost")//Working
    public ResponseEntity<?> GetVotedToForParticularPost(@RequestParam("studentID") String studentID,@RequestParam("post") PostEnum post){
        return voteSer.GetVotedToForParticularPost(studentID,post);
    }
    @GetMapping("/GetAllVotesForParticularPost")//Working
    public ResponseEntity<?>  GetAllVotesForParticularPost(@RequestParam("post") PostEnum post){
        return voteSer.GetAllVotesForParticularPost(post);
    }
    @GetMapping("/GetVoteToForParticularUser")//Working
    public ResponseEntity<?> GetVoteToForParticularUser(@RequestParam("studentID") String studentID){
        return voteSer.GetVoteToForParticularUser(studentID);
    }
    @GetMapping("/GetVotesOfParticularCandidate")//Working
    public ResponseEntity<?> GetAllVotesForParticularCandidate(@RequestParam("candidateID") Long candidateID){
        return voteSer.GetAllVotesForParticularCandidate(candidateID);
    }
    @GetMapping("/GetAllVotesForParticularPostSessionSectionCourse")//Working
    public ResponseEntity<?> GetAllVotesForParticularPostSessionSectionCourse(@RequestParam("session") String session,@RequestParam("section") String section,@RequestParam("course") CourseEnum course,@RequestParam("post") PostEnum post){
        return voteSer.GetAllVotesForParticularPostSessionSectionCourse(session,section,course,post);
    }
}
