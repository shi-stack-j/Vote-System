package com.VM.Voting.Controllers;

import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.ElectionTimerEn;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Services.ElectionSer;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Election")
public class ElectionCon {
    @Autowired
    private ElectionSer electionSer;
    @PostMapping("/CreateElection")
    public ResponseEntity<?> CreateElection(@Valid  @RequestBody ElectionTimerEn electionTimerEn,@RequestParam("adminName")String adminName){
        return electionSer.CreateElection(electionTimerEn,adminName);
    }
    @PutMapping("/StartElection")
    public ResponseEntity<?> StartElection(@RequestParam("session") String session,@RequestParam("course") CourseEnum course,@RequestParam("post") PostEnum post){
        return electionSer.StartElection(session,post,course);
    }
    @PutMapping("/EndElection")
    public ResponseEntity<?> EndElection  (@RequestParam("session") String session,@RequestParam("course") CourseEnum course,@RequestParam("post") PostEnum post){
        return electionSer.EndElection(session,post,course);
    }
    @DeleteMapping("/DeleteMapping")
    public ResponseEntity<?> DeleteElection(@RequestParam("session") String session,@RequestParam("course") CourseEnum course,@RequestParam("post") PostEnum post){
        return electionSer.DeleteElection(session,post,course);
    }
    @GetMapping("/GetElectionStatus")
    public ResponseEntity<?> GetElectionStatus(@RequestParam("session") String session,@RequestParam("course") CourseEnum course,@RequestParam("post") PostEnum post){
        return electionSer.GetElectionStatus(session,post,course);
    }
    @GetMapping("/GetMyClassElectionStatus")
    public ResponseEntity<?> GetMyClassElectionStatus(@RequestParam("post")PostEnum post){
        return electionSer.GetMyClassElectionStatus(post);
    }
    @GetMapping("/GetAllElectionForSession")
    public ResponseEntity<?> GetAllElectionsSession(@RequestParam("session")String session){
        return electionSer.GetAllElectionsForSession(session);
    }
}
