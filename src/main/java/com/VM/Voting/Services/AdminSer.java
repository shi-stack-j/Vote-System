package com.VM.Voting.Services;

import com.VM.Voting.DTOs.StudentDto;
import com.VM.Voting.Entities.AdminEn;
import com.VM.Voting.Entities.CandidateEn;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Mappers.UserMap;
import com.VM.Voting.Repositories.AdminRepo;
import com.VM.Voting.Repositories.CandidateRepo;
import com.VM.Voting.Repositories.VoteRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminSer {

    @Autowired
    private VoteRepo voteRepo;
    @Autowired
    private CandidateRepo candidateRepo;
    @Autowired
    private AdminRepo adminRepo;
    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(10);
    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")//hasAuthority("ADMIN")
    public ResponseEntity<?> CreateAdmin(AdminEn adminEn){
//        try{
            System.out.println("Admin :- "+adminEn.getAdminEmail());
            adminEn.setPassword(encoder.encode(adminEn.getPassword()));
            AdminEn ad=adminRepo.save(adminEn);
            return ResponseEntity.ok("Admin Created Successfully :- "+ad.getAdminName());
//        }catch(Exception e){
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error In Registering Admin");
//        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAdminByUserName(String usernmae){
        try{
            AdminEn adminEn=adminRepo.findByAdminName(usernmae);
            if(adminEn==null)return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin Not Found ");
            return ResponseEntity.ok("Admind Found :- "+adminEn.getAdminName()+" Register On :- "+adminEn.getCreatedAt());
        }catch(Exception e){
            return ResponseEntity.internalServerError().body("Internal Server Error :- ");
        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetStudentsCreatedByAdmin(String adminName){
        if(adminName.isEmpty()||adminName==null){
            return ResponseEntity.badRequest().body("Enter Valid AdminDetails");
        }
        try{
            AdminEn adminEn=adminRepo.findByAdminName(adminName);
            if(adminEn==null){
                return ResponseEntity.notFound().build();
            }
            List<StudentDto> studentDtos=adminEn.getStudentsCreated().stream().map(UserMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(studentDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Internal Error While Fetchig Student");
        }

    }
    @Transactional
//    This method is used to reset the election of the particular session
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ResetElectionForSession(String session){
        try{
            List<CandidateEn> candidateEns=candidateRepo.getAllCandidatesOfSession(session);
            for(var can:candidateEns){
                can.getVotesRecieved().clear();
                can.setTotalVote(0);
                can.setWinner(false);
                can.setWinnerEn(null);
            }
            return  ResponseEntity.ok("Election for Each post Reseted Successfully ");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while Reseting election");
        }
    }
    @Transactional
//    This will not be allowed to anyone
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ResetElectionForPost(PostEnum post){
        try{
            if(post==null){
                return ResponseEntity.badRequest().body("Enter Valid Post");
            }
            voteRepo.deleteVotesForPost(post.name());
            return ResponseEntity.ok("Votes Reseted For Post :- "+post);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Deleting Votes");
        }
    }
    @Transactional
//    This method is used to reset the elections for particular session section course
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ResetElectionForSessionCourseSection(String session, String section, CourseEnum course){
        try{
            List<CandidateEn> candidateEns=candidateRepo.getAllCandidatesOfSessionSectionCourse(session,section,course.name());
            for(var can:candidateEns){
                can.getVotesRecieved().clear();
                can.setTotalVote(0);
                can.setWinner(false);
                can.setWinnerEn(null);
            }
            return  ResponseEntity.ok("Election for Each post Reseted Successfully ");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while Reseting election");
        }
    }
    @Transactional
//    This method is used to reset the election for particular session post section course
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ResetElectionForSessionCourseSectionPost(String session,String section,CourseEnum course,PostEnum post){
        try{
            List<CandidateEn> candidateEns=candidateRepo.getAllCandidatesOfSessionSectionCoursePost(session,section,course.name(),post.name());
            for(var can:candidateEns){
                can.getVotesRecieved().clear();
                can.setTotalVote(0);
                can.setWinner(false);
                can.setWinnerEn(null);
            }
            return  ResponseEntity.ok("Election for Each post Reseted Successfully ");
        }catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error while Reseting election");
        }
    }
    @Transactional
//    This method is used to reset the election for particular session course
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ResetElectionForSessionCourse(String session,CourseEnum course){
        try{
            List<CandidateEn> candidateEns=candidateRepo.getAllCandidatesOfSessionCourse(session,course.name());
            for(var can:candidateEns){
                can.getVotesRecieved().clear();
                can.setTotalVote(0);
                can.setWinner(false);
                can.setWinnerEn(null);
            }
            return  ResponseEntity.ok("Election for Each post Reseted Successfully ");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while Reseting election");
        }
    }
    @Transactional
//    This method is used to reset the election for particular session post
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ResetElectionForSessionPost(String session,PostEnum post){
        try{
            List<CandidateEn> candidateEns=candidateRepo.getAllCandidatesOfSessionPost(session,post.name());
            for(var can:candidateEns){
                can.getVotesRecieved().clear();
                can.setTotalVote(0);
                can.setWinner(false);
                can.setWinnerEn(null);
            }
            return  ResponseEntity.ok("Election for Each post Reseted Successfully ");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while Reseting election");
        }
    }

}
