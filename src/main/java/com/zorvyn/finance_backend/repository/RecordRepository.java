package com.zorvyn.finance_backend.repository;

import com.zorvyn.finance_backend.model.Record;
import com.zorvyn.finance_backend.model.enums.RecordType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Long> {

    Page<Record> findByType(RecordType type, Pageable pageable);

    Page<Record> findByCategory(String category, Pageable pageable);

    Page<Record> findByDateBetween(LocalDate start, LocalDate end, Pageable pageable);

    @Query("SELECT COALESCE(SUM(r.amount), 0) FROM Record r WHERE r.type = 'INCOME'")
    Double getTotalIncome();

    @Query("SELECT COALESCE(SUM(r.amount), 0) FROM Record r WHERE r.type = 'EXPENSE'")
    Double getTotalExpense();

    @Query("SELECT r.category, SUM(r.amount) FROM Record r GROUP BY r.category")
    List<Object[]> getCategoryTotals();
}