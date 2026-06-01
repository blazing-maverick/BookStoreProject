import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

public class ViewCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Object obj = session.getAttribute("cart");

        List<String> cart = new ArrayList<>();

        if (obj instanceof List<?>) {

            for (Object item : (List<?>) obj) {

                if (item instanceof String) {
                    cart.add((String) item);
                }
            }
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<h2>Your Cart</h2>");

        if (!cart.isEmpty()) {

            for (String book : cart) {
                out.println(book + "<br>");
            }

        } else {

            out.println("Cart is empty");
        }
    }
}