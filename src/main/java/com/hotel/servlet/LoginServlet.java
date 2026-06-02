package com.hotel.servlet;

import com.hotel.entity.UserEntity;
import com.hotel.util.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.io.IOException;

@WebServlet("/login")

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Session session =
                HibernateUtil
                        .getSessionFactory()
                        .openSession();

        Query<UserEntity> query =
                session.createQuery(
                        "from UserEntity where username=:u and password=:p",
                        UserEntity.class
                );

        query.setParameter("u", username);
        query.setParameter("p", password);

        UserEntity user = query.uniqueResult();

        if(user != null){

            HttpSession httpSession =
                    req.getSession();

            httpSession.setAttribute(
                    "username",
                    username
            );

            res.sendRedirect("profile.jsp");

        } else {

            res.sendRedirect(
                    "register.jsp"
            );
        }

        session.close();
    }
}