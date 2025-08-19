package com.VM.Voting.Controllers;

import com.VM.Voting.Entities.AdminEn;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Entities.UserEn;
import com.VM.Voting.Services.AdminSer;
import com.VM.Voting.Services.UserSer;
import com.VM.Voting.Services.WinnerServ;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Admin")
public class AdminCon {
    @Autowired
    private WinnerServ winnerServ;
    @Autowired
    private UserSer userSer;
    @Autowired
    private AdminSer adminSer;
//    @PostMapping("/CreateAdmin")
//    public ResponseEntity<?> createAdmin(@Valid @RequestBody AdminEn adminEn){
//        return adminSer.CreateAdmin(adminEn);
//    }
    @GetMapping("/GetAdmin")
    public ResponseEntity<?> GetAdmin(@RequestParam("adminName") String adminName){
        return adminSer.GetAdminByUserName(adminName);
    }
//    Can Create Student
    @PostMapping("/CreateStudent")
    public ResponseEntity<?> CreateStudent(@Valid @RequestBody UserEn userEn){
        return userSer.CreateStudent(userEn);
    }
    @PostMapping("/CreateAdmin")
    public ResponseEntity<?> CreateAdmin(@Valid @RequestBody AdminEn adminEn){
        return adminSer.CreateAdmin(adminEn);
    }
    @GetMapping("/GetAllStudents")
    public ResponseEntity<?> GetAllStudents(){
        return userSer.GetAllStudents();
    }
    @GetMapping("/GetStudentsCreated")
    public ResponseEntity<?> GetStudentsCreatedByAdmin(@RequestParam("adminName")String adminName){
        return adminSer.GetStudentsCreatedByAdmin(adminName);
    }
    @DeleteMapping("/ResetElectionForSession")
    public ResponseEntity<?> ResetElection(@RequestParam("session") String session){
        return adminSer.ResetElectionForSession(session);
    }
    @DeleteMapping("/ResetElectionForParticularPost")
    public ResponseEntity<?> ResetElectionForParticularPost(@RequestParam("Post")PostEnum Post){
        return adminSer.ResetElectionForPost(Post);
    }
    @DeleteMapping("/ResetElectionForSessionPost")
    //    This method is used to reset the election for particular session post
    public ResponseEntity<?> ResetElectionForSessionPost(@RequestParam("session") String session,@RequestParam("post") PostEnum post){
        return adminSer.ResetElectionForSessionPost(session,post);
    }
    @DeleteMapping("/ResetElectionForSessionCourse")
    //    This method is used to reset the election for particular session course
    public ResponseEntity<?> ResetElectionForSessionCourse(@RequestParam("session") String session, @RequestParam("course") CourseEnum course){
        return adminSer.ResetElectionForSessionCourse(session,course);
    }
    @DeleteMapping("/ResetElectionForSessionCourseSectionPost")
    //    This method is used to reset the election for particular session post section course
    public ResponseEntity<?> ResetElectionForSessionCourseSectionPost(@RequestParam("session") String session,@RequestParam("section") String section,@RequestParam("course") CourseEnum course,@RequestParam("post") PostEnum post){
        return adminSer.ResetElectionForSessionCourseSectionPost(session,section,course,post);
    }
    @DeleteMapping("/ResetElectionForSessionCourseSection")
    //    This method is used to reset the elections for particular session section course
    public ResponseEntity<?> ResetElectionForSessionCourseSection(@RequestParam("session") String session,@RequestParam("section") String section,@RequestParam("course") CourseEnum course){
        return adminSer.ResetElectionForSessionCourseSection(session,section,course);
    }
//  This method is used to find the winners for particular session for particular course

}
