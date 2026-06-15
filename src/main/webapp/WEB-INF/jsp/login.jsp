<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>ログイン</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css?v=7">
</head>

<body class="login-page">

    <div class="login-container">

        <h1>アジャスター補助システム</h1>
        <p class="login-subtitle">
            ユーザー名とパスワードを入力してください
        </p>

        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="login-error">
                <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login"
              method="post"
              class="login-form">

            <div class="form-group">
                <label for="username">ユーザー名</label>

                <input type="text"
                       id="username"
                       name="username"
                       value="<%= request.getParameter("username") != null
                               ? request.getParameter("username") : "" %>"
                       autocomplete="username"
                       required>
            </div>

            <div class="form-group">
                <label for="password">パスワード</label>

                <input type="password"
                       id="password"
                       name="password"
                       autocomplete="current-password"
                       required>
            </div>

            <button type="submit"
                    class="login-button">
                ログイン
            </button>

        </form>

    </div>

</body>
</html>