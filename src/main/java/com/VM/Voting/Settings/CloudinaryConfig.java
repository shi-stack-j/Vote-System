package com.VM.Voting.Settings;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {
    @Value("${Cloudinary_Url}")
    private String Cloudinary_Url;
    @Bean
    public Cloudinary cloudinary(){
        return new Cloudinary(Cloudinary_Url);
    }
}
