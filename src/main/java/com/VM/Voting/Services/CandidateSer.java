package com.VM.Voting.Services;
import com.VM.Voting.DTOs.CandidateDto;
import com.VM.Voting.DTOs.ChangeStatusDto;
import com.VM.Voting.Entities.CandidateEn;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Mappers.CandidateMap;
import com.VM.Voting.Repositories.CandidateRepo;
import com.VM.Voting.Services.UserDetail.StudentUserPrincipal;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class CandidateSer {
    @Autowired
    private CandidateRepo candidateRepo;
//    This method is used to Get The Profile of the Candidate

    public ResponseEntity<?> GetCandidateProfile(Long candidateId){
        try{
            Optional<CandidateEn> candidateEn=candidateRepo.findById(candidateId);
            if(candidateEn.isEmpty()){
                return ResponseEntity.badRequest().body("Candidate Not Found With given id ");
            }
            CandidateDto candidateDto= CandidateMap.EntityToDto(candidateEn.get());
            return ResponseEntity.ok(candidateDto);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }

    }
//    This method is used to get the Detail of the Approved Status of the Current Candidate
    public ResponseEntity<?> GetCandidateApprovedStatus(Long candidateId){
        try{
            if(candidateId==null){
                return ResponseEntity.badRequest().build();
            }
            Optional<CandidateEn> candidateEn=candidateRepo.findById(candidateId);
            if(candidateEn.isPresent()){
                return ResponseEntity.ok(candidateEn.get().isApproved()?"Status :- Approved By Admin":"Status :- Not Approved By Admin");
            }
            return ResponseEntity.badRequest().build();
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//    This method is used to Get The Data of the Un Approved Candidates
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetUnApprovedCandidates(){
        List<CandidateEn> unapprovedCandidates=candidateRepo.findAllByIsApprovedFalse();
        if(unapprovedCandidates.isEmpty()){
            return ResponseEntity.ok("No Candidate Found :- ");
        }
        List<CandidateDto> unapproved=unapprovedCandidates.stream().map(candidate->CandidateMap.EntityToDto(candidate)).collect(Collectors.toList());
        return ResponseEntity.ok(unapproved);
    }
//    This method is used to Get The Data of the Approved Candidates
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetApprovedCandidates(){
        List<CandidateEn> approvedCan=candidateRepo.findAllByIsApprovedTrue();
        if(approvedCan.isEmpty()){
            return ResponseEntity.ok("No Approved Candidate Found :- ");
        }
        List<CandidateDto> approved=approvedCan.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
        return ResponseEntity.ok(approved);
    }
//    This method is used to Change the status of the Candidates
//    If NewStatus will the new Status for the Candidates
//    Ids :- IT is the list of the Ids whos status  are being changed
    @Transactional
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> ToggleUpdateStatus(ChangeStatusDto changeStatusDto){
        try{
            if(changeStatusDto.getCandidateIds().isEmpty()){
                return ResponseEntity.badRequest().body("No Ids Found to update");
            }
            int updated=candidateRepo.UpdateCandidatesStatus(changeStatusDto.isNewStatus(),changeStatusDto.getCandidateIds());
            return ResponseEntity.ok("The Status of [ "+updated+" ] Candidates updated");
        }catch(Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//    This method is used to Get The Approved Candidates for Particular post for particular session
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetApprovedCandidatesForPost(String post,String session){
        try{
            boolean status=true;
            List<CandidateEn> approvedCandidates=candidateRepo.GetAllCandidatesFor(post,status);
            if(approvedCandidates.isEmpty()){
                return ResponseEntity.ok("No Candidate Found ");
            }
            List<CandidateDto> candidateDtos=approvedCandidates.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//This method is used to get all the unapproved candidates for class for particular post
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetUnApprovedCandidatesForPost(String post){
        try{
            boolean status=false;
            List<CandidateEn> approvedCandidates=candidateRepo.GetAllCandidatesFor(post,status);
            if(approvedCandidates.isEmpty()){
                return ResponseEntity.ok("No Candidate Found ");
            }
            List<CandidateDto> candidateDtos=approvedCandidates.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().build();
        }
    }
//    This method is used to get all Candidates for particular Post particular session and particular course
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllCandidatesForParticularPostForSessionForCourse(PostEnum post, String session, CourseEnum courseEnum){
        try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSessionForPostForCourse(session,post.name(),courseEnum.name());
            List<CandidateEn> candidateEns=candidateRepo.findByStudentId_sessionAndStudentId_courseAndPostEnum(session,courseEnum,post);
            if(candidateEns.isEmpty()){
                return ResponseEntity.ok("Not Candidate Found");
            }
            List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching");
        }

    }
//    This method is used to get all approved candidates for particular post session and course and section
    @PreAuthorize("hasAuthority('ADMIN') or (#section==authentication.principal.section and #session==authentication.principal.session and #courseEnum==authentication.principal.course")
    public ResponseEntity<?> GetAllApprovedCandidatesForParticularPostSessionCourseSection(PostEnum post,String session,CourseEnum courseEnum,String section){
        try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSessionSectionCoursePost(post.name(),true,session,section,courseEnum.name());
            List<CandidateEn> candidateEns=candidateRepo.findByPostEnumAndIsApprovedAndStudentId_sessionAndStudentId_sectionAndStudentId_course(post,true,session,section,courseEnum);
            if(candidateEns.isEmpty()){
                return ResponseEntity.ok("No Candidate Found");
            }
            List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching candidates");
        }
    }
//    This method is used to get all unapproved candidates for particular post session and course and section
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllUnApprovedCandidatesForParticularPostSessionCourseSection(PostEnum post,String session,CourseEnum courseEnum,String section){
        try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSessionSectionCoursePost(post.name(),false,session,section,courseEnum.name());
            List<CandidateEn> candidateEns=candidateRepo.findByPostEnumAndIsApprovedAndStudentId_sessionAndStudentId_sectionAndStudentId_course(post,false,session,section,courseEnum);
            if(candidateEns.isEmpty()){
                return ResponseEntity.ok("No Candidate Found");
            }
            List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error while fetching candidates");
        }
    }
//    This method is used to get all approved candidates for particular session for particular post
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllApprovedCandidatesForSessionPost(PostEnum post,String session){
        try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSession(post.name(),true,session);
            List<CandidateEn> candidateEns=candidateRepo.findByIsApprovedAndPostEnumAndStudentId_session(true,post,session);
            if(candidateEns.isEmpty())return ResponseEntity.ok("No Candidate Found");
            List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Fetching candidates");
        }
    }
//    This method is used to get all unapproved candidates for particular post and session
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllUnApprovedCandidatesForSessionPost(PostEnum post,String session){
        try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSession(post.name(),false,session);
            List<CandidateEn> candidateEns=candidateRepo.findByIsApprovedAndPostEnumAndStudentId_session(false,post,session);
            if(candidateEns.isEmpty())return ResponseEntity.ok("No Candidate Found");
            List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Fetching candidates");
        }
    }
//    This method is used to get all candidates for particular post and session
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<?> GetAllCandidatesForPostSession(PostEnum post,String session){
        try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSessionForPost(session,post.name());
            List<CandidateEn> candidateEns=candidateRepo.findByPostEnumAndStudentId_session(post,session);
            if(candidateEns.isEmpty()){
                return ResponseEntity.ok("No Candidate Found");
            }
            List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
            return ResponseEntity.ok(candidateDtos);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While fetching student");
        }
    }

    public ResponseEntity<?> GetAllApprovedCandidatesForMyClassPost(PostEnum post){

            StudentUserPrincipal student=(StudentUserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            try{
//            List<CandidateEn> candidateEns=candidateRepo.GetAllCandidatesForSessionSectionCoursePost(post.name(),true,session,section,courseEnum.name());
                List<CandidateEn> candidateEns=candidateRepo.findByPostEnumAndIsApprovedAndStudentId_sessionAndStudentId_sectionAndStudentId_course(post,true,student.getSession(),student.getSection(),CourseEnum.valueOf(student.getCourse()));
                if(candidateEns.isEmpty()){
                    return ResponseEntity.ok("No Candidate Found");
                }
                List<CandidateDto> candidateDtos=candidateEns.stream().map(CandidateMap::EntityToDto).collect(Collectors.toList());
                return ResponseEntity.ok(candidateDtos);
            }catch (Exception e){
                return ResponseEntity.internalServerError().body("Error while fetching candidates");
            }
    }
}
