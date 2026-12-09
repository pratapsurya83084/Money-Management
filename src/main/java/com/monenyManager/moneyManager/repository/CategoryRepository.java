package com.monenyManager.moneyManager.repository;

import com.monenyManager.moneyManager.dtos.CategoryDto;
import com.monenyManager.moneyManager.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity , Long> {

    //find category by profileId
    List<CategoryEntity>  findByProfileId(Long profileId);

   //find category using categoryId and profileId
     Optional<CategoryEntity> findByIdAndProfileId(Long id, Long  profileId);

     //findby type and profileId
    List<CategoryEntity> findByTypeAndProfileId(String type, Long profileId);

    //findby name and profileId
    Boolean existsByNameAndProfileId(String name,Long profileId);

}
