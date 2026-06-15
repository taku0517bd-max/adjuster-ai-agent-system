package model;

import java.sql.Date;
import java.sql.Timestamp;

public class AccidentCase {

    private int id;
    private String caseNo;
    private String customerName;
    private String vehicleName;
    private String vehicleNumber;
    private Date accidentDate;
    private String accidentLocation;
    private String accidentSituation;
    private String damageSummary;
    private int repairEstimate;
    private String status;
    private String imagePath;
    private String damageLevel;
    private String repairPolicy;
    private String estimateBasis;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    private String initialJudgment;
    private String aiJudgment;
    private String finalJudgment;

    public AccidentCase() {
    }

    public AccidentCase(int id, String caseNo, String customerName, String vehicleName,
                        String vehicleNumber, Date accidentDate, String accidentLocation,
                        String accidentSituation, String damageSummary, int repairEstimate,
                        String status, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.caseNo = caseNo;
        this.customerName = customerName;
        this.vehicleName = vehicleName;
        this.vehicleNumber = vehicleNumber;
        this.accidentDate = accidentDate;
        this.accidentLocation = accidentLocation;
        this.accidentSituation = accidentSituation;
        this.damageSummary = damageSummary;
        this.repairEstimate = repairEstimate;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getCaseNo() {
        return caseNo;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public Date getAccidentDate() {
        return accidentDate;
    }

    public String getAccidentLocation() {
        return accidentLocation;
    }

    public String getAccidentSituation() {
        return accidentSituation;
    }

    public String getDamageSummary() {
        return damageSummary;
    }

    public int getRepairEstimate() {
        return repairEstimate;
    }

    public String getStatus() {
        return status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCaseNo(String caseNo) {
        this.caseNo = caseNo;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public void setAccidentDate(Date accidentDate) {
        this.accidentDate = accidentDate;
    }

    public void setAccidentLocation(String accidentLocation) {
        this.accidentLocation = accidentLocation;
    }

    public void setAccidentSituation(String accidentSituation) {
        this.accidentSituation = accidentSituation;
    }

    public void setDamageSummary(String damageSummary) {
        this.damageSummary = damageSummary;
    }

    public void setRepairEstimate(int repairEstimate) {
        this.repairEstimate = repairEstimate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getImagePath() {
        return imagePath;
    }
    
    public String getDamageLevel() {
        return damageLevel;
    }

    public void setDamageLevel(String damageLevel) {
        this.damageLevel = damageLevel;
    }

    public String getRepairPolicy() {
        return repairPolicy;
    }

    public void setRepairPolicy(String repairPolicy) {
        this.repairPolicy = repairPolicy;
    }

    public String getEstimateBasis() {
        return estimateBasis;
    }

    public void setEstimateBasis(String estimateBasis) {
        this.estimateBasis = estimateBasis;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getInitialJudgment() {
        return initialJudgment;
    }

    public void setInitialJudgment(String initialJudgment) {
        this.initialJudgment = initialJudgment;
    }

    public String getAiJudgment() {
        return aiJudgment;
    }

    public void setAiJudgment(String aiJudgment) {
        this.aiJudgment = aiJudgment;
    }

    public String getFinalJudgment() {
        return finalJudgment;
    }

    public void setFinalJudgment(String finalJudgment) {
        this.finalJudgment = finalJudgment;
    }
}