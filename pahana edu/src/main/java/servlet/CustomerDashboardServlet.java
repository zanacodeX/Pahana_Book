package servlet;

import java.io.IOException;

import dao.CustomerDAO;
import dto.Customer;
import dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/customerDashboard")
public class CustomerDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        try {
            CustomerDAO dao = new CustomerDAO();
            Customer customer = dao.getCustomerByUserId(user.getUserId());

            if (customer != null) {
                request.setAttribute("customer", customer);
                request.getRequestDispatcher("customerDashboard.jsp").forward(request, response);
            } else {
                response.getWriter().write("No customer data found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("Error loading customer data.");
        }
    }
}
