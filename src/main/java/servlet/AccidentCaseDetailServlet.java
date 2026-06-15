package servlet;

import java.io.IOException;

import dao.AccidentCaseDAO;
import model.AccidentCase;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/accident-cases/detail")
public class AccidentCaseDetailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            AccidentCaseDAO dao = new AccidentCaseDAO();
            AccidentCase accidentCase = dao.findById(id);

            request.setAttribute("accidentCase", accidentCase);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/WEB-INF/jsp/accident-case-detail.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}