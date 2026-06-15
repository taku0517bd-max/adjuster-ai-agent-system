package servlet;

import java.io.File;
import java.io.IOException;

import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.Part;
import java.sql.Date;

import dao.AccidentCaseDAO;
import model.AccidentCase;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/accident-cases/create")
@MultipartConfig
public class AccidentCaseCreateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/WEB-INF/jsp/accident-case-form.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            AccidentCase accidentCase = new AccidentCase();

            accidentCase.setCaseNo(request.getParameter("caseNo"));
            accidentCase.setCustomerName(request.getParameter("customerName"));
            accidentCase.setVehicleName(request.getParameter("vehicleName"));
            accidentCase.setVehicleNumber(request.getParameter("vehicleNumber"));

            String accidentDateStr = request.getParameter("accidentDate");
            if (accidentDateStr != null && !accidentDateStr.isEmpty()) {
                accidentCase.setAccidentDate(Date.valueOf(accidentDateStr));
            }

            accidentCase.setAccidentLocation(request.getParameter("accidentLocation"));
            accidentCase.setAccidentSituation(request.getParameter("accidentSituation"));
            accidentCase.setDamageSummary(request.getParameter("damageSummary"));
            accidentCase.setDamageLevel(request.getParameter("damageLevel"));
            accidentCase.setRepairPolicy(request.getParameter("repairPolicy"));
            accidentCase.setEstimateBasis(request.getParameter("estimateBasis"));
            
            accidentCase.setInitialJudgment(
                    request.getParameter("initialJudgment")
            );

            accidentCase.setAiJudgment(null);
            accidentCase.setFinalJudgment(null);

            String repairEstimateStr = request.getParameter("repairEstimate");
            if (repairEstimateStr != null && !repairEstimateStr.isEmpty()) {
                accidentCase.setRepairEstimate(Integer.parseInt(repairEstimateStr));
            }

            accidentCase.setStatus(request.getParameter("status"));
            
            Part imagePart = request.getPart("imageFile");

            if (imagePart != null && imagePart.getSize() > 0) {
                String fileName = System.currentTimeMillis() + "_" + imagePart.getSubmittedFileName();

                String uploadPath = getServletContext().getRealPath("/uploads");

                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                imagePart.write(uploadPath + File.separator + fileName);

                accidentCase.setImagePath(fileName);
            }

            AccidentCaseDAO dao = new AccidentCaseDAO();
            dao.insert(accidentCase);

            response.sendRedirect(request.getContextPath() + "/accident-cases");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}