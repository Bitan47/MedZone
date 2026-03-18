import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/seller.jsp")
public class login_sel extends HttpServlet {
	 private static final long serialVersionUID = 1L;

	 
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
	    	try {
	    		PrintWriter out=response.getWriter();
	    		Class.forName("com.mysql.cj.jdbc.Driver");
	    	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Medzone","root","nil143sen");
	    	String e=request.getParameter("email");
	    	String p=request.getParameter("pass");
	    	
	    	PreparedStatement ps =con.prepareStatement("select id Email from seller where Email=? and Password=?");
	    	ps.setString(1,e);
	    	ps.setString(2,p);
	    	ResultSet rs= ps.executeQuery();
	    	if(rs.next()) {
	    		int customerId = rs.getInt("id");

                // Set the customer ID in the session
                HttpSession session = request.getSession(true);
                session.setAttribute("customerId", customerId);

                // Redirect to the profile page
                response.sendRedirect("Profile.jsp");

                // Perform additional insert into another table
                // insertIntoAnotherTable(con, customerId);
            } else {
                out.println("Login failed!!");
                out.println("<a href=landing.html>Try Again!!</a>");
            }

            // ... (existing code)


        } catch (ClassNotFoundException | SQLException | IOException e) {
            e.printStackTrace();
        } 
    }
}

