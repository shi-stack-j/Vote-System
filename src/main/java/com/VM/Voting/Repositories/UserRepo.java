package com.VM.Voting.Repositories;

import com.VM.Voting.Entities.UserEn;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface UserRepo extends JpaRepository<UserEn,Long> {
    UserEn findByStudentID(String StudentID);

    @Query(
            value = """
                   SELECT *
                   FROM user_en 
                   WHERE 
                   section= :section AND 
                   session= :session AND 
                   course=  :course
                   """,
            nativeQuery = true
    )
    List<UserEn> getAllStudentsSessionSectionCourse(@Param("course") String course ,@Param("session")String session,@Param("section") String section);

    @Query(
            value = """
                   SELECT *
                   FROM user_en 
                   WHERE 
                   session= :session AND 
                   course=  :course
                   """,
            nativeQuery = true
    )
    List<UserEn> getAllStudentsSessionCourse(@Param("course") String course ,@Param("session")String session);

    @Transactional
    @Modifying
    @Query(
            value = """
                    DELETE FROM user_en 
                    WHERE 
                    session=:session AND
                    section=:section AND
                    course=:course 
                    """,
            nativeQuery = true
    )
    void DeleteAllStudentsSessionSectionCourse(@Param("course") String course , @Param("session")String session, @Param("section")String section);

    @Transactional
    @Modifying
    @Query(
            value = """
                    DELETE FROM user_en 
                    WHERE 
                    session=:session AND
                    course=:course 
                    """,
            nativeQuery = true
    )
    void DeleteAllStudentsSessionCourse(@Param("course") String course , @Param("session")String session);

}
