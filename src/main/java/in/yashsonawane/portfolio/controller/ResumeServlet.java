package in.yashsonawane.portfolio.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;

@WebServlet("/resume.pdf")
public class ResumeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=Yash-Sonawane-Resume.pdf");
        response.setHeader("Cache-Control", "no-store");

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);
            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                float y = 750;
                y = writeLine(content, "YASH YOGESH SONAWANE", 17, true, y, 23);
                y = writeLine(content, "Java Full Stack Developer | Pune, Maharashtra, India", 10, false, y, 17);
                y = writeLine(content, "yashsonawane1008@gmail.com | +91 8446146051", 10, false, y, 14);
                y = writeLine(content, "github.com/Yashsonawane8446 | linkedin.com/in/yash-sonawane-a74b95346", 9, false, y, 26);
                y = writeLine(content, "PROFILE", 11, true, y, 17);
                y = writeLine(content, "Aspiring Java Full Stack Developer with knowledge of Core Java, JDBC, MySQL, PostgreSQL,", 9, false, y, 13);
                y = writeLine(content, "HTML, CSS, and JavaScript. Experienced developing database-driven applications and CRUD", 9, false, y, 13);
                y = writeLine(content, "operations using Java and PostgreSQL. Interested in software development and problem-solving.", 9, false, y, 22);
                y = writeLine(content, "TECHNICAL SKILLS", 11, true, y, 17);
                y = writeLine(content, "Programming: Java, JavaScript, C, C++", 9, false, y, 13);
                y = writeLine(content, "Frontend: HTML, CSS | Backend: JDBC, Servlets, JSP", 9, false, y, 13);
                y = writeLine(content, "Databases: MySQL, PostgreSQL | Tools: Eclipse, VS Code, Maven, Git, GitHub", 9, false, y, 13);
                y = writeLine(content, "Core Java: OOP, Arrays, Strings, Collections, Exception Handling, Framework Fundamentals", 9, false, y, 22);
                y = writeLine(content, "PROJECTS", 11, true, y, 17);
                y = writeLine(content, "Spaceship Management System | Java, JDBC, PostgreSQL, Maven", 9, true, y, 13);
                y = writeLine(content, "Built a console-based CRUD application for spaceship records. Connected Java to PostgreSQL", 9, false, y, 13);
                y = writeLine(content, "with JDBC; applied OOP principles and exception handling; managed dependencies with Maven.", 9, false, y, 18);
                y = writeLine(content, "Advanced Vehicle Surveillance System (ALPR) | YOLOv8, Deep SORT, OCR", 9, true, y, 13);
                y = writeLine(content, "Developed a real-time license plate recognition system with vehicle and plate detection,", 9, false, y, 13);
                y = writeLine(content, "object tracking, and OCR in a modular Intelligent Transportation Systems solution.", 9, false, y, 22);
                y = writeLine(content, "EXPERIENCE", 11, true, y, 17);
                y = writeLine(content, "Full Stack Java Intern | Technorbit Infosystems | June 2024 - September 2024", 9, true, y, 13);
                y = writeLine(content, "Learned Java, JDBC, JSP, OOP, dynamic web application development, database integration,", 9, false, y, 13);
                y = writeLine(content, "and web architecture through practical development work.", 9, false, y, 17);
                y = writeLine(content, "Java Full Stack Development Trainee | QSpiders, Pune Deccan | Six-month training - Present", 9, true, y, 13);
                y = writeLine(content, "Learning Core and Advanced Java, JDBC, Servlets, SQL, MySQL, PostgreSQL, Git, and GitHub.", 9, false, y, 22);
                y = writeLine(content, "EDUCATION", 11, true, y, 17);
                y = writeLine(content, "B.E. Computer Engineering | Sir Visvesvaraya Institute of Technology, Nashik | 2022-2026 | SGPA 7.00", 8, false, y, 13);
                y = writeLine(content, "HSC | Sant Bahinabai Kanya Prashala, Shivoor | 2021-2022 | 81%", 8, false, y, 13);
                y = writeLine(content, "SSC | 2018-2019 | 73.60%", 8, false, y, 22);
                y = writeLine(content, "CERTIFICATIONS", 11, true, y, 17);
                y = writeLine(content, "Techno-Orbit Internship | HackerRank SQL Certificate | CodeHub India Internship Certificate", 8, false, y, 12);
                y = writeLine(content, "C++ Training - Spoken Tutorial Project, IIT Bombay | Udemy Public Speaking Certification", 8, false, y, 12);
                y = writeLine(content, "Course on Computer Concepts (CCC) | GCC-TBC English | GCC-TBC Marathi", 8, false, y, 12);
                writeLine(content, "Web Development - Road To Code", 8, false, y, 12);
            }
            document.save(response.getOutputStream());
        }
    }

    private float writeLine(PDPageContentStream content, String text, float size, boolean bold,
                            float y, float spacing) throws IOException {
        PDType1Font font = new PDType1Font(bold
                ? Standard14Fonts.FontName.HELVETICA_BOLD
                : Standard14Fonts.FontName.HELVETICA);
        content.beginText();
        content.setFont(font, size);
        content.newLineAtOffset(48, y);
        content.showText(text);
        content.endText();
        return y - spacing;
    }
}