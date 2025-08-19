package com.VM.Voting.Services;

import com.VM.Voting.Entities.UserEn;
import com.VM.Voting.Repositories.UserRepo;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.support.ReactivePageableExecutionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
public class CloudinaryService {
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private Cloudinary cloudinary;
    @Transactional
    public ResponseEntity<?> uploadImage(MultipartFile file,String StudentID)  {
        try{
            if(file.isEmpty()){
                return ResponseEntity.badRequest().body("Plz pass the correct file");
            }
            UserEn userEn=userRepo.findByStudentID(StudentID);
            if(userEn==null){
                return ResponseEntity.notFound().build();
            }
            Map resp=cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap("resource_type","auto","folder","profilePicture"));
            String publicId = (String) resp.get("public_id");

            String imageUrl = (String) resp.get("secure_url");
            userEn.setImageUrl(imageUrl);
            userEn.setImagePublicId(publicId);
            return ResponseEntity.ok(resp);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Failed to upload image ");
        }

    }
    @Transactional
    public ResponseEntity<?> updateImage(MultipartFile newfile,String StudentID){
        try{
            if(newfile.isEmpty() || newfile==null){
                return ResponseEntity.badRequest().body("Enter Valid details");
            }
            UserEn userEn=userRepo.findByStudentID(StudentID);
            if(userEn!=null){
                if(userEn.getImageUrl().isEmpty() || userEn.getImagePublicId().isEmpty()){
                    Map response=cloudinary.uploader().upload(
                            newfile.getBytes(),
                            ObjectUtils.asMap("resource_type","auto","folder","profilePicture")
                    );
                    userEn.setImagePublicId((String)response.get("public_id"));
                    userEn.setImageUrl((String)response.get("url"));
                    return ResponseEntity.ok("Image Updated Successfully");
                }else{
                    Map uploadResult = cloudinary.uploader().upload(
                            newfile.getBytes(),
                            ObjectUtils.asMap(
                                    "public_id", userEn.getImagePublicId(), // Same public_id as before
                                    "overwrite", true,                      // Purani image ko replace kare
                                    "resource_type", "image"
                            )
                    );

                    String updatedUrl = (String) uploadResult.get("secure_url");
                    userEn.setImageUrl(updatedUrl);
                    System.out.println("Updated Image URL: " + updatedUrl);
                    return ResponseEntity.ok("Image Updated Successfully ");
                }
            }
            return ResponseEntity.notFound().build();
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error while updating image");
        }
    }
}
