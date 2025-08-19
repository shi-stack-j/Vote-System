package com.VM.Voting.Repositories;

import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.ElectionTimerEn;
import com.VM.Voting.Entities.PostEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ElectionRepo extends JpaRepository<ElectionTimerEn,Long>{
    ElectionTimerEn findBySessionAndPostAndCourse(String session, PostEnum post, CourseEnum course);
   List<ElectionTimerEn> findBySession(String session);
}
