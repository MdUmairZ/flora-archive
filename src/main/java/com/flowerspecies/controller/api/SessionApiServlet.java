package com.flowerspecies.controller.api;

import com.flowerspecies.model.Researcher;
import com.flowerspecies.util.ApiJson;
import com.flowerspecies.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(urlPatterns = {"/api/session"})
public class SessionApiServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Researcher researcher = request.getSession(false) == null
                ? null
                : (Researcher) request.getSession(false).getAttribute("researcher");
        if (researcher == null) {
            ApiResponse.writeJson(response, "{\"authenticated\":false}");
            return;
        }
        ApiResponse.writeJson(response, "{\"authenticated\":true,\"researcher\":" + ApiJson.researcher(researcher) + "}");
    }
}
