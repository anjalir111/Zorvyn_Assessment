package com.zorvyn.finance_backend.controller;

import com.zorvyn.finance_backend.dto.UserDTO;
import com.zorvyn.finance_backend.model.User;
import com.zorvyn.finance_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public User create(@Valid @RequestBody UserDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody UserDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}/status")
    public User changeStatus(@PathVariable Long id, @RequestParam Boolean active) {
        return service.changeStatus(id, active);
    }
}