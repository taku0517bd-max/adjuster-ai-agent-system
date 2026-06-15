package filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        String contextPath = httpRequest.getContextPath();
        String requestUri = httpRequest.getRequestURI();

        // 戻るボタンで保護画面が表示されないようにする
        httpResponse.setHeader(
                "Cache-Control",
                "no-cache, no-store, must-revalidate"
        );
        httpResponse.setHeader("Pragma", "no-cache");
        httpResponse.setDateHeader("Expires", 0);

        // ログイン画面など、未ログインでも利用できるURL
        boolean publicPage =
                requestUri.equals(contextPath + "/login")
                || requestUri.equals(contextPath + "/logout")
                || requestUri.endsWith("/login.jsp")
                || requestUri.contains("/css/")
                || requestUri.contains("/images/")
                || requestUri.contains("/js/")
                || requestUri.equals(contextPath + "/favicon.ico");

        HttpSession session =
                httpRequest.getSession(false);

        boolean loggedIn =
                session != null
                && session.getAttribute("loginUser") != null;

        if (loggedIn || publicPage) {
            chain.doFilter(request, response);
        } else {
            httpResponse.sendRedirect(
                    contextPath + "/login"
            );
        }
    }
}