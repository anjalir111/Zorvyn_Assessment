package com.zorvyn.finance_backend.service;

import com.zorvyn.finance_backend.dto.UserDTO;
import com.zorvyn.finance_backend.model.User;
import com.zorvyn.finance_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public User create(UserDTO dto) {
        User u = User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .role(dto.getRole())
                .active(true)
                .build();
        return repo.save(u);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User update(Long id, UserDTO dto) {
        User u = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        u.setName(dto.getName());
        u.setRole(dto.getRole());
        return repo.save(u);
    }

    public User changeStatus(Long id, Boolean active) {
        User u = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        u.setActive(active);
        return repo.save(u);
    }
}