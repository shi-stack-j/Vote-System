package com.VM.Voting.Services.CustomUserDetail;

import com.VM.Voting.Entities.AdminEn;
import com.VM.Voting.Repositories.AdminRepo;
import com.VM.Voting.Services.UserDetail.AdminUserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AdminUserDatilSer implements UserDetailsService {
    @Autowired
    private AdminRepo adminRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminEn adminEn=adminRepo.findByAdminName(username);
        if(adminEn==null){
            throw new UsernameNotFoundException("ADmin Not found with the fiven name");
        }

        return new AdminUserPrincipal(adminEn);
    }
}
