package com.monenyManager.moneyManager.controllers;


import com.monenyManager.moneyManager.dtos.AuthDto;
import com.monenyManager.moneyManager.dtos.ProfileDto;
import com.monenyManager.moneyManager.services.ProfileService;

import lombok.RequiredArgsConstructor;
import org.etsi.uri.x01903.v13.ResponderIDType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@RestController
@RequiredArgsConstructor
@RequestMapping("user")
public class ProfileController {

   private final ProfileService profileService;

   @PostMapping("register")
   public ResponseEntity<ProfileDto> profileRegister(@RequestBody  ProfileDto profileDto){
       ProfileDto profileRegister   =  profileService.registerProfile(profileDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(profileRegister);
   }


   @GetMapping("/activate")
   public ResponseEntity<String> activateProfile(String token){
       boolean activate = profileService.activateProfile(token);
       if (activate){
            return ResponseEntity.ok("Profile Activated SuccessFully");
       }else{
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Profile Activation failed");
       }
   }

   @PostMapping("/login")
    public ResponseEntity<Map<String ,Object>> login(@RequestBody AuthDto authDto){
       try{
           if (!profileService.IsActiveProfile(authDto.getEmail())){
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message","Account is not active please activate your account First"));
           }
           //create token
           Map<String,Object> response = profileService.authenticateAndGenerateToken(authDto);
           return ResponseEntity.ok(response);
       }catch(Exception e){
     return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message ",e.getMessage()));
       }
    }

    @GetMapping("/test")
    public String Test(){
       return "Testing middleware Endpoint";
    }
}
