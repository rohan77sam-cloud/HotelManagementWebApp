package com.hotel.servlet;

import com.hotel.entity.UserEntity;
import com.hotel.util.HibernateUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;

@WebServlet("/register")

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserEntity user = new UserEntity();

        user.setUsername(username);
        user.setPassword(password);

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.save(user);

        tx.commit();

        session.close();

        res.sendRedirect("login.jsp");
    }
}