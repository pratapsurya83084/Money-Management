package com.monenyManager.moneyManager.services;

import com.monenyManager.moneyManager.dtos.ExpenseDto;
import com.monenyManager.moneyManager.dtos.IncomeDto;
import com.monenyManager.moneyManager.entity.CategoryEntity;
import com.monenyManager.moneyManager.entity.ExpenseEntity;
import com.monenyManager.moneyManager.entity.IncomeEntity;
import com.monenyManager.moneyManager.entity.ProfileEntity;
import com.monenyManager.moneyManager.repository.CategoryRepository;
import com.monenyManager.moneyManager.repository.ExpenseRepository;
import com.monenyManager.moneyManager.repository.IncomeRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
//@AllArgsConstructor
@Service
public class IncomeService {
    private final CategoryRepository categoryRepository;
    private  final IncomeRepository incomeRepository;
    private final ProfileService profileService;


    public IncomeDto addExpense(IncomeDto dto){
        //first check userProfile is exist
        ProfileEntity profile = profileService.getCurrentProfile();
        //get category
        CategoryEntity category = categoryRepository.findById(dto.getCategoryId()).orElseThrow(()->new RuntimeException("Category Not Found"));
        IncomeEntity newEntity = toEntity(dto,category,profile);
        newEntity = incomeRepository.save(newEntity);
        return toDto(newEntity);
    }

    //getcurrent month expense for currentUser
    public List<IncomeDto> getCurrentMonthExpenseOfcurrentUser(){
        //extract profileId
        ProfileEntity profile = profileService.getCurrentProfile();
        LocalDate now = LocalDate.now();

        LocalDate startDate = now.withDayOfMonth(1);
        LocalDate endDate   = now.withDayOfMonth(now.lengthOfMonth());

        List<IncomeEntity> incomeList = incomeRepository.findByprofileIdAndDateBetween(profile.getId(),startDate , endDate);
        return incomeList.stream().map(this::toDto).toList();
    }

    public void IncomeDeleteByid(Long id){
        ProfileEntity profile = profileService.getCurrentProfile();
        IncomeEntity expense =  incomeRepository.findById(id).orElseThrow(()-> new RuntimeException("Expense is Not Found"));

        if (!expense.getProfile().getId().equals(profile.getId())){
            throw new RuntimeException("Unauthorized to Delete Expense");
        }
        incomeRepository.delete(expense);
    }

    public List<IncomeDto> findTop5ByProfileId(){
        ProfileEntity profile = profileService.getCurrentProfile();
        List<IncomeEntity> top5Expense = incomeRepository.findTop5ByProfileIdOrderByDateDesc(profile.getId());
        List<IncomeDto> dtoListOf5Expense = top5Expense.stream().map(this::toDto).toList();
        return dtoListOf5Expense;
    }

    public BigDecimal findTtoalIncomeByprofileID(){
        ProfileEntity profile = profileService.getCurrentProfile();
        BigDecimal totalIncome = incomeRepository.findTotalExpenseByProfileId(profile.getId());
        return totalIncome != null ? totalIncome : BigDecimal.ZERO;
    }

    //findByProfileIdAndDateBetweenAndNameContainingIgnoreCase
    public List<IncomeDto> filterIncome(LocalDate startDate , LocalDate endDate, String keyword , Sort sort){
        //get current user Id
        ProfileEntity profile = profileService.getCurrentProfile();
        List<IncomeEntity> incomeFilter = incomeRepository.findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(profile.getId(),startDate,endDate,keyword,sort);
        return incomeFilter.stream().map(this::toDto).toList();
    }


    //create helper function to convert dto to entity
    private IncomeEntity toEntity(IncomeDto dto , CategoryEntity category , ProfileEntity profile){
        return IncomeEntity.builder()
                .name(dto.getName())
                .icon(dto.getIcon())
                .amount(dto.getAmount())
                .date(dto.getDate())
                .profile(profile)
                .category(category)
                .build();
    }

    //helper function to convert Entity to toDto
    private IncomeDto toDto(IncomeEntity entity){
        return IncomeDto.builder()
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
