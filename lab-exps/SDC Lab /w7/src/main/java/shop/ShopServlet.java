package shop;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/shop")
public class ShopServlet extends HttpServlet {
    String url = "jdbc:mysql://localhost:3306/college";
    String user = "root";
    String pass = "dlab";

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<h1>Shopping Cart</h1>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            out.println("<p>Driver missing error: " + e.getMessage() + "</p>");
            return;
        }

        try (Connection con =
             DriverManager.getConnection(url, user, pass)) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            out.println("<h2>Products</h2>");

            while (rs.next()) {
                out.println("<p>" + rs.getString("name") +
                    " - $" + rs.getBigDecimal("price") +
                    " <form action='shop' method='post'>" +
                    "<input type='hidden' name='id' value='" +
                    rs.getInt("id") + "'>" +
                    "<button type='submit'>Add to Cart</button>" +
                    "</form></p>");
            }

            out.println("<h2>Your Cart</h2>");

            rs = st.executeQuery(
                "SELECT products.name, products.price, cart.quantity " +
                "FROM cart JOIN products " +
                "ON cart.product_id = products.id");

            while (rs.next()) {
                out.println("<p>" + rs.getString("name") +
                    " - $" + rs.getBigDecimal("price") +
                    " x " + rs.getInt("quantity") + "</p>");
            }

        } catch (Exception e) {
            out.println("<p>Database error: " + e.getMessage() + "</p>");
        }
    }

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IOException(e);
        }

        try (Connection con =
             DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO cart(product_id, quantity) VALUES (?, 1)")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new IOException(e);
        }

        res.sendRedirect("shop");
    }
}
