package com.VM.Voting.Controllers;

import com.VM.Voting.DTOs.ApplyForPostDto;
import com.VM.Voting.DTOs.ChangePasswordDTO;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Services.CloudinaryService;
import com.VM.Voting.Services.UserSer;
import com.VM.Voting.Services.WinnerServ;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/Student")
public class UserCon {
    @Autowired
    private WinnerServ winnerServ;
    @Autowired
    private CloudinaryService cloudinaryService;
    @Autowired
    private UserSer userSer;
    @GetMapping("/GetStudent")
    public ResponseEntity<?> GetStudent(@RequestParam("studentID")String studentID){
        return userSer.GetStudent(studentID);
    }
    @DeleteMapping("/DeleteStudent")
    public ResponseEntity<?> DeleteStudent(@RequestParam("studentId")String studentId){
        return userSer.DeleteStudent(studentId);
    }
    @PutMapping("/ChangePassword")
    public ResponseEntity<?> ChangePassword(@RequestParam("studentId")String studentId, @Valid  @RequestBody ChangePasswordDTO changePasswordDTO){
        return userSer.ChangePassword(studentId,changePasswordDTO.getNewPassword(), changePasswordDTO.getOldPassword());
    }
    @PostMapping("/ApplyForPost")
    public ResponseEntity<?> ApplyForPost(@Valid @RequestBody ApplyForPostDto applyForPostDto){
        return userSer.ApplyForCandidate(applyForPostDto.getPost(),applyForPostDto.getManifesto());
    }
    @PostMapping("/UploadProfilePicture")
    public ResponseEntity<?> UploadImage(@RequestParam("file")MultipartFile file,@RequestParam("studentID")String studentID){
        return cloudinaryService.uploadImage(file,studentID);
    }
    @GetMapping("/GetImage")
    public ResponseEntity<?> GetImage(@RequestParam("studentID")String studentID){
        return userSer.GetImageUrl(studentID);
    }
    @PutMapping("/UpdateImage")
    public ResponseEntity<?> UpdateImage(@RequestParam("file") MultipartFile file,@RequestParam("studentID")String studentID){
        return cloudinaryService.uploadImage(file,studentID);
    }
    @DeleteMapping("/DeleteStudentsOfCourseSection")//Pend
    public ResponseEntity<?> DeleteAllStudentsCourseSessionSection(@RequestParam("session") String session, @RequestParam("course") CourseEnum course,@RequestParam("section") String section){
        return userSer.DeleteAllStudentsCourseSessionSection(session,course,section);
    }
    @DeleteMapping("/DeleteStudentsOfCourse")//Pend
    public ResponseEntity<?> DeleteAllStudentsCourseSession(@RequestParam("session")String session,@RequestParam("course") CourseEnum courseEnum){
        return userSer.DeleteAllStudentsCourseSession(session,courseEnum);
    }
    @GetMapping("/GetAllStudentsOfSessionCourse")
    public ResponseEntity<?> GetAllStudentsOfSessionCourse(@RequestParam("session")String session,@RequestParam("course") CourseEnum course){
        return userSer.GetAllStudentsOfSessionCourse(session,course);
    }
    @GetMapping("/GetAllStudentsOfSessionSectionCourse")
    public ResponseEntity<?> GetAllStudentsOfSessionSectionCourse(@RequestParam("section") String section,@RequestParam("session") String session ,@RequestParam("course") CourseEnum courseEnum){
        return userSer.GetAllStudentsOfSessionSectionCourse(section,session,courseEnum);
    }
    @GetMapping("/GetStudentsOfMyClass")
    public ResponseEntity<?> GetStudentsOfMyClass(){
        return userSer.GetStudentsOfMyClass();
    }
    @GetMapping("/GetWinnersOfMyClass")
    public ResponseEntity<?> GetWinnersOfMyClass(){
        return winnerServ.GetWinnersOfMyClass();
    }
}
