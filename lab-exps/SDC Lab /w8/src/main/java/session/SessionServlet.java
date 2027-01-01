package session;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/history")
public class SessionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        Cookie[] cookies = req.getCookies();
        String last = "None";

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("last")) {
                    last = c.getValue();
                }
            }
        }

        HttpSession session = req.getSession();
        String history = (String) session.getAttribute("history");

        if (history == null)
            history = "No transactions yet";

        out.println("<h1>Shopping Session Tracking</h1>");
        out.println("<h3>Last transaction (Cookie): " + last + "</h3>");
        out.println("<h3>Session History: " + history + "</h3>");

        out.println("<form action='history' method='post' style='display:inline;'>");
        out.println("<input type='hidden' name='item' value='Book'>");
        out.println("<button type='submit'>Buy Book</button>");
        out.println("</form><br><br>");

        out.println("<form action='history' method='post' style='display:inline;'>");
        out.println("<input type='hidden' name='item' value='Pen'>");
        out.println("<button type='submit'>Buy Pen</button>");
        out.println("</form><br><br>");

        out.println("<form action='history' method='post' style='display:inline;'>");
        out.println("<input type='hidden' name='item' value='Bag'>");
        out.println("<button type='submit'>Buy Bag</button>");
        out.println("</form>");
    }

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws IOException {

        String item = req.getParameter("item");

        if (item != null) {
            Cookie c = new Cookie("last", item);
            c.setMaxAge(60 * 60);
            res.addCookie(c);

            HttpSession session = req.getSession();
            String history = (String) session.getAttribute("history");

            if (history == null || history.equals("No transactions yet")) {
                history = "";
            }

            history = history + item + " ";
            session.setAttribute("history", history);
        }

        res.sendRedirect("history");
    }
}
