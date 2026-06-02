package com.hotel.servlet;

import com.hotel.entity.FoodEntity;
import com.hotel.util.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;

@WebServlet("/foodorder")

public class FoodOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession httpSession =
                req.getSession();

        String username =
                (String) httpSession.getAttribute("username");

        String cuisine =
                req.getParameter("cuisine");

        String foodName =
                req.getParameter("foodName");

        double price =
                Double.parseDouble(
                        req.getParameter("price")
                );

        Session session =
                HibernateUtil
                        .getSessionFactory()
                        .openSession();

        Transaction tx =
                session.beginTransaction();

        FoodEntity food =
                new FoodEntity();

        food.setUsername(username);
        food.setCuisine(cuisine);
        food.setFoodName(foodName);
        food.setPrice(price);

        session.save(food);

        tx.commit();

        session.close();

        res.sendRedirect("orderfood.jsp");
    }
}