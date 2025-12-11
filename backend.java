import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(urlPatterns = {"/signup", "/login"})
public class Backend extends HttpServlet {

    private Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/easylearn",
            "root",
            "password"
        );
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String path = req.getServletPath();

        try (Connection con = connect()) {

            if (path.equals("/signup")) {

                String email = req.getParameter("email");
                String pass = req.getParameter("password");

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(email, password) VALUES(?, ?)"
                );
                ps.setString(1, email);
                ps.setString(2, pass);

                ps.executeUpdate();

                out.println("<h3>Signup successful!</h3>");
            }

            else if (path.equals("/login")) {

                String email = req.getParameter("email");
                String pass = req.getParameter("password");

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users WHERE email=? AND password=?"
                );
                ps.setString(1, email);
                ps.setString(2, pass);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    out.println("<h3>Login Successful</h3>");
                } else {
                    out.println("<h3>Account doesn't exist</h3>");
                }
            }

        } catch (Exception e) {
            out.println("Error: " + e);
        }
    }
}
