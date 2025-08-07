package servlet;

import java.io.IOException;

import dao.CustomerDAO;
import dao.UserDAO;
import dto.Customer;
import dto.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
    /**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            UserDAO userDAO = new UserDAO();
            User user = userDAO.validateUser(email, password);

            if (user != null) {
                HttpSession session = req.getSession();
                session.setAttribute("role", user);
                System.out.println("Login role: " + user.getRole());

                if ("admin".equalsIgnoreCase(user.getRole())) {
                	System.out.println("Redirecting to adminDashboard.jsp");
                    res.sendRedirect("adminDashboard.jsp");
                } else {
                    CustomerDAO customerDAO = new CustomerDAO();
                    Customer customer = customerDAO.getCustomerByUserId(user.getUserId());
                    session.setAttribute("customer", customer);
                    res.sendRedirect("customerDashboard.jsp");
                }
            } else {
                req.setAttribute("error", "Invalid credentials!");
                req.getRequestDispatcher("login.jsp").forward(req, res);
            }
        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("error.jsp");
            res.getWriter().println("login failed. Please try again.");
        }
    }
}
