package com.monenyManager.moneyManager.repository;


import com.monenyManager.moneyManager.entity.ExpenseEntity;

import org.springframework.cglib.core.Local;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseEntity, Long> {

    //findbyprofileIdOrderByDateDesc
    List<ExpenseEntity> findByProfileIdOrderByDateDesc(Long profileId);

    //findtop5byprofileIdorderbyDateDesc
    List<ExpenseEntity> findTop5ByProfileIdOrderByDateDesc(Long profileId);

    //find TotalExpenseByProfileId
    @Query("SELECT SUM(e.amount) FROM ExpenseEntity e WHERE e.profile.id= :profileId")
     BigDecimal findTotalExpenseByProfileId(@Param("profileId") Long profileId);

    //findByprofileIdAndDateBetweenAndNameContainingIgnoreCase
   List<ExpenseEntity> findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(Long profileId , LocalDate startDate , LocalDate endDate , String keyword, Sort sort);

   List<ExpenseEntity> findByprofileIdAndDateBetween(Long profileId, LocalDate startDate , LocalDate endDate);

   // select * from expsense where profileId = ?1 AND date = ?2;
   List<ExpenseEntity> findByProfileIdAndDate(Long profileId , LocalDate date);
}
