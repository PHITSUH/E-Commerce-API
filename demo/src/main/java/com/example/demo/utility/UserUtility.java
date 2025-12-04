package com.example.demo.utility;

import jakarta.servlet.http.HttpServletRequest;

public class UserUtility {

    public static Long getUserId(HttpServletRequest request) {
        return (Long) request.getSession().getAttribute("USER_ID");
    }
}
