package com.monenyManager.moneyManager.entity;

import jakarta.persistence.*;
import jdk.jshell.Snippet;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.lang.reflect.Type;
import java.time.LocalDateTime;

@Entity
@Table(name="tbl_profiles")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ProfileEntity {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private  Long id;
    private String fullName;
    @Column(unique = true)
    private String email;

    private String password;

    private String profileImageUrl;
    @Column(updatable = false)
    @CreationTimestamp
    private  LocalDateTime createdAt;
    @UpdateTimestamp
    private  LocalDateTime updatedAt;
    private Boolean isActive;
    private  String activationToken;



    @PrePersist
    public  void prePersist(){
        if (isActive == null){
            isActive = false;
        }
    }

}
