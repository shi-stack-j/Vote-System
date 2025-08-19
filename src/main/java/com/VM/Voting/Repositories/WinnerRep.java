package com.VM.Voting.Repositories;

import com.VM.Voting.Entities.CourseEnum;
import com.VM.Voting.Entities.PostEnum;
import com.VM.Voting.Entities.WinnerEn;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WinnerRep extends JpaRepository<WinnerEn ,Long> {
    List<WinnerEn> findByCourseAndSessionAndSection(CourseEnum course,String session,String section);
    List<WinnerEn> findByCourseAndSessionAndPost(CourseEnum course, String session, PostEnum post);
}
