package emp2;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Employee extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }

        String role = (String) session.getAttribute("role");
        String loggedInEmail = (String) session.getAttribute("email");

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        pw.println(
            "<html><head>"
          + "<title>Employee Details</title>"
          + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
          + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>"
          + "</head>"
          + "<body class='bg-light'>"

          + "<div class='container mt-5'>"
          + "<h3 class='mb-4'>Employee Details</h3>"

          + "<table class='table table-bordered table-hover align-middle'>"
          + "<tr>"
          + "<th>EID</th>"
          + "<th>Email</th>"
          + "<th>Name</th>"
          + "<th>Salary</th>"
          + "<th>Phone</th>"
          + "<th>Role</th>"
          + "<th>Actions</th>"
          + "</tr>"
        );

        try (Connection con = DBUtil.getConnection()) {

            ResultSet rs = con.createStatement()
                              .executeQuery("SELECT * FROM employee");

            while (rs.next()) {

                String rowEmail = rs.getString("email");

                pw.println(
                    "<tr>"
                  + "<td>" + rs.getInt("eid") + "</td>"
                  + "<td>" + rowEmail + "</td>"
                  + "<td>" + rs.getString("name") + "</td>"
                  + "<td>" + rs.getDouble("sal") + "</td>"
                  + "<td>" + rs.getLong("phone") + "</td>"
                  + "<td>"
                  + (rs.getString("role").equals("ADMIN")
                        ? "<span class='badge bg-danger'>ADMIN</span>"
                        : "<span class='badge bg-primary'>USER</span>")
                  + "</td>"
                  + "<td>"
                );

                /* ========= EDIT RULE =========
                   ADMIN → can edit anyone
                   USER  → can edit ONLY own record
                */
                if ("ADMIN".equals(role) || loggedInEmail.equals(rowEmail)) {
                    pw.println(
                        "<a href='edit?email=" + rowEmail +
                        "' class='btn btn-sm btn-outline-primary me-2'>Edit</a>"
                    );
                }

                /* ========= DELETE RULE =========
                   ONLY ADMIN
                */
                if ("ADMIN".equals(role)) {
                    pw.println(
                        "<a href='delete?email=" + rowEmail +
                        "' onclick=\"return confirm('Delete this employee?')\" "
                      + "class='btn btn-sm btn-outline-danger'>Delete</a>"
                    );
                }

                pw.println("</td></tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("error.html");
        }

        pw.println("</table></div></body></html>");
    }
}
