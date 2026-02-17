package Store.pck.myapp;

import com.dao.crus.ProductDAO;
import modelStore.pck.myapp.Product;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/StoreServlet")
public class StoreServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Product p = new Product();
        p.nombre = request.getParameter("nombre");
        p.precio = request.getParameter("precio");
        p.stock = request.getParameter("stock");

        ProductDAO dao = new ProductDAO();
        dao.insertar(p);

        response.sendRedirect("index.html");
    }
}