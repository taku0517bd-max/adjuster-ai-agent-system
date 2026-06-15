<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.AccidentCase" %>


<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>事故案件一覧</title>
   <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css?v=6">
</head>
<body>
<div class="container">

<div class="page-header">
    <h1>事故案件一覧</h1>

    <a href="${pageContext.request.contextPath}/logout"
       class="logout-button">
        ログアウト
    </a>
</div>

<form action="${pageContext.request.contextPath}/accident-cases"
      method="get"
      class="search-form">

    <input type="text"
           name="keyword"
           value="<%= request.getAttribute("keyword") != null
                   ? request.getAttribute("keyword") : "" %>"
           placeholder="案件番号・顧客名・車両名など">

    <select name="status">
        <option value="">すべてのステータス</option>

        <option value="調査中"
            <%= "調査中".equals(request.getAttribute("selectedStatus"))
                    ? "selected" : "" %>>
            調査中
        </option>

        <option value="見積作成中"
            <%= "見積作成中".equals(request.getAttribute("selectedStatus"))
                    ? "selected" : "" %>>
            見積作成中
        </option>

        <option value="完了"
            <%= "完了".equals(request.getAttribute("selectedStatus"))
                    ? "selected" : "" %>>
            完了
        </option>
    </select>

    <button type="submit">検索</button>

    <a class="button-link"
       href="${pageContext.request.contextPath}/accident-cases">
        クリア
    </a>
</form>

<p>
    <a class="button-link" href="<%= request.getContextPath() %>/accident-cases/create">新規登録</a>
</p>

<div class="table-wrapper">
    <table class="case-list-table">
        <tr>
            <th>ID</th>
            <th>案件番号</th>
            <th>顧客名</th>
            <th>車両名</th>
            <th>車両番号</th>
            <th>事故日</th>
            <th>事故場所</th>
            <th>損傷概要</th>
            <th>概算修理費</th>
            <th>ステータス</th>
            <th>写真</th>
            <th>操作</th>
        </tr>

        <%
            List<AccidentCase> accidentCaseList =
                (List<AccidentCase>) request.getAttribute("accidentCaseList");

            if (accidentCaseList != null) {
                for (AccidentCase accidentCase : accidentCaseList) {
        %>
        <tr>
            <td><%= accidentCase.getId() %></td>
            <td><%= accidentCase.getCaseNo() %></td>
            <td><%= accidentCase.getCustomerName() %></td>
<td><%= accidentCase.getVehicleName() %></td>
<td class="vehicle-number">
    <%= accidentCase.getVehicleNumber().replaceAll("[ 　]+(\\d{2}-\\d{2})$", "<br>$1") %>
</td>
            <td><%= accidentCase.getAccidentDate() %></td>
            <td><%= accidentCase.getAccidentLocation() %></td>
            <td><%= accidentCase.getDamageSummary() %></td>
            <td><%= accidentCase.getRepairEstimate() %></td>
            <td><%= accidentCase.getStatus() %></td>
            <td>
    <% if (accidentCase.getImagePath() != null && !accidentCase.getImagePath().isEmpty()) { %>
        <span class="photo-badge">写真あり</span>
    <% } else { %>
        <span class="no-photo-badge">なし</span>
    <% } %>
</td>

<td class="actions">
    <a class="button-link" href="<%= request.getContextPath() %>/accident-cases/detail?id=<%= accidentCase.getId() %>">詳細</a>
    |
    <a class="button-link" href="<%= request.getContextPath() %>/accident-cases/edit?id=<%= accidentCase.getId() %>">編集</a>

    <form action="<%= request.getContextPath() %>/accident-cases/delete" method="post" style="display:inline;">
        <input type="hidden" name="id" value="<%= accidentCase.getId() %>">
        <button class="delete-button" type="submit" onclick="return confirm('本当に削除しますか？');">削除</button>
    </form>
</td>
        </tr>
        <%
                }
            }
        %>
    </table>
    </div>
</div>    
</body>
</html>