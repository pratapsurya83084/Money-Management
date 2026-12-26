package com.monenyManager.moneyManager.services;

import com.monenyManager.moneyManager.dtos.AuthDto;
import com.monenyManager.moneyManager.dtos.ProfileDto;
import com.monenyManager.moneyManager.entity.ProfileEntity;
import com.monenyManager.moneyManager.repository.ProfileRepository;
import com.monenyManager.moneyManager.utils.JwtUtils;
import lombok.RequiredArgsConstructor;


import org.apache.catalina.core.ApplicationContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final EmailService emailService;
     private final PasswordEncoder passwordEncoder;
     private  final AuthenticationManager authenticationManager; // important concepts
     private final JwtUtils jwtUtils;



     @Value("${app.activation.url}")
    private String activationUrl;
    public ProfileDto registerProfile(ProfileDto profileDto) {
        ProfileEntity newProfile = toEntity(profileDto);
        newProfile.setActivationToken(UUID.randomUUID().toString());

        String  hashPassword = passwordEncoder.encode(profileDto.getPassword());
        newProfile.setPassword(hashPassword);
        ProfileEntity savedProfile = profileRepository.save(newProfile);

        String activationTokenLink = activationUrl+"/api/v1.0/user/activate?token="+newProfile.getActivationToken();
        String to = newProfile.getEmail();
        String subject = "Activate your Money Manager account";
        String body = "Click the following link to  Activate your account : "+ activationTokenLink;

        emailService.SendMail(to,subject,body);
        return toDto(savedProfile);
    }


    public ProfileEntity toEntity(ProfileDto profileDto) {

        return ProfileEntity.builder()
                .id(profileDto.getId())
                .fullName(profileDto.getFullName())
                .email(profileDto.getEmail())   // FIXED
                .password(profileDto.getPassword())
                .profileImageUrl(profileDto.getProfileImageUrl())
                .createdAt(profileDto.getCreatedAt())
                .updatedAt(profileDto.getUpdatedAt())
                .build();
    }

    public ProfileDto toDto(ProfileEntity profileEntity) {

        return ProfileDto.builder()
                .id(profileEntity.getId())
                .fullName(profileEntity.getFullName())
                .email(profileEntity.getEmail())
                .profileImageUrl(profileEntity.getProfileImageUrl())
                .createdAt(profileEntity.getCreatedAt())
                .updatedAt(profileEntity.getUpdatedAt())
                .build();
    }


public boolean activateProfile(String token){
  return profileRepository.findByactivationToken(token).map(profile-> {
        profile.setIsActive(true);
        profileRepository.save(profile);
        return true;
    }).orElse(false);
  }


    //isActive profiile not then return false
    public boolean IsActiveProfile(String email){
        // :: is called a Method Reference operator in Java.
        // Takes the ProfileEntity object and extracts its isActive value.
        return profileRepository.findByEmail(email).map(ProfileEntity::getIsActive).orElse(false);
    }

    //get email from authorized token
    public  ProfileEntity getCurrentProfile(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();  // extract from middleware Authorization.
      String email =  authentication.getName();
     return profileRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Profile Not Found With email :"+ email));
    }

    //get Public Profile
    public ProfileDto getPublicProfile(String email){
        ProfileEntity currentUser = null;
        if(email == null){
         //then get from application context holder
            currentUser = getCurrentProfile();
        }else{
            currentUser = profileRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Profile Not Found With email :"+ email));
        }

        //convert profileEntity to profileDto.
        return ProfileDto.builder()
                .id(currentUser.getId())
                .fullName(currentUser.getFullName())
                .email(currentUser.getEmail())
                .profileImageUrl(currentUser.getProfileImageUrl())
                .createdAt(currentUser.getCreatedAt())
                .updatedAt(currentUser.getUpdatedAt())
                .build();
    }


    public Map<String, Object> authenticateAndGenerateToken(AuthDto authDto) {

        //check email and password with db email and password if match then generate Token
     try{
         authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authDto.getEmail(),authDto.getPassword()));
         //generate jwt token
         String token =  jwtUtils.generateToken(authDto.getEmail());

         return Map.of("token",token,
                 "user",getPublicProfile(authDto.getEmail()));
     }catch (Exception e){
       throw new RuntimeException("Invalid email or Password");
     }

    }
}