package com.zorvyn.finance_backend.service;

import com.zorvyn.finance_backend.dto.SummaryDTO;
import com.zorvyn.finance_backend.model.Record;
import com.zorvyn.finance_backend.repository.RecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final RecordRepository repo;

    public SummaryDTO getSummary() {
        Double income = repo.getTotalIncome();
        Double expense = repo.getTotalExpense();
        Double netBalance = income - expense;

        Map<String, Double> categoryTotals = new HashMap<>();
        List<Object[]> categoryData = repo.getCategoryTotals();
        
        for (Object[] row : categoryData) {
            categoryTotals.put((String) row[0], (Double) row[1]);
        }

        return new SummaryDTO(income, expense, netBalance, categoryTotals);
    }

    public Map<String, Double> monthlyTrend() {
        Map<String, Double> trend = new HashMap<>();
        for (Record r : repo.findAll()) {
            String month = r.getDate().getMonth().toString();
            trend.put(month, trend.getOrDefault(month, 0.0) + r.getAmount());
        }

        return trend;
    }
}