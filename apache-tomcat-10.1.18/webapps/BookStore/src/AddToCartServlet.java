import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

public class AddToCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String book = request.getParameter("book");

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

        cart.add(book);

        session.setAttribute("cart", cart);

        response.sendRedirect("index.jsp");
    }
}