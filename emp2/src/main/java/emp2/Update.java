package emp2;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Update extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try (Connection con = DBUtil.getConnection()) {

            PreparedStatement ps =
                con.prepareStatement(
                    "UPDATE employee SET password=?, name=?, phone=?, address=? WHERE email=?");

            ps.setString(1, req.getParameter("password"));
            ps.setString(2, req.getParameter("name"));
            ps.setLong(3, Long.parseLong(req.getParameter("phone")));
            ps.setString(4, req.getParameter("address"));
            ps.setString(5, req.getParameter("email"));

            ps.executeUpdate();
            res.sendRedirect("details");

        } catch (Exception e) {
            res.sendRedirect("error.html");
        }
    }
}
