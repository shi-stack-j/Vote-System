package com.VM.Voting.Services;

import com.VM.Voting.DTOs.AdminLogin;
import com.VM.Voting.DTOs.StudentLogin;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthSer {
    @Autowired
    @Qualifier("studentAuthenticationManager")
    private AuthenticationManager studentAuthManager;
    @Autowired
    @Qualifier("adminAuthenticationManager")
    private AuthenticationManager adminAuthManager;
    public ResponseEntity<?> StudentLogin(StudentLogin studentLogin, HttpServletRequest req){
        try{
            String studentId=studentLogin.getStudentId();
            String password=studentLogin.getPassword();
            if(studentId==null || studentId.isEmpty() || password==null || password.isEmpty()){
                return ResponseEntity.badRequest().body("Enter valid credentials");
            }
            UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(studentId,password);
            Authentication auth=studentAuthManager.authenticate(token);
            if(!auth.isAuthenticated()){
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
            }
            SecurityContextHolder.getContext().setAuthentication(auth);
            HttpSession session=req.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,SecurityContextHolder.getContext());
            return ResponseEntity.ok("Student Logged In Successfully ");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Trying to Login user"+e.getMessage());
        }
    }
    public ResponseEntity<?> AdminLogin(AdminLogin adminLogin,HttpServletRequest req){
        try{
            String AdminName=adminLogin.getAdminName();
            String password=adminLogin.getPassword();
            if(AdminName==null || AdminName.isEmpty() || password==null || password.isEmpty()){
                return ResponseEntity.badRequest().body("Enter valid credentials");
            }
            UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(AdminName,password);
            Authentication auth=adminAuthManager.authenticate(token);
            if(!auth.isAuthenticated()){
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
            }
            SecurityContextHolder.getContext().setAuthentication(auth);
            HttpSession session=req.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,SecurityContextHolder.getContext());
            return ResponseEntity.ok("Admin Logged In Successfully ");
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Error While Trying to Login Admin");
        }
    }
    public ResponseEntity<?> GetCurrentUser(){
        Object obj=SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(SecurityContextHolder.getContext().getAuthentication().isAuthenticated()){
            return ResponseEntity.ok(obj);
        }
        return ResponseEntity.badRequest().body("Login First");
    }
}
