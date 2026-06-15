package servlet;

import java.io.IOException;

import dao.AccidentCaseDAO;
import model.AccidentCase;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/accident-cases/analyze")
public class AccidentCaseAnalyzeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            AccidentCaseDAO dao = new AccidentCaseDAO();
            AccidentCase accidentCase = dao.findById(id);

            if (accidentCase == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            String accidentSituation =
                    accidentCase.getAccidentSituation() != null
                            ? accidentCase.getAccidentSituation() : "";

            String damageSummary =
                    accidentCase.getDamageSummary() != null
                            ? accidentCase.getDamageSummary() : "";

            String analysisText = accidentSituation + " " + damageSummary;

            String damageLevel;
            String repairPolicy;
            String estimateBasis;

            if (containsAny(analysisText,
                    "大破", "走行不能", "フレーム", "エンジン",
                    "エアバッグ", "横転")) {

                damageLevel = "重度";
                repairPolicy =
                        "車体骨格および主要機関を点検し、損傷部品の交換を検討";
                estimateBasis =
                        "主要部品の交換費用、板金塗装費、工賃を基に算出";

            } else if (containsAny(analysisText,
                    "バンパー", "フェンダー", "ドア", "ガラス",
                    "サスペンション", "ショック", "タイヤ")) {

                damageLevel = "中度";

                if (containsAny(analysisText, "サスペンション", "ショック")) {
                    repairPolicy =
                            "サスペンション周辺部品を点検し、損傷部品を交換";
                    estimateBasis =
                            "部品代、交換工賃、アライメント調整費を基に算出";

                } else if (analysisText.contains("ガラス")) {
                    repairPolicy =
                            "損傷したガラスを交換し、必要に応じてカメラ調整を実施";
                    estimateBasis =
                            "ガラス部品代、交換工賃、調整費を基に算出";

                } else {
                    repairPolicy =
                            "損傷部分を点検し、板金修理または部品交換を実施";
                    estimateBasis =
                            "部品代、板金塗装費、交換工賃を基に算出";
                }

            } else {
                damageLevel = "軽度";
                repairPolicy =
                        "外観および周辺部品を点検し、必要箇所を補修";
                estimateBasis =
                        "補修作業時間、塗装費、一般工賃を基に算出";
            }

            accidentCase.setDamageLevel(damageLevel);
            accidentCase.setRepairPolicy(repairPolicy);
            accidentCase.setEstimateBasis(estimateBasis);
            
            String aiJudgment =
                    "損傷レベル：" + damageLevel + "\n"
                    + "推奨修理方針：" + repairPolicy + "\n"
                    + "概算根拠：" + estimateBasis;

            accidentCase.setAiJudgment(aiJudgment);

            dao.update(accidentCase);

            response.sendRedirect(
                    request.getContextPath()
                    + "/accident-cases/detail?id=" + id);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}