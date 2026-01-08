package emp2;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CretaeAccount extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try (Connection con = DBUtil.getConnection()) {

            // 1️⃣ Check if email already exists
            PreparedStatement check =
                con.prepareStatement("SELECT email FROM employee WHERE email=?");
            check.setString(1, req.getParameter("mail"));

            ResultSet rs = check.executeQuery();
            if (rs.next()) {
                // email already exists
                res.sendRedirect("error.html");
                return;
            }

            // 2️⃣ Correct INSERT (explicit columns + role)
            PreparedStatement ps =
                con.prepareStatement(
                    "INSERT INTO employee " +
                    "(eid, email, password, name, sal, phone, address, role) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)");

            ps.setInt(1, Integer.parseInt(req.getParameter("eid")));
            ps.setString(2, req.getParameter("mail"));
            ps.setString(3, req.getParameter("password"));
            ps.setString(4, req.getParameter("name"));
            ps.setDouble(5, Double.parseDouble(req.getParameter("sal")));
            ps.setLong(6, Long.parseLong(req.getParameter("ph_num")));
            ps.setString(7, req.getParameter("address"));
            ps.setString(8, "USER");   // role decided by backend

            ps.executeUpdate();

            // 3️⃣ Redirect after success (PRG pattern)
            res.sendRedirect("login.html");

        } catch (Exception e) {
            // IMPORTANT: keep this during development
            e.printStackTrace();
            res.sendRedirect("error.html");
        }
    }
}
