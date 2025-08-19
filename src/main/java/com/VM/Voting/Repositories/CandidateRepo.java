package com.VM.Voting.Repositories;

import com.VM.Voting.DTOs.CandidateDto;
import com.VM.Voting.Entities.CandidateEn;
import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CandidateRepo extends JpaRepository<CandidateEn,Long> {
    List<CandidateEn>  findAllByIsApprovedFalse();
    List<CandidateEn> findAllByIsApprovedTrue();
    @Modifying
    @Query(
            value = "UPDATE candidate_en SET is_approved = :status WHERE id IN (:ids) ",
            nativeQuery = true
    )
    int UpdateCandidatesStatus(@Param("status") boolean status,List<Long> ids);

    @Query(
            value="SELECT * FROM candidate_en WHERE post_enum= :post and is_approved= :status",
            nativeQuery = true
    )
    List<CandidateEn> GetAllCandidatesFor(@Param("post")String post,@Param("status")boolean status);

//    @Query(
//            value = "SELECT * FROM candidate_en WHERE post_enum= :post and is_approved= :status and session= :session",
//            nativeQuery = true
//    )
//    List<CandidateEn> GetAllCandidatesForSession(@Param("post")String post,@Param("status")boolean status,@Param("session")String session);

    List<CandidateEn> findByIsApprovedAndPostEnumAndStudentId_session(boolean isApproved,PostEnum postEnum,String session);

//    @Query(
//            value = "SELECT * FROM candidate_en WHERE post_enum= :post and is_approved= :status and session= :session and section= :section and course= :course",
//            nativeQuery = true
//    )
//    List<CandidateEn> GetAllCandidatesForSessionSectionCoursePost(@Param("post")String post,@Param("status")boolean status,@Param("session")String session,@Param("section")String section,@Param("course")String course);

    List<CandidateEn> findByPostEnumAndIsApprovedAndStudentId_sessionAndStudentId_sectionAndStudentId_course(PostEnum postEnum,boolean isApproved,String session,String section,CourseEnum course);

//    @Query(
//            value = "SELECT * FROM candidate_en WHERE post_enum= :post and session= :session",
//            nativeQuery = true
//    )
//    List<CandidateEn> GetAllCandidatesForSessionForPost(@Param("session")String session , @Param("post")String post);

    List<CandidateEn> findByPostEnumAndStudentId_session(PostEnum postEnum,String session);

//This query is used to find all the candidates for particular post session course
    List<CandidateEn> findByStudentId_sessionAndStudentId_courseAndPostEnum(String session , CourseEnum course, PostEnum postEnum);

    @Query(
            value = "SELECT c.* FROM candidate_en c " +
                    "JOIN user_en s ON c.student_id = s.id " +
                    "WHERE s.session = :session",
            nativeQuery = true
    )
    List<CandidateEn> getAllCandidatesOfSession(@Param("session") String session);

    @Query(
            value = "SELECT c.* FROM candidate_en c " +
                    "JOIN user_en s ON c.student_id = s.id " +
                    "WHERE s.session = :session AND s.section=:section AND s.course=:course",
            nativeQuery = true
    )
    List<CandidateEn> getAllCandidatesOfSessionSectionCourse(@Param("session")String session,@Param("section")String section,@Param("course")String course);

    @Query(
            value = "SELECT c.* FROM candidate_en c " +
                    "JOIN user_en s ON c.student_id = s.id " +
                    "WHERE s.session = :session AND s.section=:section AND s.course=:course AND c.post_enum=:post",
            nativeQuery = true
    )
    List<CandidateEn> getAllCandidatesOfSessionSectionCoursePost(@Param("session")String session,@Param("section")String section,@Param("course")String course,@Param("post")String post);

    @Query(
            value = "SELECT c.* FROM candidate_en c " +
                    "JOIN user_en s ON c.student_id = s.id " +
                    "WHERE s.session = :session  AND s.course=:course",
            nativeQuery = true
    )
    List<CandidateEn> getAllCandidatesOfSessionCourse(@Param("session")String session,@Param("course")String course);

    @Query(
            value = "SELECT c.* FROM candidate_en c " +
                    "JOIN user_en s ON c.student_id = s.id " +
                    "WHERE s.session = :session  AND c.post_enum=:post",
            nativeQuery = true
    )
    List<CandidateEn> getAllCandidatesOfSessionPost(@Param("session")String session,@Param("post")String post);

}

