package com.VM.Voting.Entities;

import com.VM.Voting.Validators.ValidSession;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.sql.Timestamp;
import java.time.Instant;
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"session","post","course"})
        }
)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class ElectionTimerEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Session is required")
    @ValidSession
    private String session;

    @Enumerated(EnumType.STRING)
    private CourseEnum course;

    @Enumerated(EnumType.STRING)
    private PostEnum post;

    private final Timestamp createdAt=Timestamp.from(Instant.now());

    @Column(nullable = true)
    private Timestamp startTime;

    private boolean isLive=false;

    @ManyToOne
    @JoinColumn(name = "createdBy")
    private AdminEn createdBy;

}
