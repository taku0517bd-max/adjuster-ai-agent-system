package servlet;

import java.io.IOException;

import dao.AccidentCaseDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/accident-cases/delete")
public class AccidentCaseDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            AccidentCaseDAO dao = new AccidentCaseDAO();
            dao.delete(id);

            response.sendRedirect(request.getContextPath() + "/accident-cases");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}