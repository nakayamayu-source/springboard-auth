package com.example.demo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoderTest {
    public static void main(String[] args) {
        String rawPassword = "test1234"; // 設定したいパスワード
        String encoded = new BCryptPasswordEncoder().encode(rawPassword);
        System.out.println("ハッシュ化されたパスワード:");
        System.out.println(encoded);
    }
}
