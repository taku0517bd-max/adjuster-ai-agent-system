package servlet;

import java.io.IOException;
import java.io.File;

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

@WebServlet("/accident-cases/edit")
@MultipartConfig
public class AccidentCaseEditServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            AccidentCaseDAO dao = new AccidentCaseDAO();
            AccidentCase accidentCase = dao.findById(id);

            request.setAttribute("accidentCase", accidentCase);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/WEB-INF/jsp/accident-case-edit.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
        	int id = Integer.parseInt(request.getParameter("id"));

        	AccidentCaseDAO dao = new AccidentCaseDAO();
        	AccidentCase existingCase = dao.findById(id);

        	AccidentCase accidentCase = new AccidentCase();
        	accidentCase.setId(id);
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

            accidentCase.setAiJudgment(
                    request.getParameter("aiJudgment")
            );

            accidentCase.setFinalJudgment(
                    request.getParameter("finalJudgment")
            );
            
            System.out.println("damageLevel = " + request.getParameter("damageLevel"));
            System.out.println("repairPolicy = " + request.getParameter("repairPolicy"));
            System.out.println("estimateBasis = " + request.getParameter("estimateBasis"));

            String repairEstimateStr = request.getParameter("repairEstimate");
            if (repairEstimateStr != null && !repairEstimateStr.isEmpty()) {
                accidentCase.setRepairEstimate(Integer.parseInt(repairEstimateStr));
            }

            accidentCase.setStatus(request.getParameter("status"));
            String imagePath = existingCase.getImagePath();

            Part imagePart = request.getPart("imageFile");

            if (imagePart != null && imagePart.getSize() > 0) {
                String fileName = System.currentTimeMillis() + "_" + imagePart.getSubmittedFileName();

                String uploadPath = getServletContext().getRealPath("/uploads");

                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }

                imagePart.write(uploadPath + File.separator + fileName);

                imagePath = fileName;
            }

            accidentCase.setImagePath(imagePath);

            dao.update(accidentCase);

            response.sendRedirect(request.getContextPath() + "/accident-cases");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}