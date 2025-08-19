package com.VM.Voting.Controllers;

import com.VM.Voting.DTOs.AdminLogin;
import com.VM.Voting.DTOs.StudentLogin;
import com.VM.Voting.Services.AdminSer;
import com.VM.Voting.Services.AuthSer;
import com.VM.Voting.Services.UserSer;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/Auth")
@RestController
public class AuthCon {
    @Autowired
    private AuthSer authSer;

    @PostMapping("/StudentLogin")
    public ResponseEntity<?> StudentLogin(@Valid  @RequestBody StudentLogin studentLogin, HttpServletRequest req){
        return authSer.StudentLogin(studentLogin, req);
    }
    @PostMapping("/AdminLogin")
    public ResponseEntity<?> AdminLogin(@Valid @RequestBody AdminLogin adminLogin, HttpServletRequest req){
        return authSer.AdminLogin(adminLogin,req);
    }
    @GetMapping("/GetCurrentUser")
    public ResponseEntity<?> GetCurrent(){
        return authSer.GetCurrentUser();
    }
}
