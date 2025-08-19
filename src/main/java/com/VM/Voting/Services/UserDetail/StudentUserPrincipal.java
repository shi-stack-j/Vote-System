package com.VM.Voting.Services.UserDetail;
import com.VM.Voting.Entities.UserEn;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.List;
public class StudentUserPrincipal implements UserDetails {
    private String StudentName;
    @Getter
    private String studentId;
    private String password;
    @Getter
    private String role;
    @Getter
    private String session;
    @Getter
    private String section;
    @Getter
    private String course;
    @Getter
    private Timestamp createdAt;
    @Getter
    private Long candidateId;
    public StudentUserPrincipal(UserEn userEn){
        this.createdAt=userEn.getCreatedAt();
        this.StudentName=userEn.getStudentName();
        this.studentId=userEn.getStudentID();
        this.password=userEn.getPassword();
        this.role=userEn.getRole();
        this.section=userEn.getSection();
        this.session=userEn.getSession();
        this.course=userEn.getCourse().name();
        this.candidateId=userEn.getCandidateId()!=null?userEn.getCandidateId().getId():-1;
    }
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return studentId;
    }
    public String getName(){
        return StudentName;
    }
}
