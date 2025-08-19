package com.VM.Voting.Entities;
import com.VM.Voting.Validators.ValidSession;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    This is the unique id of the Student
    private Long Id;
    @Column(nullable = false)
//    This is the name of the Student
    private String studentName;
    @Column(nullable = false,unique = true)
    @Size(min=7)
//    This si the Student_Id of the Student Unique
    private String studentID;
    @Email
    @Column(unique = true,nullable = false)
//    This is the Email of the Student unique for each student
    private String studentEmail;
    @Column(nullable = false)
    @Size(min = 3)
//    Password to login for the Student
    private String password;
//    This the Details that he/She has Applied or not for candidate
    private boolean appliedForCandidate=false;
//    This is the Check for the Voting of CR
//    private boolean Hash_Voted_CR=false;
////    This is the Check for the Voting of DC
//    private boolean Hash_Voted_DC=false;
    @OneToOne(mappedBy = "studentId",cascade = CascadeType.ALL)
//    This is the Candidate Id of the Student if he/applied
    private CandidateEn candidateId;
//    This is the Role of the Student
    private final String role="STUDENT";
    @ManyToOne
//    This is the Name Id of the Admin who created Student
    @JoinColumn(name = "createdBy")
    private AdminEn createdBy;
//    This the Time when the student is created
    private final Timestamp createdAt=Timestamp.from(Instant.now());
//    Voted To Whom Candidate Id;
    @OneToMany(mappedBy = "voterId",cascade = CascadeType.ALL)
    private List<VoteEn> votedTo=new ArrayList<>();

//    This is the url of the image uploaded on the serve
    private String ImageUrl="";
//    This is the ImagePublicId to further update the image we will use it
    private String ImagePublicId="";

//    This is the section of the student
    @NotBlank(message = "Section cannot be blank")
    @Size(min = 1, max = 1, message = "Section must be exactly 1 character")
    @Pattern(regexp = "[A-Z]", message = "Section must be a capital letter A-Z")
    private String section="A";
//    This is the course of the Student
    @Enumerated(EnumType.STRING)
//    @NotBlank(message = "Course Is required")
    private CourseEnum course;
//    This is the Session of the Student
    @NotBlank(message = "Session is required")
    @ValidSession
    private String session;
}
