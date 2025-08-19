package com.VM.Voting.Controllers;

import com.VM.Voting.DTOs.ChangeStatusDto;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Services.CandidateSer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Candidate")
public class CandidateCon {
    @Autowired
    private CandidateSer candidateSer;
    @GetMapping("/GetProfile")
    public ResponseEntity<?> GetCandidateProfile(@RequestParam("candidateId") Long candidateId){
        return candidateSer.GetCandidateProfile(candidateId);
    }
    @GetMapping("/GetApprovedStatus")
    public ResponseEntity<?> GetCandidateApprovedStudent(@RequestParam("candidateId") Long candidateId){
        return candidateSer.GetCandidateApprovedStatus(candidateId);
    }
    @GetMapping("/GetUnApprovedCandidates")
    public ResponseEntity<?> GetUnApprovedCandidates(){
        return candidateSer.GetUnApprovedCandidates();
    }
    @GetMapping("/GetApprovedCandidates")
    public ResponseEntity<?> GetApprovedCandidates(){
        return candidateSer.GetApprovedCandidates();
    }
    @PostMapping("/ChangeApprovedStatus")
    public ResponseEntity<?> ToggleUpdateStatus(@RequestBody ChangeStatusDto changeStatusDto){
        return  candidateSer.ToggleUpdateStatus(changeStatusDto);
    }
    @GetMapping("/GetApprovedCandidatesForPostForSession")//Working
    public ResponseEntity<?> GetApprovedCandidatesForPostSession(@RequestParam("post") String post,@RequestParam("Session")String Session){
        return candidateSer.GetApprovedCandidatesForPost(post,Session);
    }
    @GetMapping("/GetUnApprovedCandidatesForPost")//Done
    public ResponseEntity<?> GetUnApprovedCandidatesForPost(@RequestParam("post")String post){
        return candidateSer.GetUnApprovedCandidatesForPost(post);
    }
    @GetMapping("/GetAllCandidatesForParticularPostSessionCourse")//Done
    public ResponseEntity<?> GetAllCandidatesForParticularPostForSessionForCourse(@RequestParam("post")PostEnum post, @RequestParam("course")CourseEnum courseEnum,@RequestParam("session")String session){
        return candidateSer.GetAllCandidatesForParticularPostForSessionForCourse(post,session,courseEnum);
    }
    @GetMapping("/GetAllApprovedCandidatesForParticularPostSessionCourseSection")//Working
    public ResponseEntity<?> GetAllApprovedCandidatesForParticularPostSessionCourseSection(@RequestParam("post")PostEnum post, @RequestParam("course")CourseEnum courseEnum,@RequestParam("session")String session,@RequestParam("section")String section){
        return candidateSer.GetAllApprovedCandidatesForParticularPostSessionCourseSection(post,session,courseEnum,section);
    }
    @GetMapping("/GetAllUnApprovedCandidatesForParticularPostSessionCourseSection")//Working
    public ResponseEntity<?> GetAllUnApprovedCandidatesForParticularPostSessionCourseSection(@RequestParam("post")PostEnum post, @RequestParam("course")CourseEnum courseEnum,@RequestParam("session")String session,@RequestParam("section")String section){
        return candidateSer.GetAllUnApprovedCandidatesForParticularPostSessionCourseSection(post,session,courseEnum,section);
    }
    @GetMapping("/GetAllApprovedCandidatesForSessionPost")//Working
    public ResponseEntity<?> GetAllApprovedCandidatesForSessionPost(@RequestParam("post")PostEnum post,@RequestParam("session")String session){
        return candidateSer.GetAllApprovedCandidatesForSessionPost(post,session);
    }
    @GetMapping("/GetAllUnApprovedCandidatesForSessionPost")//Working
    public ResponseEntity<?> GetAllUnApprovedCandidatesForSessionPost(@RequestParam("post")PostEnum post,@RequestParam("session")String session){
        return candidateSer.GetAllUnApprovedCandidatesForSessionPost(post,session);
    }
    @GetMapping("/GetAllCandidatesForPostSession")//Working
    public ResponseEntity<?> GetAllCandidatesForPostSession(@RequestParam("post")PostEnum post,@RequestParam("session")String session){
        return candidateSer.GetAllCandidatesForPostSession(post,session);
    }
    @GetMapping("/GetAllCandidatesForMyClassPost")
    public ResponseEntity<?> GetAllCandidatesForMyClassPost(@RequestParam("post")PostEnum post){
        return candidateSer.GetAllApprovedCandidatesForMyClassPost(post);
    }

}
