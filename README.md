# アジャスターAIエージェントシステム

自動車保険事故における損害調査業務を支援するためのWebアプリケーションです。

事故案件の登録・検索・編集・削除、事故車両写真の管理、損傷内容の自動判定、担当者による初期判断・AI判定結果・最終判断の記録を行えます。

## 開発背景

自動車保険のアジャスター業務では、事故状況、車両の損傷内容、修理方針、概算修理費など、多くの情報を確認して判断する必要があります。

本システムは、案件情報と損傷情報を一元管理し、自動判定によって担当者の判断を補助することを目的として開発しています。

## 主な機能

* ログイン・ログアウト
* 未ログイン時のアクセス制御
* 事故案件の一覧表示
* キーワード検索
* ステータスによる絞り込み
* 事故案件の新規登録
* 事故案件の詳細表示
* 事故案件の編集
* 事故案件の削除
* 事故車両写真のアップロード
* 損傷レベルの管理
* 修理方針の管理
* 概算修理費と算出根拠の管理
* 初期判断の記録
* 自動判定結果の生成・保存
* 最終判断の記録
* AI判定結果の編集制限

## 自動判定の流れ

1. 担当者が事故状況と損傷概要を入力
2. 担当者が初期判断を入力
3. 自動分析を実行
4. 損傷レベル・修理方針・概算根拠を判定
5. 判定結果をデータベースへ保存
6. 担当者が内容を確認して最終判断を入力

## 現在の判定方式

現在は、事故状況や損傷概要に含まれるキーワードを利用したルールベース判定を実装しています。

現段階では、生成AIや画像認識モデルによる判定ではありません。今後、ローカルLLMや画像解析モデルと連携し、入力文章や事故車両画像を利用した判定へ拡張する予定です。

## 使用技術

### バックエンド

* Java
* Servlet
* JDBC

### フロントエンド

* JSP
* HTML
* CSS

### データベース

* MySQL

### 開発環境

* Eclipse
* Apache Tomcat 9
* MySQL Workbench
* Git / GitHub

## システム構成

```text
AdjusterSupportSystem
├─ src/main/java
│  ├─ dao
│  │  ├─ AccidentCaseDAO.java
│  │  └─ UserDAO.java
│  ├─ filter
│  │  └─ AuthenticationFilter.java
│  ├─ model
│  │  ├─ AccidentCase.java
│  │  └─ User.java
│  ├─ servlet
│  │  ├─ AccidentCaseAnalyzeServlet.java
│  │  ├─ AccidentCaseCreateServlet.java
│  │  ├─ AccidentCaseDeleteServlet.java
│  │  ├─ AccidentCaseDetailServlet.java
│  │  ├─ AccidentCaseEditServlet.java
│  │  ├─ AccidentCaseListServlet.java
│  │  ├─ LoginServlet.java
│  │  └─ LogoutServlet.java
│  └─ util
│     ├─ DBUtil.java
│     └─ PasswordUtil.java
│
└─ src/main/webapp
   ├─ css
   │  └─ style.css
   └─ WEB-INF/jsp
      ├─ accident-case-detail.jsp
      ├─ accident-case-edit.jsp
      ├─ accident-case-form.jsp
      ├─ accident-case-list.jsp
      └─ login.jsp
```

## データベースの主な項目

事故案件テーブルでは、次のような情報を管理しています。

* 案件番号
* 顧客名
* 車両名
* 車両番号
* 事故日
* 事故場所
* 事故状況
* 損傷概要
* 損傷レベル
* 修理方針
* 概算修理費
* 概算根拠
* 初期判断
* AI判定結果
* 最終判断
* ステータス
* 事故車両画像

## セキュリティ対策

* パスワードのハッシュ化
* セッションを利用したログイン管理
* 認証フィルターによる未ログインアクセスの制限
* ログアウト時のセッション破棄
* キャッシュ制御によるログアウト後の画面再表示防止
* DBパスワードを環境変数で管理
* アップロード画像や環境依存ファイルを `.gitignore` で除外

## 環境変数

データベースのパスワードは、ソースコードには記載せず、次の環境変数から読み込みます。

```text
ADJUSTER_DB_PASSWORD
```

Windowsでは、ユーザー環境変数として設定してください。

## 起動に必要な環境

* Java
* EclipseまたはJava対応IDE
* Apache Tomcat 9
* MySQL 8
* MySQL Connector/J

## 起動手順

1. MySQLにデータベースを作成
2. 必要なテーブルを作成
3. 環境変数 `ADJUSTER_DB_PASSWORD` を設定
4. Eclipseへプロジェクトを取り込む
5. Tomcat 9へプロジェクトを追加
6. Tomcatを起動
7. ブラウザからログイン画面を開く

```text
http://localhost:8080/AdjusterSupportSystem/login
```

## 今後の実装予定

* ローカルLLMとの連携
* 事故車両画像の画像解析
* 複数画像の登録
* 修理部品候補の自動抽出
* 修理費用の精度向上
* AI判定の根拠表示
* 判定履歴の保存
* ユーザー権限管理
* PDF形式の損害調査レポート出力
* 監査ログの記録
* 入力値検証とエラー表示の強化
* テストコードの追加

## 制作目的

Java、Servlet、JSP、JDBC、MySQLを用いたWebアプリケーション開発の学習成果として制作しています。

飲食店での店舗運営経験や、自動車・バイクの整備経験を活かし、実際の業務課題を想定して設計・開発しています。

## 注意事項

本システムは学習・ポートフォリオ用途の試作システムです。

現在の自動判定結果は、実際の保険金支払判断、修理費確定、損害認定などに使用できるものではありません。
