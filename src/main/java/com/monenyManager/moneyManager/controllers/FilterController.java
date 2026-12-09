package com.monenyManager.moneyManager.controllers;

import com.monenyManager.moneyManager.dtos.ExpenseDto;
import com.monenyManager.moneyManager.dtos.FilterDto;
import com.monenyManager.moneyManager.dtos.IncomeDto;
import com.monenyManager.moneyManager.services.ExpenseService;
import com.monenyManager.moneyManager.services.IncomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/filter")
public class FilterController {

    private  final IncomeService incomeService;
    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<?> filterTransaction(@RequestBody FilterDto filter){
        LocalDate startDate = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.MIN;
        LocalDate endDate = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();

        String keyword = filter.getKeyword() != null ? filter.getKeyword() : "";
        String sortField = filter.getSortField() != null ? filter.getSortField() : "date";

        Sort.Direction direction = "desc".equalsIgnoreCase(filter.getSortOrder()) ? Sort.Direction.DESC :Sort.Direction.ASC;
        Sort sort = Sort.by(direction,sortField);
        if ("income".equalsIgnoreCase(filter.getType())){
          List<IncomeDto> income = incomeService.filterIncome(startDate,endDate,keyword,sort);
          return ResponseEntity.ok(income);
        }else if ("expenses".equalsIgnoreCase(filter.getType())){
          List<ExpenseDto> expenses = expenseService.filterExpense(startDate,endDate,keyword,sort);
        return  ResponseEntity.ok(expenses);
        }else{
            return ResponseEntity.badRequest().body("Invalid type. Must be 'income' or 'expense'");
        }

    }


}
