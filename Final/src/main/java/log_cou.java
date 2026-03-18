import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login-c.jsp")
public class login_cou extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        try {
            PrintWriter out = response.getWriter();
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Medzone", "root", "nil143sen");
            String e = request.getParameter("email");
            String p = request.getParameter("pass");

            // Update your query to include the 'id'
            PreparedStatement ps = con.prepareStatement("select id, Email from coustomer where Email=? and Password=?");
            ps.setString(1, e);
            ps.setString(2, p);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Retrieve the 'id' from the result set
                int customerId = rs.getInt("id");

                // Print the 'id' in the response
                out.print("Login successful! Customer ID: " + customerId);

                /* RequestDispatcher rd=request.getRequestDispatcher("landing.html");
                rd.forward(request, response); */

            } else {
                out.println("Login failed!!");
                out.println("<a href=log_sell.html>Try Again!!</a>");
            }

        } catch (ClassNotFoundException | SQLException | IOException e) {
            e.printStackTrace();
        }
    }
}
