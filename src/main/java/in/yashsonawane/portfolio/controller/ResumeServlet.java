package in.yashsonawane.portfolio.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.InputStream;

@WebServlet("/resume.pdf")
public class ResumeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=Yash-Sonawane-Resume.pdf");
        response.setHeader("Cache-Control", "public, max-age=3600");

        ClassPathResource resume = new ClassPathResource("static/resume.pdf");
        if (!resume.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try (InputStream input = resume.getInputStream()) {
            input.transferTo(response.getOutputStream());
        }
    }
}