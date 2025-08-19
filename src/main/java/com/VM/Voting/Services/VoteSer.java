package com.VM.Voting.Services;

import com.VM.Voting.DTOs.VoteDto;
import com.VM.Voting.Entities.*;
import com.VM.Voting.Mappers.VoteMap;
import com.VM.Voting.Repositories.CandidateRepo;
import com.VM.Voting.Repositories.ElectionRepo;
import com.VM.Voting.Repositories.UserRepo;
import com.VM.Voting.Repositories.VoteRepo;
import com.VM.Voting.Services.UserDetail.StudentUserPrincipal;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class VoteSer {
    @Autowired
    private ElectionRepo electionRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private CandidateRepo candidateRepo;
    @Autowired
    private VoteRepo voteRepo;
    @Transactional
//    This method is used to vote to the candidate
    public ResponseEntity<?> VoteToCandidate(Long candidateID){
        try{
            StudentUserPrincipal student=(StudentUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            Optional<CandidateEn> candidateEn=candidateRepo.findById(candidateID);
            UserEn userEn=userRepo.findByStudentID(student.getUsername());
            if(candidateEn.isEmpty() || userEn==null){
                return ResponseEntity.badRequest().body("Enter Valid StudentID and CandidateId");
            }
            if(!(candidateEn.get().isApproved())){
                return ResponseEntity.badRequest().body("Cannot vote To unapproved Candidates");
            }
            if(!(userEn.getSection().equals(candidateEn.get().getStudentId().getSection())) || !(userEn.getSession().equals(candidateEn.get().getStudentId().getSession()))){
                return ResponseEntity.badRequest().body("You Cannot vote to this candidate!!");
            }
            ElectionTimerEn electionTimerEn=electionRepo.findBySessionAndPostAndCourse(userEn.getSession(),candidateEn.get().getPostEnum(),userEn.getCourse());
            if(electionTimerEn==null || !(electionTimerEn.isLive()))return ResponseEntity.badRequest().body("You Cannot Vote Currently Elections are not live" );
            VoteEn voteEn=new VoteEn();
            voteEn.setCandidateId(candidateEn.get());
            voteEn.setVotedForPost(candidateEn.get().getPostEnum());
            voteEn.setVoterId(userEn);
            voteRepo.save(voteEn);
            VoteDto voteDto= VoteMap.EntityToDto(voteEn);
            return ResponseEntity.ok(voteDto);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Voting");
        }
    }
//    This method used to find the vote of the particular student for the particular post
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetVotedToForParticularPost(String studentID, PostEnum post){
        try{
            VoteEn getVote=voteRepo.findByVoterId_StudentIDAndVotedForPost(studentID,post);
            if(getVote!=null){
                return ResponseEntity.ok(VoteMap.EntityToDto(getVote));
            }
            return ResponseEntity.ok("Not Voted Yet For This Post");
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//    This method used to find all the votes of the particular post
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllVotesForParticularPost(PostEnum post){
        try{
            Long voters=voteRepo.countByVotedForPost(post);
            return ResponseEntity.ok(voters);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//    This method is used to get The Detials of the Votes Done by particular Student
    @PreAuthorize("hasAuthority('ADMIN') or #studentID==authentication.principal.studentId")
    public ResponseEntity<?> GetVoteToForParticularUser(String studentID){
        try{
            UserEn userEn=userRepo.findByStudentID(studentID);
            if(userEn==null){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Not Found With the Given id :-"+studentID);
            }
            List<VoteEn> voteList=userEn.getVotedTo();
            if(voteList==null || voteList.isEmpty()){
                return ResponseEntity.ok("Not Voted Yed To Anyone");
            }
            List<VoteDto> voteDtoList=voteList.stream().map(VoteMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(voteDtoList);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error On Fetching Votes");
        }
    }
//    This method is used to find The All Votes of Particular Candidate
    @PreAuthorize("hasAuthority('ADMIN') or #candidateID==authentication.principal.candidateId")
    public ResponseEntity<?> GetAllVotesForParticularCandidate(Long candidateID){
        try{
            Optional<CandidateEn> votes=candidateRepo.findById(candidateID);
            if(votes.isEmpty()){
                return ResponseEntity.notFound().build();
            }
            if(!(votes.get().isApproved())){
                return ResponseEntity.badRequest().body("CaniDate Is not Approved Cannot get ita votes");
            }
            Set<VoteEn> votesList=votes.get().getVotesRecieved();
            if(votesList.isEmpty()){
                return ResponseEntity.ok("No Votes Found");
            }
            return ResponseEntity.ok(votesList.size());
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//    This method is used to find all the votes of particular session for particular course particular section particular post
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllVotesForParticularPostSessionSectionCourse(String session,String section,CourseEnum course,PostEnum post){
        try{
//            List<VoteEn> allvotes=voteRepo.getAllVotesForSessionPostSectionCourse(section,session,course.name(),post.name());
            List<VoteEn> allvotes=voteRepo.findByCandidateId_StudentId_sectionAndCandidateId_StudentId_sessionAndCandidateId_StudentId_courseAndVotedForPost(section,session,course,post);
//            List<VoteDto> all=allvotes.stream().map(VoteMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(allvotes.size());
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error on fetching votes");
        }
    }
}
