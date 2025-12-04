package com.example.demo.validator;

import jakarta.servlet.http.HttpServletRequest;

public class UserValidator {

    public static boolean isUserIdNull(HttpServletRequest request) {
        return request.getSession().getAttribute("USER_ID") == null;
    }
}
