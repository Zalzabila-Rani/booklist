package com.booklist.service;

import com.booklist.dto.RegisterDto;
import com.booklist.entity.User;

public interface UserService {
    void register(RegisterDto dto);
    boolean existsByUsername(String username);
    User findByUsername(String username);
}
