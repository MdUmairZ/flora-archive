package com.flowerspecies.util;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public final class ApiResponse {
    private ApiResponse() {
    }

    public static void writeJson(HttpServletResponse response, String json) throws IOException {
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType("application/json");
        try (PrintWriter writer = response.getWriter()) {
            writer.write(json);
        }
    }
}
