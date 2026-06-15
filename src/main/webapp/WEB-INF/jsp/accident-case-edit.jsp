<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.AccidentCase" %>

<%
    AccidentCase accidentCase = (AccidentCase) request.getAttribute("accidentCase");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>事故案件編集</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>事故案件編集</h1>

    <% if (accidentCase != null) { %>

    <form action="${pageContext.request.contextPath}/accident-cases/edit" method="post" enctype="multipart/form-data">
        <input type="hidden" name="id" value="<%= accidentCase.getId() %>">

        <div class="form-group">
            <label>案件番号：</label>
            <input type="text" name="caseNo" value="<%= accidentCase.getCaseNo() %>" required>
        </div>

        <div class="form-group">
            <label>顧客名：</label>
            <input type="text" name="customerName" value="<%= accidentCase.getCustomerName() %>">
        </div>

        <div class="form-group">
            <label>車両名：</label>
            <input type="text" name="vehicleName" value="<%= accidentCase.getVehicleName() %>">
        </div>

        <div class="form-group">
            <label>車両番号：</label>
            <input type="text" name="vehicleNumber" value="<%= accidentCase.getVehicleNumber() %>">
        </div>

        <div class="form-group">
            <label>事故日：</label>
            <input type="date" name="accidentDate" value="<%= accidentCase.getAccidentDate() %>">
        </div>

        <div class="form-group">
            <label>事故場所：</label>
            <input type="text" name="accidentLocation" value="<%= accidentCase.getAccidentLocation() %>">
        </div>

        <div class="form-group">
            <label>事故状況：</label><br>
            <textarea name="accidentSituation" rows="4" cols="60"><%= accidentCase.getAccidentSituation() %></textarea>
        </div>

        <div class="form-group">
            <label>損傷概要：</label><br>
            <textarea name="damageSummary" rows="4" cols="60"><%= accidentCase.getDamageSummary() %></textarea>
        </div>
        
        <div class="form-group">
            <label>損傷レベル：</label>
            <select name="damageLevel">
            <option value="">選択してください</option>
            <option value="軽度" <%= "軽度".equals(accidentCase.getDamageLevel()) ? "selected" : "" %>>軽度</option>
            <option value="中度" <%= "中度".equals(accidentCase.getDamageLevel()) ? "selected" : "" %>>中度</option>
            <option value="重度" <%= "重度".equals(accidentCase.getDamageLevel()) ? "selected" : "" %>>重度</option>
            </select>
        </div>

        <div class="form-group">
            <label>初期判断：</label><br>
            <textarea name="initialJudgment" rows="5" cols="60"><%= accidentCase.getInitialJudgment() != null ? accidentCase.getInitialJudgment() : "" %></textarea>
        </div>

        <div class="form-group">
            <label>AI判定結果：</label><br>
            <textarea name="aiJudgment"
              rows="6"
              cols="60"
              readonly><%= accidentCase.getAiJudgment() != null ? accidentCase.getAiJudgment() : "" %></textarea>
        </div>

        <div class="form-group">
            <label>最終判断：</label><br>
            <textarea name="finalJudgment" rows="5" cols="60"><%= accidentCase.getFinalJudgment() != null ? accidentCase.getFinalJudgment() : "" %></textarea>
        </div> 

        <div class="form-group">
            <label>概算修理費：</label>
            <input type="number" name="repairEstimate" value="<%= accidentCase.getRepairEstimate() %>">
        </div>

        <div class="form-group">
            <label>ステータス：</label>
            <select name="status">
                <option value="調査中" <%= "調査中".equals(accidentCase.getStatus()) ? "selected" : "" %>>調査中</option>
                <option value="見積作成中" <%= "見積作成中".equals(accidentCase.getStatus()) ? "selected" : "" %>>見積作成中</option>
                <option value="完了" <%= "完了".equals(accidentCase.getStatus()) ? "selected" : "" %>>完了</option>
            </select>
        </div>
        
        <div class="form-group">
            <label>現在の事故写真：</label>
            <% if (accidentCase.getImagePath() != null && !accidentCase.getImagePath().isEmpty()) { %>
                 <img src="${pageContext.request.contextPath}/uploads/<%= accidentCase.getImagePath() %>" alt="事故写真" class="case-image">
            <% } else { %>
                <p>写真なし</p>
            <% } %>
       </div>

       <div class="form-group">
            <label>事故写真を変更：</label>
            <input type="file" name="imageFile" accept="image/*">
       </div>

        <div class="action-area">
             <button type="submit">更新</button>
             <a class="button-link" href="${pageContext.request.contextPath}/accident-cases">一覧へ戻る</a>
       </div>
       </form>

             <% } else { %>
                 <p>該当する事故案件が見つかりませんでした。</p>
                 <a class="button-link" href="${pageContext.request.contextPath}/accident-cases">一覧へ戻る</a>
             <% } %>
       </div>
     </body>
</html>