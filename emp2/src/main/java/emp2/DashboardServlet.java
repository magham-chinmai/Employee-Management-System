package emp2;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.*;
import javax.servlet.http.*;

public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }

        String email = (String) session.getAttribute("email");
        String role = (String) session.getAttribute("role");

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        /* ================= HTML HEAD ================= */
        pw.println(
            "<!DOCTYPE html>"
          + "<html>"
          + "<head>"
          + "<title>Dashboard</title>"
          + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
          + "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>"
          + "<style>"
          + "body{padding-top:70px;background:#f8f9fa;}"
          + ".navbar{box-shadow:0 2px 8px rgba(0,0,0,0.2);}"
          + "</style>"
          + "</head>"
          + "<body>"
        );

        /* ================= FIXED NAVBAR ================= */
        pw.println(
            "<nav class='navbar navbar-expand-lg navbar-dark bg-dark fixed-top px-4'>"
          + "<a class='navbar-brand fw-bold' href='dashboard'>Emp System</a>"

          + "<div class='ms-auto text-white'>"
          + "Welcome, <strong>" + email + "</strong> "

          + ("ADMIN".equals(role)
                ? "<span class='badge bg-danger ms-2'>ADMIN</span>"
                : "<span class='badge bg-primary ms-2'>USER</span>")

          + "<a href='logout' class='btn btn-danger btn-sm ms-3'>Logout</a>"
          + "</div>"
          + "</nav>"
        );

        /* ================= MAIN CONTENT ================= */
        pw.println("<div class='container mt-4'>");

        pw.println(
            "<div class='mb-4'>"
          + "<h3 class='fw-bold'>Dashboard</h3>"
          + "<p class='text-muted'>Manage your account and employee information</p>"
          + "</div>"
        );

        /* ================= DASHBOARD CARDS ================= */
        pw.println("<div class='row g-4'>");

        // Card 1 - View Employees
        pw.println(
            "<div class='col-md-4'>"
          + "<div class='card shadow-sm h-100'>"
          + "<div class='card-body text-center'>"
          + "<h5 class='card-title'>Employee Details</h5>"
          + "<p class='card-text text-muted'>View and edit employee records</p>"
          + "<a href='details' class='btn btn-primary'>View Employees</a>"
          + "</div></div></div>"
        );

        // Card 2 - Role based
        if ("ADMIN".equals(role)) {
            pw.println(
                "<div class='col-md-4'>"
              + "<div class='card shadow-sm h-100 border-danger'>"
              + "<div class='card-body text-center'>"
              + "<h5 class='card-title text-danger'>Admin Panel</h5>"
              + "<p class='card-text text-muted'>You have admin privileges</p>"
              + "<span class='badge bg-danger'>ADMIN ACCESS</span>"
              + "</div></div></div>"
            );
        } else {
            pw.println(
                "<div class='col-md-4'>"
              + "<div class='card shadow-sm h-100 border-primary'>"
              + "<div class='card-body text-center'>"
              + "<h5 class='card-title text-primary'>User Profile</h5>"
              + "<p class='card-text text-muted'>You can update your profile</p>"
              + "<span class='badge bg-primary'>USER ACCESS</span>"
              + "</div></div></div>"
            );
        }

        // Card 3 - Logout
        pw.println(
            "<div class='col-md-4'>"
          + "<div class='card shadow-sm h-100'>"
          + "<div class='card-body text-center'>"
          + "<h5 class='card-title'>Logout</h5>"
          + "<p class='card-text text-muted'>End your current session</p>"
          + "<a href='logout' class='btn btn-outline-danger'>Logout</a>"
          + "</div></div></div>"
        );

        pw.println("</div>"); // row

        /* ================= FOOTER ================= */
        pw.println(
            "<footer class='text-center mt-5 text-muted'>"
          + "<hr>"
          + "<small>Employee Management System © 2025</small>"
          + "</footer>"
        );

        pw.println("</div>"); // container
        pw.println("</body></html>");
    }
}
