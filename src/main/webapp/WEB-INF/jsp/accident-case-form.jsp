<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>事故案件登録</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
         <div class="container">
         <h1>事故案件登録</h1>

        <form action="${pageContext.request.contextPath}/accident-cases/create" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label>案件番号：</label>
            <input type="text" name="caseNo" required>
        </div>

        <div class="form-group">
            <label>顧客名：</label>
            <input type="text" name="customerName">
        </div>

        <div class="form-group">
            <label>車両名：</label>
            <input type="text" name="vehicleName">
        </div>

        <div class="form-group">
            <label>車両番号：</label>
            <input type="text" name="vehicleNumber">
        </div>

        <div class="form-group">
            <label>事故日：</label>
            <input type="date" name="accidentDate">
        </div>

        <div class="form-group">
            <label>事故場所：</label>
            <input type="text" name="accidentLocation">
        </div>

        <div class="form-group">
            <label>事故状況：</label><br>
            <textarea name="accidentSituation" rows="4" cols="60"></textarea>
        </div>

        <div class="form-group">
            <label>損傷概要：</label><br>
            <textarea name="damageSummary" rows="4" cols="60"></textarea>
        </div>
        
        <div class="form-group">
            <label>損傷レベル：</label>
            <select name="damageLevel">
            <option value="">選択してください</option>
            <option value="軽度">軽度</option>
            <option value="中度">中度</option>
            <option value="重度">重度</option>
            </select>
        </div>

        <div class="form-group">
            <label>修理方針：</label><br>
            <textarea name="repairPolicy" rows="4" cols="60"></textarea>
        </div>

        <div class="form-group">
            <label>概算根拠：</label><br>
            <textarea name="estimateBasis" rows="4" cols="60"></textarea>
        </div>
        
        <div class="form-group">
              <label for="initialJudgment">初期判断</label><br>
              <textarea id="initialJudgment"
              name="initialJudgment"
              rows="5"
              placeholder="担当者による初期判断を入力してください"></textarea>
        </div>

        <div class="form-group">
            <label>概算修理費：</label>
            <input type="number" name="repairEstimate">
        </div>

        <div class="form-group">
            <label>ステータス：</label>
            <select name="status">
                <option value="調査中">調査中</option>
                <option value="見積作成中">見積作成中</option>
                <option value="完了">完了</option>
            </select>
        </div>
        
        <div class="form-group">
            <label>事故写真：</label>
            <input type="file" name="imageFile" accept="image/*">
        </div>

        <br>
        <div class="action-area">
            <button type="submit">登録</button>
            <a class="button-link" href="${pageContext.request.contextPath}/accident-cases">一覧へ戻る</a>
        </div>
        </form>

        </div>
</body>
</html>