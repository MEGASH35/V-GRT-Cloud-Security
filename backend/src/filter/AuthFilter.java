package filter;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter({
    "/client-dashboard.html",
    "/author-dashboard.html",
    "/admin-dashboard.html",
    "/upload.html",
    "/download.html",
    "/security-status.html",
    "/feedback.html",
    "/profile.html",
    "/UploadServlet",
    "/DownloadServlet",
    "/AuthorDashboard"
})
public class AuthFilter extends HttpFilter {

    private static final long serialVersionUID = 1L;

   @Override
protected void doFilter(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain chain)
        throws IOException, ServletException {

    HttpSession session =
            request.getSession(false);

    System.out.println("REQUEST URI = "
            + request.getRequestURI());

    System.out.println("SESSION = "
            + session);

    if (session == null) {

        System.out.println("SESSION IS NULL");

        response.sendRedirect(
                request.getContextPath()
                + "/login.html");

        return;
    }

    Object user =
            session.getAttribute("user");

    System.out.println("USER = " + user);

    if (user == null) {

        System.out.println(
                "USER ATTRIBUTE IS NULL");

        response.sendRedirect(
                request.getContextPath()
                + "/login.html");

        return;
    }

    chain.doFilter(request, response);
}
}