package com.zorvyn.finance_backend.service;

import com.zorvyn.finance_backend.dto.RecordDTO;
import com.zorvyn.finance_backend.model.Record;
import com.zorvyn.finance_backend.model.User;
import com.zorvyn.finance_backend.model.enums.RecordType;
import com.zorvyn.finance_backend.repository.RecordRepository;
import com.zorvyn.finance_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class RecordService {

    private final RecordRepository recordRepo;
    private final UserRepository userRepo;

    public Record create(RecordDTO dto) {
       
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepo.findByEmail(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (!Boolean.TRUE.equals(user.getActive()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot assign records to an inactive user");

        Record r = Record.builder()
                .amount(dto.getAmount())
                .type(dto.getType())
                .category(dto.getCategory())
                .date(dto.getDate() != null ? dto.getDate() : LocalDate.now())
                .note(dto.getNote())
                .user(user)
                .build();

        return recordRepo.save(r);
    }

    public Page<Record> getFiltered(
            String type,
            String category,
            LocalDate start,
            LocalDate end,
            int page,
            int size
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("date").descending());

        if (type != null)
            return recordRepo.findByType(RecordType.valueOf(type.toUpperCase()), pageable);

        if (category != null)
            return recordRepo.findByCategory(category, pageable);

        if (start != null && end != null)
            return recordRepo.findByDateBetween(start, end, pageable);

        return recordRepo.findAll(pageable);
    }

    public Record update(Long id, RecordDTO dto) {
        Record r = recordRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));

        r.setAmount(dto.getAmount());
        r.setType(dto.getType());
        r.setCategory(dto.getCategory());
        r.setDate(dto.getDate());
        r.setNote(dto.getNote());

        return recordRepo.save(r);
    }

    public void delete(Long id) {
        if (!recordRepo.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found");

        recordRepo.deleteById(id);
    }
}