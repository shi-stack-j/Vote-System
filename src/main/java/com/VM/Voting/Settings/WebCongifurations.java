package com.VM.Voting.Settings;

import com.VM.Voting.Services.CustomUserDetail.AdminUserDatilSer;
import com.VM.Voting.Services.CustomUserDetail.StudentUserDetailSer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

@EnableWebSecurity
@Configuration
@EnableMethodSecurity
public class WebCongifurations {
    @Autowired
    private StudentUserDetailSer studentUserDetailSer;
    @Autowired
    private AdminUserDatilSer adminUserDatilSer;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity security) throws Exception {
        return security
//                .authenticationProvider(AdminauthenticationProvider())
//                .authenticationProvider(UserAuthenticationProvider())
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(request->request
                        .requestMatchers("/Admin/**").hasAuthority("ADMIN")
                        .requestMatchers("/Auth/AdminLogin","/Auth/StudentLogin").permitAll()
                        .anyRequest().authenticated())
//                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID")
                )
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)).build();
//                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).build();
    }
    @Bean
    public AuthenticationProvider AdminauthenticationProvider(){
        DaoAuthenticationProvider Adminauth=new DaoAuthenticationProvider();
        Adminauth.setPasswordEncoder(new BCryptPasswordEncoder(10));
        Adminauth.setUserDetailsService(adminUserDatilSer);
        return Adminauth;
    }
    @Bean
    public AuthenticationProvider UserAuthenticationProvider(){
        DaoAuthenticationProvider Userauth=new DaoAuthenticationProvider();
        Userauth.setPasswordEncoder(new BCryptPasswordEncoder(10));
        Userauth.setUserDetailsService(studentUserDetailSer);
        return Userauth;
    }
    @Bean(name="studentAuthenticationManager")
    @Qualifier("studentAuthenticationManager")
    public AuthenticationManager studentAuthenticationManager(AuthenticationConfiguration studentconfig) throws Exception{
        return new ProviderManager(List.of(UserAuthenticationProvider()));
    }
    @Bean(name="adminAuthenticationManager")
    @Qualifier("adminAuthenticationManager")
    @Primary
    public AuthenticationManager adminAuthenticationManager(AuthenticationConfiguration adminconfig) throws Exception{
        return new ProviderManager(List.of(AdminauthenticationProvider()));
    }
}
