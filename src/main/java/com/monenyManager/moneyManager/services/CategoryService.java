package com.monenyManager.moneyManager.services;

import com.monenyManager.moneyManager.dtos.CategoryDto;
import com.monenyManager.moneyManager.entity.CategoryEntity;
import com.monenyManager.moneyManager.entity.ProfileEntity;
import com.monenyManager.moneyManager.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.handler.ResponseStatusExceptionHandler;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final ProfileService profileService;
    private final CategoryRepository categoryRepository;


//create newCategory
   public CategoryDto SaveCategory(CategoryDto categoryDto){
//get CurrentProfile
       ProfileEntity profile = profileService.getCurrentProfile();
       //before create category ch3cck first if this is already present or exists then create if not.
     boolean categoryExists =   categoryRepository.existsByNameAndProfileId(categoryDto.getName(),profile.getId());
       if (categoryExists){
          throw new ResponseStatusException(HttpStatus.CONFLICT,"Category with this name is Already Exists");
       }

       //if not exists then create new category
       if(categoryDto.getName()==null && categoryDto.getType() == null && categoryDto.getIcon() == null){
      throw  new ResponseStatusException(HttpStatus.BAD_REQUEST,"All  fields are required");
       }

       CategoryEntity newCategory = toEntity(categoryDto,profile);
          newCategory = categoryRepository.save(newCategory);
          //return categoryDto
          return toDto(newCategory);
   }


   //get currentUserCategories by userId
    public List<CategoryDto> getCurrentUserCategory(){
      //getCurrrentProfile and get its userId then call getCategoryByProfileId
      ProfileEntity profile  = profileService.getCurrentProfile();
      List<CategoryEntity> categories = categoryRepository.findByProfileId(profile.getId());

//             Why use Stream?
//                - To process multiple elements.
//                - To filter data.
//                - To convert one object into another.
//                - To perform operations without writing traditional loops.
  ///  Stream api only work for list and multiple element.
      return categories.stream().map(this::toDto).toList();
    }

      //get Category Based on type of category and profileId(User_id)
    public List<CategoryDto> getCategoryByTypeandProfileId(String  type){
       //getcurrentProfile id
        ProfileEntity profile = profileService.getCurrentProfile();
        Long userId = profile.getId();
        List<CategoryEntity> categories  = categoryRepository.findByTypeAndProfileId(type,userId);
        return categories.stream().map(this::toDto).toList();
   }


   //update category by its id and userProfileId
    public CategoryDto findByIdAndUpdate(Long id,CategoryDto categoryDto){
       //getprofile current and update
        ProfileEntity profile = profileService.getCurrentProfile();
        //find by profileid and categoryId
        CategoryEntity existingCategory = categoryRepository.findByIdAndProfileId(id,profile.getId()).orElseThrow(()-> new RuntimeException("Category Is Not Found"));
          existingCategory.setName(categoryDto.getName());
          existingCategory.setIcon(categoryDto.getIcon());
         CategoryEntity updatedCategory = categoryRepository.save(existingCategory);
      return toDto(updatedCategory);
   }


   private CategoryEntity  toEntity(CategoryDto categoryDto , ProfileEntity profile){
       return CategoryEntity.builder()
               .name(categoryDto.getName())
               .icon(categoryDto.getIcon())
               .profile(profile)
               .type(categoryDto.getType())
               .build();
   }

//todto
    private CategoryDto toDto(CategoryEntity categoryEntity){
      return CategoryDto.builder()
              .name(categoryEntity.getName())
              .icon(categoryEntity.getIcon())
              .type(categoryEntity.getType())
              .profile_id(categoryEntity.getProfile()!= null ? categoryEntity.getProfile().getId() : null)
              .createdAt(categoryEntity.getCreatedAt())
              .updatedAt(categoryEntity.getUpdatedAt())
              .build();
    }


}
