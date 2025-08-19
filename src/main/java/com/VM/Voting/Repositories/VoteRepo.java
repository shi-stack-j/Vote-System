package com.VM.Voting.Repositories;

import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Entities.VoteEn;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VoteRepo extends JpaRepository<VoteEn,Long> {
    VoteEn findByVoterId_StudentIDAndVotedForPost(String VoterId,PostEnum VotedForPost);
    Long countByVotedForPost(PostEnum postEnum);
    @Transactional
    @Modifying
    @Query(
            value = "DELETE FROM vote_en WHERE voted_for_post = :postEnum",
            nativeQuery = true
    )
    void deleteVotesForPost(@Param("postEnum")String postEnum);


    List<VoteEn> findByCandidateId_StudentId_sectionAndCandidateId_StudentId_sessionAndCandidateId_StudentId_courseAndVotedForPost(String section, String session, CourseEnum course,PostEnum votedForPost);
//    @Query(
//            value = """
//                    SELECT v
//                    From voter_en v
//                    JOIN v.voter_id u
//                    WHERE
//                    u.section= :section AND
//                    u.session= :session AND
//                    u.course= :course   AND
//                    v.votedForPost=:post
//                    """,
//            nativeQuery = true
//    )
//    List<VoteEn> getAllVotesForSessionPostSectionCourse(
//            @Param("section") String section,
//            @Param("session") String session,
//            @Param("course") String course,
//            @Param("post")String post
//    );

    @Query(
            value= """
                    SELECT section, session, course, voted_for_post, candidate_id, candidate_name, total_votes
                    FROM (
                        SELECT
                            u.section,
                            u.session,
                            u.course,
                            v.voted_for_post,
                            c.id AS candidate_id,
                            c.candidate_name,
                            COUNT(*) AS total_votes,
                            ROW_NUMBER() OVER (
                                PARTITION BY u.course, u.section, v.voted_for_post
                                ORDER BY COUNT(*) DESC, c.id ASC
                            ) AS rn
                        FROM vote_en v
                        JOIN user_en u ON v.voter_id = u.id
                        JOIN candidate_en c ON v.candidate_id = c.id
                        WHERE u.session = :session 
                        GROUP BY u.section, u.session, u.course, v.voted_for_post, c.id
                    ) ranked
                    WHERE rn=1              
                    """,
            nativeQuery = true
    )
    List<Object[]>GetResultForSession(@Param("session")String session);

    @Query(
            value = """
                    SELECT section, session, course, voted_for_post, candidate_id, candidate_name, total_votes
                    FROM (
                        SELECT
                            u.section,
                            u.session,
                            u.course,
                            v.voted_for_post,
                            c.id AS candidate_id,
                            c.candidate_name,
                            COUNT(*) AS total_votes,
                            ROW_NUMBER() OVER (
                                PARTITION BY u.course, u.section, v.voted_for_post
                                ORDER BY COUNT(*) DESC, c.id ASC
                            ) AS rn
                        FROM vote_en v
                        JOIN user_en u ON v.voter_id = u.id
                        JOIN candidate_en c ON v.candidate_id = c.id
                        WHERE u.session = :session   
                          AND u.course = :course        
                        GROUP BY u.section, u.session, u.course, v.voted_for_post, c.id
                    ) ranked
                    WHERE rn = 1;
                                      
                    """,
            nativeQuery = true
    )
    List<Object[]> GetResultForSessionCourse(@Param("session") String session,@Param("course")String course);

    @Query(
            value= """
                    SELECT section, session, course, voted_for_post, candidate_id, candidate_name, total_votes
                    FROM (
                        SELECT
                            u.section,
                            u.session,
                            u.course,
                            v.voted_for_post,
                            c.id AS candidate_id,
                            c.candidate_name,
                            COUNT(*) AS total_votes,
                            ROW_NUMBER() OVER (
                                PARTITION BY u.course, u.section, v.voted_for_post
                                ORDER BY COUNT(*) DESC, c.id ASC
                            ) AS rn
                        FROM vote_en v
                        JOIN user_en u ON v.voter_id = u.id
                        JOIN candidate_en c ON v.candidate_id = c.id
                        WHERE u.session = :session    
                          AND u.course = :course        
                          AND v.voted_for_post = :post 
                        GROUP BY u.section, u.session, u.course, v.voted_for_post, c.id
                    ) ranked
                    WHERE rn = 1
                                       
                    """,
            nativeQuery = true
    )
    List<Object[]> GetResultForSessionCoursePost(@Param("session")String session,@Param("course")String course,@Param("post")String post);

    @Query(
            value= """
                    SELECT section, session, course, voted_for_post, candidate_id, candidate_name, total_votes
                    FROM (
                        SELECT
                            u.section,
                            u.session,
                            u.course,
                            v.voted_for_post,
                            c.id AS candidate_id,
                            c.candidate_name,
                            COUNT(*) AS total_votes,
                            ROW_NUMBER() OVER (
                                PARTITION BY u.course, u.section, v.voted_for_post
                                ORDER BY COUNT(*) DESC, c.id ASC
                            ) AS rn
                        FROM vote_en v
                        JOIN user_en u ON v.voter_id = u.id
                        JOIN candidate_en c ON v.candidate_id = c.id
                        WHERE u.session = :session        
                          AND v.voted_for_post = :section     
                        GROUP BY u.section, u.session, u.course, v.voted_for_post, c.id
                    ) ranked
                    WHERE rn = 1;
                                        
                    """,
            nativeQuery = true
    )
    List<Object[]> GetResultSessionPost(@Param("session")String session,@Param("post")String post);

    @Query(
            value= """
                    SELECT section, session, course, voted_for_post, candidate_id, candidate_name, total_votes
                    FROM (
                        SELECT
                            u.section,
                            u.session,
                            u.course,
                            v.voted_for_post,
                            c.id AS candidate_id,
                            c.candidate_name,
                            COUNT(*) AS total_votes,
                            ROW_NUMBER() OVER (
                                PARTITION BY u.course, u.section, v.voted_for_post
                                ORDER BY COUNT(*) DESC, c.id ASC
                            ) AS rn
                        FROM vote_en v
                        JOIN user_en u ON v.voter_id = u.id
                        JOIN candidate_en c ON v.candidate_id = c.id
                        WHERE u.session = :session    
                          AND u.course = :course        
                          AND u.section= :section
                        GROUP BY u.section, u.session, u.course, v.voted_for_post, c.id
                    ) ranked
                    WHERE rn = 1
                                       
                    """,
            nativeQuery = true
    )
    List<Object[]> GetResultForSessionCourseSection(@Param("session")String session,@Param("course")String course,@Param("section")String section);
}
