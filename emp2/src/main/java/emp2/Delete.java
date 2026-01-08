package emp2;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Delete extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || !"ADMIN".equals(session.getAttribute("role"))) {
            res.sendRedirect("error.html");
            return;
        }

        try (Connection con = DBUtil.getConnection()) {

            PreparedStatement ps =
                con.prepareStatement("DELETE FROM employee WHERE email=?");

            ps.setString(1, req.getParameter("email"));
            ps.executeUpdate();

            res.sendRedirect("details");

        } catch (Exception e) {
            res.sendRedirect("error.html");
        }
    }
}
