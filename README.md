# 文章发布管理系统

一个小型的文章发布与管理系统，采用前后端分离架构：前端基于 Vue 2 + Element UI，后端基于 Java Servlet + Maven + MySQL。

## 目录结构

```
文章发布管理系统/
├── frontend/    # 前端：Vue 2 + Element UI + Axios
└── backend/     # 后端：Java Servlet + JDBC(DBUtils) + Druid + MySQL
```

## 技术栈

### 前端（frontend）
- Vue 2.7
- Vue Router 3
- Element UI 2.15
- Axios 1.3
- @vue/cli-service 5

### 后端（backend）
- Java Servlet API 4.0（`war` 打包，部署至 Tomcat）
- Maven
- MySQL 8 + Druid 连接池
- Commons DBUtils
- FastJSON
- Lombok
- EasyPOI（导入导出）
- Log4j

## 功能模块

```mermaid
graph TD
    A[文章发布管理系统] --> B[文章管理]
    A --> C[用户中心]
    A --> D[内容检索]
    A --> E[系统管理]
    B --> B1[发布文章]
    B --> B2[编辑文章]
    B --> B3[文章收藏]
    B --> B4[文章详情]
    B --> B5[文章删除]
    C --> C1[个人主页]
    C --> C2[信息维护]
    C --> C3[密码修改]
    C --> C4[我的文章]
    D --> D1[标题搜索]
    D --> D2[分类筛选]
    D --> D3[标签检索]
    D --> D4[全文检索]
    E --> E1[管理员登录]
    E --> E2[用户管理]
    E --> E3[文章审核]
    E --> E4[评论管理]
    E --> E5[分类管理]
    E --> E6[标签管理]
```

## 快速开始

### 环境要求
- Node.js ≥ 14
- JDK 1.7+
- Maven 3.x
- MySQL 8.x
- Tomcat 9.x（用于部署 `war` 包）

### 前端启动
```bash
cd frontend
npm install
npm run serve
```
默认访问：`http://localhost:8080`

### 后端启动
1. 在 MySQL 中创建数据库（按 `backend/src/main/java/afishing/utils/JDBCUtils.java` 中的连接配置创建对应库与表）。
2. 打包：
   ```bash
   cd backend
   mvn clean package
   ```
   生成的 `target/小型文章发布管理系统.war` 放到 Tomcat `webapps/` 下启动。
3. 如使用 IDEA，可直接在 IDEA 中配置 Tomcat 部署模块运行。

## 仓库地址
- Gitee：<https://gitee.com/afishing/article-system>
- GitHub：<https://github.com/afishing/-article-system>

## 许可
个人学习项目，欢迎参考。
