package com.monenyManager.moneyManager.repository;

import com.monenyManager.moneyManager.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<ProfileEntity ,Long>  {
    Optional<ProfileEntity> findByEmail(String email);

    Optional<ProfileEntity> findByactivationToken(String activationToken);
}

