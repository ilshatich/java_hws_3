package ru.itis.shop.accounts.servlets;

import org.springframework.aop.support.annotation.AnnotationMethodMatcher;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.shop.accounts.service.AccountsService;
import ru.itis.shop.config.ApplicationConfig;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/accounts/email")
public class AccountsServlet extends HttpServlet {

    private AccountsService accountsService;

    @Override
    public void init() throws ServletException {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);

        this.accountsService = context.getBean(AccountsService.class);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        response.setContentType("text/html");

        List<String> emails = accountsService.getAllEmails();

        response.getWriter().println("<ul>");
        for (String email : emails){
            response.getWriter().println("<li>" + email + "</li>");
        }
        response.getWriter().println("</ul>");
    }
}
