package com.VM.Voting.Entities;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CandidateEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//  This the unique id for each student
    private Long Id;
    @NotNull(message = "Name is must")
    @Size(min = 4)
    @Column(nullable = false)
//    This the Name of the Candidate
    private String candidateName;
    @Column(nullable = false)
    @Size(min = 20)
//    This is the Menifesto of the Candidate
    private String manifesto;
//    This is the Approval Status Wheather Approved of Not For Post
    private boolean isApproved=false;
    @OneToOne
    @JoinColumn(name = "studentId")
//    This is the id of the student who is candidate
    private UserEn studentId;
//    This is the Time when the Candidate is Created
    private final Timestamp createdAt=Timestamp.from(Instant.now());
//    These are total votes Candidate Get
    private int totalVote=0;
//    Votes got
    @OneToMany(mappedBy = "candidateId",cascade = CascadeType.ALL,orphanRemoval = true)
//    These Are Details of the Voters Who Voted to this candidate
    private Set<VoteEn> votesRecieved=new HashSet<>();
    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
//    This is the Post for which the Candidate Is Applied For
    private PostEnum postEnum;

    private boolean isWinner=false;


    @OneToOne(mappedBy = "candidateEn",orphanRemoval = true,cascade = CascadeType.ALL)
    private WinnerEn winnerEn;
}
