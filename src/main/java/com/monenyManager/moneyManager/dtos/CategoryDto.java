package com.monenyManager.moneyManager.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class CategoryDto {

    private Long id;
    private Long profile_id;   // userId take
    private String name;
    private String icon;
    private String type;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
