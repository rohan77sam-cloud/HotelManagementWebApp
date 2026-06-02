package com.hotel.servlet;

import com.hotel.entity.PaymentEntity;
import com.hotel.util.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.IOException;

@WebServlet("/payment")

public class PaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession httpSession =
                req.getSession();

        String username =
                (String) httpSession.getAttribute("username");

        double enteredAmount =
                Double.parseDouble(
                        req.getParameter("amount")
                );

        double actualAmount =
                (double) httpSession.getAttribute("totalAmount");

        if(enteredAmount == actualAmount){

            Session session =
                    HibernateUtil
                            .getSessionFactory()
                            .openSession();

            Transaction tx =
                    session.beginTransaction();

            PaymentEntity payment =
                    new PaymentEntity();

            payment.setUsername(username);

            payment.setTotalAmount(actualAmount);

            session.save(payment);

            tx.commit();

            session.close();

            res.sendRedirect("thanks.jsp");

        } else {

            res.getWriter().println(

                    "<h1>Invalid Payment Amount</h1>"

            );
        }
    }
}