package com.VM.Voting.Controllers;

import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Services.WinnerServ;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/Winner")
public class WinnerCon {
    @Autowired
    private WinnerServ winnerServ;
    @GetMapping("/GetWinnerOfMyClass")
    public ResponseEntity<?> GetWinnerForMyClass(){
        return winnerServ.GetWinnersOfMyClass();
    }
    @GetMapping("/GetWinnersForCourseSession")//Working
    public ResponseEntity<?> GetWinnersForSessionCourse(@RequestParam("session")String session, @RequestParam("course") CourseEnum course){
        return winnerServ.GetWinnersSessionCourse(session,course);
    }
    @GetMapping("/GetWinnersForSessionPost")//Working
    public ResponseEntity<?> GetWinnersForSessionPost(@RequestParam("session")String session,@RequestParam("post") PostEnum post){
        return winnerServ.GetWinnerSessionPost(session,post);
    }
    @GetMapping("/GetWinnerForSession")//Working
    public ResponseEntity<?> GetWinnerForSession(@RequestParam("session")String session){
        return winnerServ.GetWinnerForSession(session);
    }
    @GetMapping("/GetWinnerForSessionPostCourse")//Working
    public ResponseEntity<?> GetWinnerForSessionPostCourse(@RequestParam("session")String session,@RequestParam("post")PostEnum post,@RequestParam("course")CourseEnum course){
        return winnerServ.GetWinnerForSessionPostCourse(session,post,course);
    }
    @PostMapping("/SaveWinnersForSessionCoursePost")
    public ResponseEntity<?> SaveWinnerForSessionCoursePost(@RequestParam("session")String session,@RequestParam("post")PostEnum post,@RequestParam("course")CourseEnum course){
        return winnerServ.saveWinners(session,post,course);
    }
    @PostMapping("/SaveWinnerForSessionCourseSectionPost")
    public ResponseEntity<?> SaveWinnerForSessionCourseSectionPost(@RequestParam("session")String session,@RequestParam("course")CourseEnum course,@RequestParam("section")String section,@RequestParam("post")PostEnum post){
        return winnerServ.SaveWinnersForSectionSessionPostCourse(session,course,post,section);
    }
}
