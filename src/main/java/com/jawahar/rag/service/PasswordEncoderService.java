package com.jawahar.rag.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordEncoderService {
    private PasswordEncoder passwordEncoder;
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    public void test() {
        bCryptPasswordEncoder.encode("abc123")
    }
}
