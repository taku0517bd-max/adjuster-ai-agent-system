package servlet;

import java.io.IOException;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/WEB-INF/jsp/login.jsp");

        dispatcher.forward(request, response);
    }

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            UserDAO dao = new UserDAO();
            User user = dao.findByUsername(username);

            if (user != null
                    && PasswordUtil.verifyPassword(
                            password,
                            user.getPasswordHash())) {

                HttpSession session = request.getSession();
                session.setAttribute("loginUser", user);

                response.sendRedirect(
                        request.getContextPath() + "/accident-cases");

            } else {
                request.setAttribute(
                        "errorMessage",
                        "ユーザー名またはパスワードが正しくありません。");

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher(
                                "/WEB-INF/jsp/login.jsp");

                dispatcher.forward(request, response);
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}