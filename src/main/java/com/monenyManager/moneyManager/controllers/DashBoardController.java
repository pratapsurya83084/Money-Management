package com.monenyManager.moneyManager.controllers;

import com.monenyManager.moneyManager.services.DashBoardServices;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/dashboard")
public class DashBoardController {

    private final DashBoardServices dashBoardServices;

    @GetMapping("/getdashboard-data")
    public ResponseEntity<Map<String ,Object>> getTotalDashboardData(){
        Map<String ,Object> dashboardData =   dashBoardServices.GetDashBoardData();
        return ResponseEntity.ok(dashboardData);
    }


}
