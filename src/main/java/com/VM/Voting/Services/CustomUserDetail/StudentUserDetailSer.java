package com.VM.Voting.Services.CustomUserDetail;

import com.VM.Voting.DTOs.StudentDto;
import com.VM.Voting.Entities.UserEn;
import com.VM.Voting.Mappers.UserMap;
import com.VM.Voting.Repositories.UserRepo;
import com.VM.Voting.Services.UserDetail.StudentUserPrincipal;
import com.VM.Voting.Services.UserSer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class StudentUserDetailSer implements UserDetailsService{
    @Autowired
    private UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String StudentID) throws UsernameNotFoundException {
            UserEn userEn=userRepo.findByStudentID(StudentID);
            if(userEn==null){
                throw new UsernameNotFoundException("User not found");
            }
//        StudentDto student= UserMap.EntityToDto(userEn);
            return new StudentUserPrincipal(userEn);
    }
}
