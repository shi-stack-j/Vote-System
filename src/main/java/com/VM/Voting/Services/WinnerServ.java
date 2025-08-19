package com.VM.Voting.Services;

import com.VM.Voting.DTOs.WinnerDto;
import com.VM.Voting.Entities.*;
import com.VM.Voting.Mappers.WinnerMap;
import com.VM.Voting.Repositories.CandidateRepo;
import com.VM.Voting.Repositories.VoteRepo;
import com.VM.Voting.Repositories.WinnerRep;
import com.VM.Voting.Services.UserDetail.StudentUserPrincipal;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sound.midi.SysexMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WinnerServ {
    @Autowired
    private CandidateRepo candidateRepo;
    @Autowired
    private WinnerRep winnerRepo;
    @Autowired
    private VoteRepo voteRepo;
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetWinnersSessionCourse(String session, CourseEnum course){
        try{
            List<Object[]> winners=voteRepo.GetResultForSessionCourse(session,course.name());
            if(winners.isEmpty())return ResponseEntity.ok("No Winners found");
            for(Object[] obj:winners){
                String name=(String)(obj[5]);
                Long cid=((Number) obj[4]).longValue();
                Character section=(Character) obj[0];
                System.out.println("CandidateID is :- "+cid+" Candidate Name is :- "+name+" Section is :- "+section+" Course:- "+course.name()+" Session is :- "+session);
            }
            return ResponseEntity.ok(winners);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching winners");
        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetWinnerSessionPost(String session, PostEnum post){
        try{
            List<Object[]> winners=voteRepo.GetResultSessionPost(session,post.name());
            if(winners.isEmpty())return ResponseEntity.ok("No Winners found");
            return ResponseEntity.ok(winners);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching winners");
        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetWinnerForSession(String session){
        try{
            List<Object[]> winners=voteRepo.GetResultForSession(session);
            if(winners.isEmpty())return ResponseEntity.ok("No Winners found");
            return ResponseEntity.ok(winners);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching winners");
        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetWinnerForSessionPostCourse(String session,PostEnum post,CourseEnum course){
        try{
            List<Object[]> winners=voteRepo.GetResultForSessionCoursePost(session,course.name(),post.name());
            if(winners.isEmpty())return ResponseEntity.ok("No Winners found");
            return ResponseEntity.ok(winners);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching winners");
        }
    }
    @PersistenceContext
    private EntityManager entityManager;
    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> saveWinners(String session, PostEnum post,CourseEnum course) {
        List<WinnerEn> winnerEn=winnerRepo.findByCourseAndSessionAndPost(course,session,post);
        if(!winnerEn.isEmpty())return ResponseEntity.badRequest().body("Data already exists");
        List<Object[]> results = voteRepo.GetResultForSessionCoursePost(session,course.name(),post.name());
        if(results.isEmpty())return ResponseEntity.badRequest().body("Result Not Found ");

        List<WinnerEn> winners = new ArrayList<>();
        for (Object[] row : results) {
            Character section = (Character) row[0];
            String sessionValue = (String) row[1];
            String courseValue = (String) row[2];
            String votedForPost = (String) row[3];
            Long candidateId = ((Number) row[4]).longValue();
            String candidateName = (String) row[5];
            // Fetch Candidate entity
            CandidateEn candidate = entityManager.find(CandidateEn.class, candidateId);
            if (candidate == null || candidate.getStudentId() == null) {
                throw new RuntimeException("Candidate or Student not found for candidateId: " + candidateId);
            }
            // Fetch Student details from Candidate
            UserEn student = candidate.getStudentId();
            WinnerEn winner = new WinnerEn();
            winner.setSection(section+"");
            winner.setSession(sessionValue);
            winner.setCourse(CourseEnum.valueOf(courseValue));
            winner.setPost(PostEnum.valueOf(votedForPost));
            winner.setCandidateEn(candidate);
            winner.setStudent_Name(student.getStudentName());
            winner.setStudent_ID(student.getStudentID());
            winners.add(winner);
            printWinner(winner);
            // Mark candidate as winner
            candidate.setWinner(true);
            candidateRepo.save(candidate);
            System.out.println("Post :- "+PostEnum.valueOf(votedForPost)+" Course :- "+CourseEnum.valueOf(courseValue));

        }

//         Save all winners
        winnerRepo.saveAll(winners);
        return ResponseEntity.ok("Winners data saved successfully for post :- "+post+" Session :- "+session+" Course :- "+course);
    }
    public ResponseEntity<?> GetWinnersOfMyClass(){
        try{
            StudentUserPrincipal student=(StudentUserPrincipal)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            List<WinnerEn> winners=winnerRepo.findByCourseAndSessionAndSection(CourseEnum.valueOf(student.getCourse()),student.getSession(),student.getSection());
            if(winners==null || winners.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            List<WinnerDto> winnerDtos=winners.stream().map(WinnerMap::EntityDto).collect(Collectors.toList());
            return ResponseEntity.ok(winnerDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching winners");
        }
    }
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> SaveWinnersForSectionSessionPostCourse(String session,CourseEnum course,PostEnum post,String section){
        List<WinnerEn> winnerEn=winnerRepo.findByCourseAndSessionAndSection(course,session,section);
        if(!winnerEn.isEmpty())return ResponseEntity.badRequest().body("Data already exists");
//        List<Object[]> results = voteRepo.GetResultForSessionCoursePost(session,course.name(),post.name());
        List<Object[]> results = voteRepo.GetResultForSessionCourseSection(session,course.name(),section);
        if(results.isEmpty())return ResponseEntity.badRequest().body("No Result for election found");
        List<WinnerEn> winners = new ArrayList<>();
        for (Object[] row : results) {
            Character sectionValue = (Character) row[0];
            String sessionValue = (String) row[1];
            String courseValue = (String) row[2];
            String votedForPost = (String) row[3];
            Long candidateId = ((Number) row[4]).longValue();
            String candidateName = (String) row[5];
            // Fetch Candidate entity
            CandidateEn candidate = entityManager.find(CandidateEn.class, candidateId);
            if (candidate == null || candidate.getStudentId() == null) {
                throw new RuntimeException("Candidate or Student not found for candidateId: " + candidateId);
            }
            // Fetch Student details from Candidate
            UserEn student = candidate.getStudentId();
            WinnerEn winner = new WinnerEn();
            winner.setSection(section+"");
            winner.setSession(sessionValue);
            winner.setCourse(CourseEnum.valueOf(courseValue));
            winner.setPost(PostEnum.valueOf(votedForPost));
            winner.setCandidateEn(candidate);
            winner.setStudent_Name(student.getStudentName());
            winner.setStudent_ID(student.getStudentID());
            winners.add(winner);
            // Mark candidate as winner
            candidate.setWinner(true);
            candidateRepo.save(candidate);

        }

        // Save all winners
        winnerRepo.saveAll(winners);
        return ResponseEntity.ok("Winners data saved successfully for post :- "+post+" Session :- "+session+" Course :- "+course);
    }
    public void printWinner(WinnerEn winnerEn){
        System.out.println("Name :- "+winnerEn.getStudent_Name()+" Post :- "+winnerEn.getPost()+" Course :- "+winnerEn.getCourse());



    }
}
