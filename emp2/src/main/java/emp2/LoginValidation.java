package emp2;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginValidation extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String pwd = req.getParameter("pwd");

        try (Connection con = DBUtil.getConnection()) {

            PreparedStatement ps =
                con.prepareStatement(
                    "SELECT email, role FROM employee WHERE email=? AND password=?");

            ps.setString(1, email);
            ps.setString(2, pwd);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                HttpSession session = req.getSession();
                session.setAttribute("email", rs.getString("email"));
                session.setAttribute("role", rs.getString("role"));

                res.sendRedirect("dashboard");
            } else {
                res.sendRedirect("error.html");
            }

        } catch (Exception e) {
            res.sendRedirect("error.html");
        }
    }
}
