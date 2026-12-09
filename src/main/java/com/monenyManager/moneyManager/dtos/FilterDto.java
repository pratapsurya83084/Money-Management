package com.monenyManager.moneyManager.dtos;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
public class FilterDto {
private String type;  // income or expense -> according to call this service only in controller FilterController.
private LocalDate startDate;
private LocalDate endDate;
private String keyword;
private String sortField; // date , amount ,name
private String sortOrder; // asc or desc
}
