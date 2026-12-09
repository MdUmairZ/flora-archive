package com.flowerspecies.controller.researcher;

import com.flowerspecies.dao.ResearcherDao;
import com.flowerspecies.model.Researcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    private final ResearcherDao researcherDao = new ResearcherDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("pageName", "login");
        request.getRequestDispatcher("/WEB-INF/views/app.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        try {
            Optional<Researcher> researcher = researcherDao.authenticate(email, password);
            if (researcher.isPresent()) {
                var session = request.getSession(true);
                request.changeSessionId();
                session.setAttribute("researcher", researcher.get());
                response.sendRedirect(request.getContextPath() + "/researcher/dashboard");
                return;
            }
            response.sendRedirect(request.getContextPath() + "/login?error=invalid");
        } catch (SQLException ex) {
            throw new ServletException("Unable to authenticate researcher", ex);
        }
    }
}
