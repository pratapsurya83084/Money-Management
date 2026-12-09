package com.monenyManager.moneyManager.repository;


import com.monenyManager.moneyManager.entity.IncomeEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IncomeRepository extends JpaRepository<IncomeEntity,Long> {

    //findbyprofileIdOrderByDateDesc
    List<IncomeEntity> findByProfileIdOrderByDateDesc(Long profileId);

    //findtop5byprofileIdorderbyDateDesc
    List<IncomeEntity> findTop5ByProfileIdOrderByDateDesc(Long profileId);

    //find TotalExpenseByProfileId
    @Query("SELECT SUM(e.amount) FROM IncomeEntity e WHERE e.profile.id= :profileId")
    BigDecimal findTotalExpenseByProfileId(@Param("profileId") Long profileId);

    //findByprofileIdAndDateBetweenAndNameContainingIgnoreCase
    List<IncomeEntity> findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(Long profileId , LocalDate startDate , LocalDate endDate , String keyword, Sort sort);

    List<IncomeEntity> findByprofileIdAndDateBetween(Long profileId,LocalDate startDate , LocalDate endDate);

}
