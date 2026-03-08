# 安徽ETC客服中心每日工作量数据填报系统

## 项目概述

这是一个企业级应用，用于安徽ETC客服中心每日工作量的数据填报、审核和统计分析。

## 技术栈

- **后端**: Spring Boot 3.2.x + MyBatis Plus + MySQL 8.0 + Redis 7.x
- **小程序前端**: uni-app 3.x + Vue3 + TypeScript + Pinia
- **Web管理端**: Vue3 + Element Plus + TypeScript + Pinia

## 项目结构

```
etc-daily-system/
├── etc-daily-server/          # 后端项目
├── etc-daily-miniapp/         # 小程序项目
├── etc-daily-admin/           # Web管理端项目
├── docker-compose.yml         # Docker部署配置
└── README.md                  # 项目说明
```

## 快速开始

### 1. 使用 Docker Compose 部署

```bash
docker-compose up -d
```

### 2. 访问服务

- Web管理端: http://localhost:8080
- 后端API: http://localhost:8081
- MySQL: localhost:3306
- Redis: localhost:6379

### 3. 默认账号

- 管理员: admin / 123456
- 审核员: auditor / 123456
- 填报员: reporter / 123456

## 功能模块

1. **用户管理**: 登录、权限控制、角色管理
2. **客服中心管理**: 客服中心信息维护
3. **日报填报**: 60+数据项，分8个模块
4. **数据审核**: 日报审核流程
5. **统计报表**: 多维度数据统计
6. **数据导出**: Excel导出功能

## 数据填报内容（8大模块）

1. 基础信息（年份、日期）
2. 人数配置（编制、借调、实际人数）
3. 当天人数（上班、外出、前台、后台、驻点）
4. 到店客流量（上午、午间、下午）
5. 店内业务工作量（窗口大厅、后台办公、互联网线上、现场管理）
6. 外拓业务工作（上门安装、ETC活动、招生、拜访等）
7. 公司各部门业务工作量
8. 备注

## 开发文档

### 后端开发

```bash
cd etc-daily-server
mvn clean install
mvn spring-boot:run
```

### Web管理端开发

```bash
cd etc-daily-admin
npm install
npm run dev
```

### 小程序开发

```bash
cd etc-daily-miniapp
npm install
npm run dev:mp-weixin
```

使用微信开发者工具导入 `dist/dev/mp-weixin` 目录进行预览。

## API接口文档

后端启动后访问: http://localhost:8081/api/doc.html

## 数据库设计

数据库初始化脚本位于 `etc-daily-server/sql/init.sql`

## 许可证

MIT License
