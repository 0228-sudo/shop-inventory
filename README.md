# 商品在庫管理システム

## 概要
Spring BootとMySQLを使用した商品在庫管理Webアプリケーションです。

## 機能
- 商品の登録
- 商品一覧表示
- 在庫数の更新
- 商品の削除

## 使用技術
- Java 17
- Spring Boot 3.5.14
- MySQL 8.0
- Thymeleaf
- Spring Data JPA

## 画面イメージ
商品名・価格・在庫数を登録して管理できます。
在庫数が10以下になると赤色で警告表示されます。

## 実行方法
1. MySQLでデータベースを作成
```sql
CREATE DATABASE shopdb;
```
2. application.propertiesにDBの接続情報を設定
3. ShopApplicationを実行
4. http://localhost:8082/products にアクセス
