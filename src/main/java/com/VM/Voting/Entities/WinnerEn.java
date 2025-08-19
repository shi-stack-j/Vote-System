package com.VM.Voting.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.sql.Timestamp;
import java.time.Instant;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "winner_en",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"session", "section", "course", "post"})
        }
)
@Entity
public class WinnerEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String Student_Name;
    @Column(nullable = false,unique = true)
    private String Student_ID;
    @Column(nullable = false)
    private String section;
//    @Column(nullable = false)
    @OneToOne
    @JoinColumn(name="candidate_id")
    private CandidateEn candidateEn;
    @Column(nullable = false)
    private String session;
    @Column(nullable = false)
    private CourseEnum course;
    @Column(nullable = false)
    private PostEnum post;
    private final Timestamp createdAt= Timestamp.from(Instant.now());
}
