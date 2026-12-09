package com.monenyManager.moneyManager.services;

import com.monenyManager.moneyManager.dtos.ExpenseDto;
import com.monenyManager.moneyManager.dtos.IncomeDto;
import com.monenyManager.moneyManager.dtos.RecentTransactionDto;
import com.monenyManager.moneyManager.entity.ExpenseEntity;
import com.monenyManager.moneyManager.entity.ProfileEntity;
import com.monenyManager.moneyManager.repository.IncomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class DashBoardServices {

    private   final ProfileService profileService;
    private final ExpenseService expenseService;
    private final IncomeService incomeService;
//    private final RecentTransactionDto recentTransactionDto;

    public Map<String ,Object> GetDashBoardData() {
        //get CurrentProfile
        ProfileEntity profile = profileService.getCurrentProfile();

        Map<String, Object> returnValue = new LinkedHashMap<>();
        //call get totp 5 expense
        List<ExpenseDto> expenseList = expenseService.findTop5ByProfileId();
        //call gettop5income service here
        List<IncomeDto> incomeList = incomeService.findTop5ByProfileId();

        List<RecentTransactionDto> recentTransactions = Stream.concat(incomeList.stream().map(income ->
                        RecentTransactionDto.builder()
                                .id(income.getId())
                                .profileId(profile.getId())
                                .icon(income.getIcon())
                                .name(income.getName())
                                .amount(income.getAmount())
                                .date(income.getDate())
                                .createdAt(income.getCreatedAt())
                                .updatedAt(income.getUpdatedAt())
                                .type("income")
                                .build()),

                expenseList.stream().map(expense ->
                        RecentTransactionDto.builder()
                                .id(expense.getId())
                                .profileId(profile.getId())
                                .icon(expense.getIcon())
                                .name(expense.getName())
                                .amount(expense.getAmount())
                                .date(expense.getDate())
                                .createdAt(expense.getCreatedAt())
                                .updatedAt(expense.getUpdatedAt())
                                .type("expense")
                                .build())
        ).sorted((a, b) -> {
            int camp = b.getDate().compareTo(a.getDate());
            if (camp == 0 && a.getCreatedAt() != null && b.getCreatedAt() != null) {
                b.getCreatedAt().compareTo(a.getCreatedAt());
            }
            return camp;
        }).collect(Collectors.toList());


        returnValue.put("TotalBalance", incomeService.findTtoalIncomeByprofileID().subtract(expenseService.findTtoalExpenseByprofileID()));
        returnValue.put("TotalIncome", incomeService.findTtoalIncomeByprofileID());
        returnValue.put("TotalExpense", expenseService.findTtoalExpenseByprofileID());
        returnValue.put("Recent5Expenses", expenseList);
        returnValue.put("Recent5Income",incomeList);
        returnValue.put("RecentTransaction",recentTransactions); //combined expense and income transactions

        return returnValue;
    }

}
