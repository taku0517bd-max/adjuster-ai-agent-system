<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.AccidentCase" %>

<%
    AccidentCase accidentCase = (AccidentCase) request.getAttribute("accidentCase");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>事故案件詳細</title>
    <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css?v=4">
</head>
<body>
<div class="container">
    <h1>事故案件詳細</h1>

    <% if (accidentCase != null) { %>

    <table class="detail-table">
        
        <tr>
            <th>案件番号</th>
            <td><%= accidentCase.getCaseNo() %></td>
        </tr>
        <tr>
            <th>顧客名</th>
            <td><%= accidentCase.getCustomerName() %></td>
        </tr>
        <tr>
            <th>車両名</th>
            <td><%= accidentCase.getVehicleName() %></td>
        </tr>
        <tr>
            <th>車両番号</th>
            <td><%= accidentCase.getVehicleNumber() %></td>
        </tr>
        <tr>
            <th>事故日</th>
            <td><%= accidentCase.getAccidentDate() %></td>
        </tr>
        <tr>
            <th>事故場所</th>
            <td><%= accidentCase.getAccidentLocation() %></td>
        </tr>
        <tr>
            <th>事故状況</th>
            <td><%= accidentCase.getAccidentSituation() %></td>
        </tr>
        <tr>
            <th>損傷概要</th>
            <td><%= accidentCase.getDamageSummary() %></td>
        </tr>
        <tr>
            <th>損傷レベル</th>
            <td><%= accidentCase.getDamageLevel() != null
                    ? accidentCase.getDamageLevel() : "" %></td>
        </tr>

        <tr>
           <th>修理方針</th>
           <td><%= accidentCase.getRepairPolicy() != null
                   ? accidentCase.getRepairPolicy() : "" %></td>
        </tr>

        <tr>
            <th>概算根拠</th>
            <td><%= accidentCase.getEstimateBasis() != null
                ? accidentCase.getEstimateBasis() : "" %></td>
        </tr>
        <tr>
        
        <tr>
            <th>初期判断</th>
            <td>
                <%= accidentCase.getInitialJudgment() != null
                && !accidentCase.getInitialJudgment().isEmpty()
                ? accidentCase.getInitialJudgment()
                : "未入力" %>
            </td>
        </tr>

        <tr>
            <th>AI判定結果</th>
            <td>
                <%= accidentCase.getAiJudgment() != null
                && !accidentCase.getAiJudgment().isEmpty()
                ? accidentCase.getAiJudgment()
                : "未判定" %>
            </td>
        </tr>

        <tr>
            <th>最終判断</th>
            <td>
                <%= accidentCase.getFinalJudgment() != null && !accidentCase.getFinalJudgment().isEmpty()
        ? accidentCase.getFinalJudgment()
        : "未確定" %>
            </td>
       </tr>
       <tr>     
            <th>概算修理費</th>
            <td><%= accidentCase.getRepairEstimate() %> 円</td>
        </tr>

        <tr>
            <th>ステータス</th>
            <td><%= accidentCase.getStatus() %></td>
            
        <tr>
            <th>事故写真</th>
            <td>
                <% if (accidentCase.getImagePath() != null && !accidentCase.getImagePath().isEmpty()) { %>
                     <img src="${pageContext.request.contextPath}/uploads/<%= accidentCase.getImagePath() %>" alt="事故写真" class="case-image">
                <% } else { %>
                    写真なし
                <% } %>
            </td>
        </tr>
        
    </table>

    <p class="ai-notice">
    ※この判定結果は補助情報です。最終判断は担当者が行ってください。
    </p>
<form action="${pageContext.request.contextPath}/accident-cases/analyze"
      method="post"
      style="display:inline;">

    <input type="hidden"
           name="id"
           value="<%= accidentCase.getId() %>">

    <button type="submit"
        class="ai-button"
        onclick="return confirm('事故情報から補助判定を実行しますか？');">
    AI補助判定
</button>
</form>

    <p class="action-area">
    <a class="button-link" href="${pageContext.request.contextPath}/accident-cases/edit?id=<%= accidentCase.getId() %>">編集</a>
    <a class="button-link" href="${pageContext.request.contextPath}/accident-cases">一覧へ戻る</a>
</p>

    <% } else { %>

        <p>該当する事故案件が見つかりませんでした。</p>
        <p>
            <a class="button-link" href="${pageContext.request.contextPath}/accident-cases">一覧へ戻る</a>
        </p>

    <% } %>

</div>
</body>
</html>