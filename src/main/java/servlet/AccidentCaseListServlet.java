package servlet;

import java.io.IOException;
import java.util.List;

import dao.AccidentCaseDAO;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.AccidentCase;

@WebServlet("/accident-cases")
public class AccidentCaseListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
        	AccidentCaseDAO dao = new AccidentCaseDAO();

        	String keyword = request.getParameter("keyword");
        	String status = request.getParameter("status");

        	List<AccidentCase> accidentCaseList;

        	boolean hasKeyword =
        	        keyword != null && !keyword.trim().isEmpty();

        	boolean hasStatus =
        	        status != null && !status.trim().isEmpty();

        	if (hasKeyword || hasStatus) {
        	    accidentCaseList = dao.search(keyword, status);
        	} else {
        	    accidentCaseList = dao.findAll();
        	}

        	request.setAttribute("keyword", keyword);
        	request.setAttribute("selectedStatus", status);
        	request.setAttribute("accidentCaseList", accidentCaseList);


            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/WEB-INF/jsp/accident-case-list.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}