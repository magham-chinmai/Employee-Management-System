package emp2;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Edit extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }

        String role = (String) session.getAttribute("role");
        String loggedInEmail = (String) session.getAttribute("email");
        String requestedEmail = req.getParameter("email");

        /* ========= SECURITY CHECK =========
           USER cannot edit others
        */
        if ("USER".equals(role) && !loggedInEmail.equals(requestedEmail)) {
            res.sendRedirect("error.html");
            return;
        }

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        try (Connection con = DBUtil.getConnection()) {

            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM employee WHERE email=?");
            ps.setString(1, requestedEmail);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                res.sendRedirect("error.html");
                return;
            }

            pw.println(
                "<html><head>"
              + "<title>Edit Employee</title>"
              + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
              + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>"
              + "</head>"
              + "<body class='bg-light'>"

              + "<div class='container mt-5'>"
              + "<div class='card shadow'>"
              + "<div class='card-header bg-primary text-white'>Edit Details</div>"
              + "<div class='card-body'>"

              + "<form action='update'>"
              + "<input type='hidden' name='email' value='" + requestedEmail + "'>"

              + "<label>Password</label>"
              + "<input class='form-control mb-3' name='password' value='" + rs.getString("password") + "'>"

              + "<label>Name</label>"
              + "<input class='form-control mb-3' name='name' value='" + rs.getString("name") + "'>"

              + "<label>Phone</label>"
              + "<input class='form-control mb-3' name='phone' value='" + rs.getLong("phone") + "'>"

              + "<label>Address</label>"
              + "<input class='form-control mb-3' name='address' value='" + rs.getString("address") + "'>"

              + "<button class='btn btn-success'>Update</button> "
              + "<a href='details' class='btn btn-secondary ms-2'>Cancel</a>"

              + "</form></div></div></div></body></html>"
            );

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("error.html");
        }
    }
}
