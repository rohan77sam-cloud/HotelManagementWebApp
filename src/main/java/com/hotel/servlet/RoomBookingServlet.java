package com.hotel.servlet;

import com.hotel.entity.RoomEntity;
import com.hotel.util.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.io.IOException;

@WebServlet("/bookroom")

public class RoomBookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession httpSession =
                req.getSession();

        String username =
                (String) httpSession.getAttribute("username");

        String roomType =
                req.getParameter("roomType");

        double price =
                Double.parseDouble(
                        req.getParameter("price")
                );

        Session session =
                HibernateUtil
                        .getSessionFactory()
                        .openSession();

        Query<RoomEntity> query =
                session.createQuery(
                        "from RoomEntity where roomType=:r and status='Booked'",
                        RoomEntity.class
                );

        query.setParameter("r", roomType);

        RoomEntity existingRoom =
                query.uniqueResult();

        if(existingRoom != null){

            res.getWriter().println(
                    "<h1>Room Already Booked</h1>"
            );

        } else {

            Transaction tx =
                    session.beginTransaction();

            RoomEntity room =
                    new RoomEntity();

            room.setUsername(username);
            room.setRoomType(roomType);
            room.setPrice(price);
            room.setStatus("Booked");

            session.save(room);

            tx.commit();

            res.sendRedirect("orderfood.jsp");
        }

        session.close();
    }
}