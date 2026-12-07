# Yash Sonawane Portfolio

An existing portfolio served by Spring Boot with a plain HTML/CSS/JavaScript frontend. Contact is handled manually through email and social links; there is no contact form or email-sending backend.

## Project structure

```text
src/main/java/in/yashsonawane/portfolio/
  PortfolioApplication.java       Spring Boot entry point
  controller/ResumeServlet.java   Generated resume download
src/main/resources/
  application.properties          Local server settings
src/main/webapp/
  assets/css/                     Portfolio and contact styling
  assets/js/                      Navigation, typing, and scroll effects
  assets/image/                   Profile photo
  index.html                      Portfolio page
  resume.pdf                      Downloadable resume
pom.xml                           Spring Boot Maven build
```

## Requirements

- JDK 17 or newer
- Maven 3.9 or newer

## Run

Stop any static preview already using port 4173, then start the application from the project root:

```powershell
mvn spring-boot:run
```

Open `http://localhost:4173/`. Run unit tests with:

```powershell
mvn test
```

The email address and Email Me button use `mailto:yashsonawane13032006@gmail.com`, opening the visitor's configured email application. LinkedIn and GitHub open in new tabs. No contact API, SMTP credentials, or automatic email delivery are used.

## Deploy on Netlify

Live site: https://yashportfully.netlify.app

This portfolio is hosted as a static site; `netlify.toml` publishes `src/main/webapp` without a build command. The first production deploy was made from the Netlify CLI. Deploy later changes from the project root with:

```powershell
npx netlify-cli deploy --prod --dir src/main/webapp
```

To enable automatic deploys on GitHub pushes, connect this Netlify project to `Yashsonawane8446/yashportfully` from the Netlify project settings.

The resume is included as `src/main/webapp/resume.pdf`, so the download works on static hosting. The Java servlet remains available when running the Spring Boot application locally, but Netlify serves the static site and does not run the Java backend.