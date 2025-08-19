package com.VM.Voting.Services;

import java.util.List;
import com.VM.Voting.DTOs.StudentDto;
import com.VM.Voting.Entities.*;
import com.VM.Voting.Mappers.UserMap;
import com.VM.Voting.Repositories.AdminRepo;
import com.VM.Voting.Repositories.CandidateRepo;
import com.VM.Voting.Repositories.UserRepo;
import com.VM.Voting.Services.UserDetail.AdminUserPrincipal;
import com.VM.Voting.Services.UserDetail.StudentUserPrincipal;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class UserSer {
//    Create Voter/Student Profile
    @Autowired
    private CandidateRepo candidateRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private AdminRepo adminRepo;
    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(10);

    @Transactional
//    This method is used to Create The Student
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> CreateStudent(UserEn userEn){
        try{
            AdminUserPrincipal  Admin=(AdminUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

            AdminEn adminEn=adminRepo.findByAdminName(Admin.getUsername());
            if(adminEn==null){
                return ResponseEntity.badRequest().body("Admin is not Valid ");
            }
            userEn.setPassword(encoder.encode(userEn.getPassword()));
            userEn.setCreatedBy(adminEn);
            UserEn user=userRepo.save(userEn);
            return ResponseEntity.ok("User Created Successfully :- "+user.getStudentName());
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Creating user:- "+e.getMessage());
        }
    }
//    This method is used to Get The Details of the Student
    @PreAuthorize("hasAuthority('ADMIN') or #studentId==authentication.principal.studentId")
    public ResponseEntity<?> GetStudent(String studentId){
        try{
            if(studentId.isEmpty() || studentId==null){
                return ResponseEntity.badRequest().body("Enter Valid StudentId");
            }
            UserEn userEn=userRepo.findByStudentID(studentId);
            if(userEn!=null){
                StudentDto studentDto= UserMap.EntityToDto(userEn);
                return ResponseEntity.ok(studentDto);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Not Found With the Given Id :- "+studentId);
        }catch(Exception e){
            return ResponseEntity.internalServerError().body("Error While Fetching Student:- "+e.getMessage());
        }
    }
//    This method is used to Delete The Student
    @Transactional
    @PreAuthorize("hasAuthority('ADMIN') or #studentId==authentication.principal.studentId")
    public ResponseEntity<?> DeleteStudent(String studentId){
        try{
            UserEn userEn=userRepo.findByStudentID(studentId);
            if(userEn==null){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Not Found With the Given Id :- "+studentId);
            }
            userRepo.delete(userEn);
            return ResponseEntity.ok("Student with the id :- "+studentId+" Deleted Successfully !!");
        }catch(Exception e){
            return ResponseEntity.internalServerError().body("Internal Error :- ");
        }
    }
//    This method is used to Update The Password of the Student
    @Transactional
    @PreAuthorize("#studentId==authentication.principal.studentId")
    public ResponseEntity<?> ChangePassword(String studentId,String newPassword, String oldPassword){
        try{
            UserEn userEn=userRepo.findByStudentID(studentId);
            if(userEn==null)return ResponseEntity.badRequest().body("Enter Valid Student ID");
            if(encoder.matches(oldPassword,userEn.getPassword())){

                userEn.setPassword(encoder.encode(newPassword));
                return ResponseEntity.ok("Password Changes Successfully :- ");
            }else{
                return ResponseEntity.badRequest().body("Old Password is Incorrect ");
            }
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Changing Password");
        }

    }
//    This method is used to apply for the Candidate
    @Transactional
    //Done
    @PreAuthorize("hasAuthority('STUDENT')")
    public ResponseEntity<?> ApplyForCandidate(PostEnum post,String manifesto){
        try{
            StudentUserPrincipal student=(StudentUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            UserEn userEn=userRepo.findByStudentID(student.getUsername());
            if(userEn==null){
                return ResponseEntity.notFound().build();
            }
            try{
                CandidateEn candidateEn=new CandidateEn();
                candidateEn.setCandidateName(userEn.getStudentName());
                candidateEn.setApproved(false);
                candidateEn.setStudentId(userEn);
                candidateEn.setPostEnum(post);
                candidateEn.setManifesto(manifesto);
                candidateRepo.save(candidateEn);
                userEn.setAppliedForCandidate(true);
                return ResponseEntity.ok("Applied For the Post Successfully :- "+post);
            }catch (Exception e){
                return ResponseEntity.badRequest().body("Error While Creating Candidate:- "+e.getMessage());
            }
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Exception Occur :- "+e.getMessage());
        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllStudents(){
        try{
            List<UserEn> students=userRepo.findAll();
            if(students.isEmpty()){
                return ResponseEntity.ok("No Student exists");
            }
            List<StudentDto> studentDtos=students.stream().map(UserMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(studentDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Internal Server Error");
        }
    }

    public ResponseEntity<?> GetImageUrl(String studentID){
        try{
            if(studentID.isEmpty() || studentID==null){
                return ResponseEntity.badRequest().body("Enter Valid Student ID");
            }
            UserEn userEn=userRepo.findByStudentID(studentID);
            if(userEn!=null){
                return ResponseEntity.ok(userEn.getImageUrl());
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Image or Student Not Found");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Fetching Image");
        }
    }
    @PreAuthorize("hasAuthority('ADMIN') or (#section==authentication.principal.section and #session==authentication.principal.session and #courseEnum==authentication.principal.course)")
    public ResponseEntity<?> GetAllStudentsOfSessionSectionCourse(String section, String session , CourseEnum courseEnum){
        try{
            List<UserEn> userEns=userRepo.getAllStudentsSessionSectionCourse(courseEnum.name(),session,section);
            if(userEns.isEmpty()){
                return ResponseEntity.ok().body("No Student found");
            }
            List<StudentDto> students=userEns.stream().map(UserMap::EntityToDto).collect(Collectors.toList());;
            return ResponseEntity.ok(students);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching students");
        }

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllStudentsOfSessionCourse(String session,CourseEnum course){
        try{
            List<UserEn> userEns=userRepo.getAllStudentsSessionCourse(course.name(),session);
            if(userEns.isEmpty())return ResponseEntity.ok("No Student Found ");
            List<StudentDto> studentDtos=userEns.stream().map(UserMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(studentDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching students");
        }
    }
    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> DeleteAllStudentsCourseSessionSection(String session,CourseEnum course,String section){
        try{
            userRepo.DeleteAllStudentsSessionSectionCourse(course.name(),session,section);
            return ResponseEntity.ok("Students Deleted Successfully");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while deleting students");
        }

    }
    @Transactional
    @PreAuthorize("denyAll()")
    public ResponseEntity<?> DeleteAllStudentsCourseSession(String session,CourseEnum courseEnum){
        try{
            userRepo.DeleteAllStudentsSessionCourse(courseEnum.name(),session);
            return  ResponseEntity.ok("Student sDeleted Successfully");
        }catch(Exception e){
            return ResponseEntity.internalServerError().body("Error while deleting Students");
        }
    }

    public ResponseEntity<?> GetStudentsOfMyClass(){
        try{
            StudentUserPrincipal student=(StudentUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            List<UserEn> userEns=userRepo.getAllStudentsSessionSectionCourse(student.getCourse(), student.getSession(),student.getSection());
            if(userEns.isEmpty()){
                return ResponseEntity.ok().body("No Student found");
            }
            List<StudentDto> students=userEns.stream().map(UserMap::EntityToDto).collect(Collectors.toList());;
            return ResponseEntity.ok(students);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching students ");
        }
    }
}
