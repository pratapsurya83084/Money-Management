package com.monenyManager.moneyManager.services;

import com.monenyManager.moneyManager.dtos.ExpenseDto;
import com.monenyManager.moneyManager.entity.CategoryEntity;
import com.monenyManager.moneyManager.entity.ExpenseEntity;
import com.monenyManager.moneyManager.entity.ProfileEntity;
import com.monenyManager.moneyManager.repository.CategoryRepository;
import com.monenyManager.moneyManager.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
//@RequiredArgsConstructor
@AllArgsConstructor
public class ExpenseService {

    private final CategoryRepository categoryRepository;
    private  final ExpenseRepository expenseRepository;
    private  final ProfileService profileService;

    
    //save Expense Service method
    public ExpenseDto addExpense(ExpenseDto dto){

        //first check userProfile is exist
       ProfileEntity profile = profileService.getCurrentProfile();
      //get category
       CategoryEntity category = categoryRepository.findById(dto.getCategoryId()).orElseThrow(()->new RuntimeException("Category Not Found"));
      ExpenseEntity newEntity = toEntity(dto,category,profile);
        newEntity = expenseRepository.save(newEntity);
        return toDto(newEntity);
    }

    //getcurrent month expense for currentUser
    public List<ExpenseDto> getCurrentMonthExpenseOfcurrentUser(){
        //extract profileId

        ProfileEntity profile = profileService.getCurrentProfile();
        LocalDate now = LocalDate.now();

       LocalDate startDate = now.withDayOfMonth(1);
       LocalDate endDate   = now.withDayOfMonth(now.lengthOfMonth());

      List<ExpenseEntity> expenseList = expenseRepository.findByprofileIdAndDateBetween(profile.getId(),startDate , endDate);
     return expenseList.stream().map(this::toDto).toList();
    }

    // deleteExpenseById
    public void  ExpenseDeleteByid(Long id){
        ProfileEntity profile = profileService.getCurrentProfile();
      ExpenseEntity expense =  expenseRepository.findById(id).orElseThrow(()-> new RuntimeException("Expense is Not Found"));

      if (!expense.getProfile().getId().equals(profile.getId())){
        throw new RuntimeException("Unauthorized to Delete Expense");
      }
      expenseRepository.delete(expense);
    }

    public List<ExpenseDto> findTop5ByProfileId(){
        ProfileEntity profile = profileService.getCurrentProfile();
        List<ExpenseEntity> top5Expense = expenseRepository.findTop5ByProfileIdOrderByDateDesc(profile.getId());
        List<ExpenseDto> dtoListOf5Expense = top5Expense.stream().map(this::toDto).toList();
        return dtoListOf5Expense;
    }

    //findTotalExpenseByProfileId
  public BigDecimal findTtoalExpenseByprofileID(){
        ProfileEntity profile = profileService.getCurrentProfile();
        BigDecimal totalExpense = expenseRepository.findTotalExpenseByProfileId(profile.getId());
                return totalExpense != null ? totalExpense : BigDecimal.ZERO;
    }

    //findByProfileIdAndDateBetweenAndNameContainingIgnoreCase
    public List<ExpenseDto> filterExpense(LocalDate startDate , LocalDate endDate, String keyword , Sort sort){
        //get current user Id
        ProfileEntity profile = profileService.getCurrentProfile();
        List<ExpenseEntity> expenseFilter = expenseRepository.findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(profile.getId(),startDate,endDate,keyword,sort);
         return expenseFilter.stream().map(this::toDto).toList();
    }



    @Transactional
    public List<ExpenseDto> findExpenseByProfielIdandDate(Long profileId,LocalDate date){
    List<ExpenseEntity>  expenseList =  expenseRepository.findByProfileIdAndDate(profileId , date);
    return expenseList.stream().map(this::toDto).toList();
    }


    //create helper function to convert dto to entity
    private ExpenseEntity toEntity(ExpenseDto dto , CategoryEntity category , ProfileEntity profile){
        return ExpenseEntity.builder()
                .name(dto.getName())
                .icon(dto.getIcon())
                .amount(dto.getAmount())
                .date(dto.getDate())
                .profile(profile)
                .category(category)
                .build();
    }
    //helper function to convert Entity to toDto
    private ExpenseDto toDto(ExpenseEntity entity){
        return ExpenseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .amount(entity.getAmount())
                .icon(entity.getIcon())
                .date(entity.getDate())
                .categoryId(entity.getCategory()!=null ?entity.getCategory().getId():null)
                .categoryName(entity.getCategory()!=null ? entity.getCategory().getName() :"N/A")
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
