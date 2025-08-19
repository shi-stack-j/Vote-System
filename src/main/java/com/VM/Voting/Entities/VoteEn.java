package com.VM.Voting.Entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.sql.Timestamp;
import java.time.Instant;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
//This will check that for every entry their Voter_Id and Voter_Post should not be same
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"Voter_Id","Voted_For_Post"})
        }
)
public class VoteEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    This is the unique id for vote record
    private Long Id;
    @ManyToOne
    @JoinColumn(name="voterId")
//    This is the id of the student who voted
    private UserEn voterId;
    @ManyToOne
    @JoinColumn(name="candidateId")
//    This the id of the Candidate to whom voted
    private CandidateEn candidateId;
//    This is the time when the Student Voter Hash Voted
    private final Timestamp votedAt=Timestamp.from(Instant.now());
//    This is the post for which voter has voted
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private PostEnum votedForPost;

}
