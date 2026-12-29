package filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebFilter({
    "/admin-dashboard.html",
    "/AdminServlet",
    "/ManageUsersServlet",
    "/ManageFilesServlet"
})
public class AdminFilter extends HttpFilter implements Filter {

    private static final long serialVersionUID = 1L;

    @Override
    public void init(FilterConfig filterConfig)
            throws ServletException {
        super.init(filterConfig);
    }

    @Override
    protected void doFilter(HttpServletRequest request,
                            HttpServletResponse response,
                            FilterChain chain)
            throws IOException, ServletException {

        HttpSession session = request.getSession(false);

        if (session == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        User user = (User) session.getAttribute("user");

        if (user == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        if ("admin".equalsIgnoreCase(user.getRole())) {

            chain.doFilter(request, response);

        } else {

            response.sendRedirect(
                request.getContextPath() + "/access-denied.html"
            );
        }
    }

    @Override
    public void destroy() {
    }
}