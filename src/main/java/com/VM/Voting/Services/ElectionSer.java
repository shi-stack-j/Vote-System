package com.VM.Voting.Services;

import com.VM.Voting.DTOs.ElectionDto;
import com.VM.Voting.Entities.AdminEn;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.ElectionTimerEn;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Mappers.ElectionMap;
import com.VM.Voting.Mappers.UserMap;
import com.VM.Voting.Repositories.AdminRepo;
import com.VM.Voting.Repositories.ElectionRepo;
import com.VM.Voting.Services.UserDetail.StudentUserPrincipal;
import jakarta.transaction.Transactional;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ElectionSer {
    @Autowired
    private ElectionRepo electionRepo;
    @Autowired
    private AdminRepo adminRepo;
    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")
   public ResponseEntity<?>  CreateElection(ElectionTimerEn electionTimerEn, String adminName){
       try{
           AdminEn adminEn=adminRepo.findByAdminName(adminName);
           if(adminEn==null)return ResponseEntity.badRequest().body("Admin Not Found ");
           electionTimerEn.setCreatedBy(adminEn);
           electionRepo.save(electionTimerEn);
           return ResponseEntity.ok("Election Created for :- "+electionTimerEn.getSession()+" Course :- "+electionTimerEn.getCourse()+" Post :- "+electionTimerEn.getPost());
       }catch (Exception e){
           return ResponseEntity.internalServerError().body("Error while creating election");
       }
   }
   @Transactional
   @PreAuthorize("hasAuthority('ADMIN')")
   public ResponseEntity<?>  StartElection(String session, PostEnum post, CourseEnum course){
        try{
            ElectionTimerEn electionTimerEn=electionRepo.findBySessionAndPostAndCourse(session,post,course);
            if(electionTimerEn!=null){
                electionTimerEn.setStartTime(Timestamp.from(Instant.now()));
                electionTimerEn.setLive(true);
                return ResponseEntity.ok("Election is Live now for "+electionTimerEn.getSession()+" Course :- "+electionTimerEn.getCourse()+" Post :- "+electionTimerEn.getPost());
            }
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No Election Found Plz Create Election First");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while Starting the election");
        }
   }
   @Transactional
   @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> EndElection(String session,PostEnum post,CourseEnum course){
       try{
           ElectionTimerEn electionTimerEn=electionRepo.findBySessionAndPostAndCourse(session,post,course);
           if(electionTimerEn!=null){
               electionTimerEn.setLive(false);
               return ResponseEntity.ok("Election is Ended now for "+electionTimerEn.getSession()+" Course :- "+electionTimerEn.getCourse()+" Post :- "+electionTimerEn.getPost());
           }
           return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No Election Found Plz Create Election First");
       }catch (Exception e){
           return ResponseEntity.internalServerError().body("Error while Ending the election");
       }
   }
   @Transactional
   @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> DeleteElection(String session, PostEnum post, CourseEnum course){
       try{
           ElectionTimerEn electionTimerEn=electionRepo.findBySessionAndPostAndCourse(session,post,course);

           if(electionTimerEn!=null){
               electionRepo.delete(electionTimerEn);
               return ResponseEntity.ok("Election is Deleted for "+electionTimerEn.getSession()+" Course :- "+electionTimerEn.getCourse()+" Post :- "+electionTimerEn.getPost());
           }
           return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No Election Found Plz Create Election First");
       }catch (Exception e){
           return ResponseEntity.internalServerError().body("Error while Deleting the election");
       }
   }
   @Transactional
   @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetElectionStatus(String session,PostEnum post,CourseEnum course){
        try{
            ElectionTimerEn electionTimerEn=electionRepo.findBySessionAndPostAndCourse(session,post,course);
            if(electionTimerEn!=null)return ResponseEntity.ok("Status is :- "+electionTimerEn.isLive());
            return ResponseEntity.badRequest().body("No Election Found");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching status");
        }
   }
   @PreAuthorize("hasAuthority('STUDENT')")//Shak hai ispe test krna hai
   public ResponseEntity<?> GetMyClassElectionStatus(PostEnum post) {
       try {
           StudentUserPrincipal student = (StudentUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
           ElectionTimerEn electionTimerEn = electionRepo.findBySessionAndPostAndCourse(student.getSession(), post, CourseEnum.valueOf(student.getCourse()));
           if (electionTimerEn != null) return ResponseEntity.ok("Status is :- " + electionTimerEn.isLive());
           return ResponseEntity.badRequest().body("No Election Found");
       } catch (Exception e) {
           return ResponseEntity.internalServerError().body("Error while fetching status");
       }
   }
   @PreAuthorize("hasAuthority('ADMIN')")
   public ResponseEntity<?> GetAllElectionsForSession(String session){
        try{
            List<ElectionTimerEn> activeElections=electionRepo.findBySession(session);
            if(activeElections.isEmpty()){
                return ResponseEntity.noContent().build();
            }
            List<ElectionDto> electionDtos=activeElections.stream().map(ElectionMap::EntityToDto).collect(Collectors.toList());

            return ResponseEntity.ok(electionDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching election ");
        }
   }

}
