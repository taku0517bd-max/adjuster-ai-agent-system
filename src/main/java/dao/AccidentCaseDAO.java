package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.AccidentCase;
import util.DBUtil;

public class AccidentCaseDAO {

    public List<AccidentCase> findAll() throws Exception {
        List<AccidentCase> list = new ArrayList<>();

        String sql = "SELECT * FROM accident_cases ORDER BY id DESC";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                AccidentCase accidentCase = new AccidentCase();

                accidentCase.setId(rs.getInt("id"));
                accidentCase.setCaseNo(rs.getString("case_no"));
                accidentCase.setCustomerName(rs.getString("customer_name"));
                accidentCase.setVehicleName(rs.getString("vehicle_name"));
                accidentCase.setVehicleNumber(rs.getString("vehicle_number"));
                accidentCase.setAccidentDate(rs.getDate("accident_date"));
                accidentCase.setAccidentLocation(rs.getString("accident_location"));
                accidentCase.setAccidentSituation(rs.getString("accident_situation"));
                accidentCase.setDamageSummary(rs.getString("damage_summary"));
                accidentCase.setRepairEstimate(rs.getInt("repair_estimate"));
                accidentCase.setStatus(rs.getString("status"));
                accidentCase.setImagePath(rs.getString("image_path"));
                accidentCase.setDamageLevel(rs.getString("damage_level"));
                accidentCase.setRepairPolicy(rs.getString("repair_policy"));
                accidentCase.setEstimateBasis(rs.getString("estimate_basis"));
                accidentCase.setCreatedAt(rs.getTimestamp("created_at"));
                accidentCase.setUpdatedAt(rs.getTimestamp("updated_at"));
                accidentCase.setInitialJudgment(rs.getString("initial_judgment"));
                accidentCase.setAiJudgment(rs.getString("ai_judgment"));
                accidentCase.setFinalJudgment(rs.getString("final_judgment"));
                
                list.add(accidentCase);
            }
        }

        return list;
    }

    public void insert(AccidentCase accidentCase) throws Exception {

    	String sql = "INSERT INTO accident_cases ("
    	        + "case_no, customer_name, vehicle_name, vehicle_number, "
    	        + "accident_date, accident_location, accident_situation, "
    	        + "damage_summary, repair_estimate, status, image_path, "
    	        + "damage_level, repair_policy, estimate_basis, "
    	        + "initial_judgment, ai_judgment, final_judgment"
    	        + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accidentCase.getCaseNo());
            ps.setString(2, accidentCase.getCustomerName());
            ps.setString(3, accidentCase.getVehicleName());
            ps.setString(4, accidentCase.getVehicleNumber());
            ps.setDate(5, accidentCase.getAccidentDate());
            ps.setString(6, accidentCase.getAccidentLocation());
            ps.setString(7, accidentCase.getAccidentSituation());
            ps.setString(8, accidentCase.getDamageSummary());
            ps.setInt(9, accidentCase.getRepairEstimate());
            ps.setString(10, accidentCase.getStatus());
            ps.setString(11, accidentCase.getImagePath());
            ps.setString(12, accidentCase.getDamageLevel());
            ps.setString(13, accidentCase.getRepairPolicy());
            ps.setString(14, accidentCase.getEstimateBasis());
            ps.setString(15, accidentCase.getInitialJudgment());
            ps.setString(16, accidentCase.getAiJudgment());
            ps.setString(17, accidentCase.getFinalJudgment());

            ps.executeUpdate();
        }
    }
    
    public AccidentCase findById(int id) throws Exception {

        String sql = "SELECT * FROM accident_cases WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    AccidentCase accidentCase = new AccidentCase();

                    accidentCase.setId(rs.getInt("id"));
                    accidentCase.setCaseNo(rs.getString("case_no"));
                    accidentCase.setCustomerName(rs.getString("customer_name"));
                    accidentCase.setVehicleName(rs.getString("vehicle_name"));
                    accidentCase.setVehicleNumber(rs.getString("vehicle_number"));
                    accidentCase.setAccidentDate(rs.getDate("accident_date"));
                    accidentCase.setAccidentLocation(rs.getString("accident_location"));
                    accidentCase.setAccidentSituation(rs.getString("accident_situation"));
                    accidentCase.setDamageSummary(rs.getString("damage_summary"));
                    accidentCase.setRepairEstimate(rs.getInt("repair_estimate"));
                    accidentCase.setStatus(rs.getString("status"));
                    accidentCase.setImagePath(rs.getString("image_path"));
                    accidentCase.setDamageLevel(rs.getString("damage_level"));
                    accidentCase.setRepairPolicy(rs.getString("repair_policy"));
                    accidentCase.setInitialJudgment(rs.getString("initial_judgment"));
                    accidentCase.setAiJudgment(rs.getString("ai_judgment"));
                    accidentCase.setFinalJudgment(rs.getString("final_judgment"));
                    accidentCase.setEstimateBasis(rs.getString("estimate_basis"));
                    accidentCase.setCreatedAt(rs.getTimestamp("created_at"));
                    accidentCase.setUpdatedAt(rs.getTimestamp("updated_at"));

                    return accidentCase;
                }
            }
        }

        return null;
    }
    
    public void update(AccidentCase accidentCase) throws Exception {

    	String sql = "UPDATE accident_cases SET "
    	        + "case_no = ?, "
    	        + "customer_name = ?, "
    	        + "vehicle_name = ?, "
    	        + "vehicle_number = ?, "
    	        + "accident_date = ?, "
    	        + "accident_location = ?, "
    	        + "accident_situation = ?, "
    	        + "damage_summary = ?, "
    	        + "repair_estimate = ?, "
    	        + "status = ?, "
    	        + "image_path = ?, "
    	        + "damage_level = ?, "
    	        + "repair_policy = ?, "
    	        + "estimate_basis = ?, "
    	        + "initial_judgment = ?, "
    	        + "ai_judgment = ?, "
    	        + "final_judgment = ? "
    	        + "WHERE id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accidentCase.getCaseNo());
            ps.setString(2, accidentCase.getCustomerName());
            ps.setString(3, accidentCase.getVehicleName());
            ps.setString(4, accidentCase.getVehicleNumber());
            ps.setDate(5, accidentCase.getAccidentDate());
            ps.setString(6, accidentCase.getAccidentLocation());
            ps.setString(7, accidentCase.getAccidentSituation());
            ps.setString(8, accidentCase.getDamageSummary());
            ps.setInt(9, accidentCase.getRepairEstimate());
            ps.setString(10, accidentCase.getStatus());
            ps.setString(11, accidentCase.getImagePath());
            ps.setString(12, accidentCase.getDamageLevel());
            ps.setString(13, accidentCase.getRepairPolicy());
            ps.setString(14, accidentCase.getEstimateBasis());
            ps.setString(15, accidentCase.getInitialJudgment());
            ps.setString(16, accidentCase.getAiJudgment());
            ps.setString(17, accidentCase.getFinalJudgment());
            ps.setInt(18, accidentCase.getId());
            
            int updatedRows = ps.executeUpdate();
            System.out.println("更新件数 = " + updatedRows);
        }
    }
 
            public void delete(int id) throws Exception {

                String sql = "DELETE FROM accident_cases WHERE id = ?";

                try (Connection conn = DBUtil.getConnection();
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setInt(1, id);
                    ps.executeUpdate();
                }
            }
    
            public List<AccidentCase> search(String keyword) throws Exception {
                List<AccidentCase> list = new ArrayList<>();

                String sql = "SELECT * FROM accident_cases "
                        + "WHERE case_no LIKE ? "
                        + "OR customer_name LIKE ? "
                        + "OR vehicle_name LIKE ? "
                        + "OR vehicle_number LIKE ? "
                        + "OR accident_location LIKE ? "
                        + "OR damage_summary LIKE ? "
                        + "ORDER BY id DESC";

                try (Connection conn = DBUtil.getConnection();
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    String searchWord = "%" + keyword + "%";

                    for (int i = 1; i <= 6; i++) {
                        ps.setString(i, searchWord);
                    }

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            AccidentCase accidentCase = new AccidentCase();

                            accidentCase.setId(rs.getInt("id"));
                            accidentCase.setCaseNo(rs.getString("case_no"));
                            accidentCase.setCustomerName(rs.getString("customer_name"));
                            accidentCase.setVehicleName(rs.getString("vehicle_name"));
                            accidentCase.setVehicleNumber(rs.getString("vehicle_number"));
                            accidentCase.setAccidentDate(rs.getDate("accident_date"));
                            accidentCase.setAccidentLocation(rs.getString("accident_location"));
                            accidentCase.setAccidentSituation(rs.getString("accident_situation"));
                            accidentCase.setDamageSummary(rs.getString("damage_summary"));
                            accidentCase.setRepairEstimate(rs.getInt("repair_estimate"));
                            accidentCase.setStatus(rs.getString("status"));
                            accidentCase.setInitialJudgment(rs.getString("initial_judgment"));
                            accidentCase.setAiJudgment(rs.getString("ai_judgment"));
                            accidentCase.setFinalJudgment(rs.getString("final_judgment"));
                            accidentCase.setImagePath(rs.getString("image_path"));
                            accidentCase.setDamageLevel(rs.getString("damage_level"));
                            accidentCase.setRepairPolicy(rs.getString("repair_policy"));
                            accidentCase.setEstimateBasis(rs.getString("estimate_basis"));
                            accidentCase.setCreatedAt(rs.getTimestamp("created_at"));
                            accidentCase.setUpdatedAt(rs.getTimestamp("updated_at"));

                            list.add(accidentCase);
                        }
                    }
                }

                return list;
            }
            
            public List<AccidentCase> search(String keyword, String status) throws Exception {
                List<AccidentCase> list = new ArrayList<>();

                StringBuilder sql = new StringBuilder(
                        "SELECT * FROM accident_cases WHERE 1 = 1");

                boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
                boolean hasStatus = status != null && !status.trim().isEmpty();

                if (hasKeyword) {
                    sql.append(" AND (case_no LIKE ? ");
                    sql.append("OR customer_name LIKE ? ");
                    sql.append("OR vehicle_name LIKE ? ");
                    sql.append("OR vehicle_number LIKE ? ");
                    sql.append("OR accident_location LIKE ? ");
                    sql.append("OR damage_summary LIKE ?)");
                }

                if (hasStatus) {
                    sql.append(" AND status = ?");
                }

                sql.append(" ORDER BY id DESC");

                try (Connection conn = DBUtil.getConnection();
                     PreparedStatement ps = conn.prepareStatement(sql.toString())) {

                    int index = 1;

                    if (hasKeyword) {
                        String searchWord = "%" + keyword.trim() + "%";

                        for (int i = 0; i < 6; i++) {
                            ps.setString(index++, searchWord);
                        }
                    }

                    if (hasStatus) {
                        ps.setString(index, status);
                    }

                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            AccidentCase accidentCase = new AccidentCase();

                            accidentCase.setId(rs.getInt("id"));
                            accidentCase.setCaseNo(rs.getString("case_no"));
                            accidentCase.setCustomerName(rs.getString("customer_name"));
                            accidentCase.setVehicleName(rs.getString("vehicle_name"));
                            accidentCase.setVehicleNumber(rs.getString("vehicle_number"));
                            accidentCase.setAccidentDate(rs.getDate("accident_date"));
                            accidentCase.setAccidentLocation(rs.getString("accident_location"));
                            accidentCase.setAccidentSituation(
                                    rs.getString("accident_situation"));
                            accidentCase.setDamageSummary(
                                    rs.getString("damage_summary"));
                            accidentCase.setRepairEstimate(
                                    rs.getInt("repair_estimate"));
                            accidentCase.setStatus(rs.getString("status"));
                            accidentCase.setInitialJudgment(rs.getString("initial_judgment"));
                            accidentCase.setAiJudgment(rs.getString("ai_judgment"));
                            accidentCase.setFinalJudgment(rs.getString("final_judgment"));
                            accidentCase.setImagePath(rs.getString("image_path"));
                            accidentCase.setDamageLevel(
                                    rs.getString("damage_level"));
                            accidentCase.setRepairPolicy(
                                    rs.getString("repair_policy"));
                            accidentCase.setEstimateBasis(
                                    rs.getString("estimate_basis"));
                            accidentCase.setCreatedAt(
                                    rs.getTimestamp("created_at"));
                            accidentCase.setUpdatedAt(
                                    rs.getTimestamp("updated_at"));

                            list.add(accidentCase);
                        }
                    }
                }

                return list;
            }
}
