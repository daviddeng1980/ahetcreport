-- 初始化数据库脚本
-- 安徽ETC客服中心每日工作量数据填报系统

-- 创建数据库
CREATE DATABASE IF NOT EXISTS etc_daily DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE etc_daily;

-- 1. 用户表
CREATE TABLE sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    avatar VARCHAR(255) COMMENT '头像URL',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    last_login_time DATETIME COMMENT '最后登录时间',
    last_login_ip VARCHAR(50) COMMENT '最后登录IP',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by BIGINT COMMENT '创建人ID',
    update_by BIGINT COMMENT '更新人ID',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志：0-未删除，1-已删除',
    INDEX idx_username (username),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- 2. 角色表
CREATE TABLE sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    role_code VARCHAR(50) NOT NULL UNIQUE COMMENT '角色编码',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    description VARCHAR(200) COMMENT '角色描述',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    sort_order INT DEFAULT 0 COMMENT '排序',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by BIGINT COMMENT '创建人ID',
    update_by BIGINT COMMENT '更新人ID',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志',
    INDEX idx_role_code (role_code),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统角色表';

-- 3. 用户角色关联表
CREATE TABLE sys_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_user_role (user_id, role_id),
    INDEX idx_user_id (user_id),
    INDEX idx_role_id (role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

-- 4. 菜单/权限表
CREATE TABLE sys_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '菜单ID',
    parent_id BIGINT DEFAULT 0 COMMENT '父菜单ID',
    menu_name VARCHAR(50) NOT NULL COMMENT '菜单名称',
    menu_type TINYINT NOT NULL COMMENT '菜单类型：1-目录，2-菜单，3-按钮',
    icon VARCHAR(50) COMMENT '菜单图标',
    path VARCHAR(200) COMMENT '路由路径',
    component VARCHAR(200) COMMENT '组件路径',
    permission VARCHAR(100) COMMENT '权限标识',
    sort_order INT DEFAULT 0 COMMENT '排序',
    status TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-启用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志',
    INDEX idx_parent_id (parent_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统菜单表';

-- 5. 角色菜单关联表
CREATE TABLE sys_role_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    menu_id BIGINT NOT NULL COMMENT '菜单ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_role_menu (role_id, menu_id),
    INDEX idx_role_id (role_id),
    INDEX idx_menu_id (menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

-- 6. 客服中心表
CREATE TABLE etc_service_center (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '中心ID',
    center_code VARCHAR(50) NOT NULL UNIQUE COMMENT '中心编码',
    center_name VARCHAR(100) NOT NULL COMMENT '中心名称',
    province VARCHAR(50) DEFAULT '安徽省' COMMENT '省份',
    city VARCHAR(50) COMMENT '城市',
    district VARCHAR(50) COMMENT '区县',
    address VARCHAR(200) COMMENT '详细地址',
    contact_person VARCHAR(50) COMMENT '联系人',
    contact_phone VARCHAR(20) COMMENT '联系电话',
    status TINYINT DEFAULT 1 COMMENT '状态：0-停用，1-启用',
    sort_order INT DEFAULT 0 COMMENT '排序',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by BIGINT COMMENT '创建人ID',
    update_by BIGINT COMMENT '更新人ID',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志',
    INDEX idx_center_code (center_code),
    INDEX idx_status (status),
    INDEX idx_city (city)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客服中心表';

-- 7. 日报主表
CREATE TABLE etc_daily_report (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日报ID',
    report_date DATE NOT NULL COMMENT '填报日期',
    center_id BIGINT NOT NULL COMMENT '客服中心ID',
    report_year INT NOT NULL COMMENT '年份',
    report_month INT NOT NULL COMMENT '月份',
    report_day INT NOT NULL COMMENT '日期',
    -- 人数配置
    establishment_count INT DEFAULT 0 COMMENT '编制人数',
    borrowed_count INT DEFAULT 0 COMMENT '借调人数',
    actual_count INT DEFAULT 0 COMMENT '实际人数',
    -- 当天人数
    work_count INT DEFAULT 0 COMMENT '上班人数',
    out_count INT DEFAULT 0 COMMENT '外出人数',
    front_count INT DEFAULT 0 COMMENT '前台人数',
    back_count INT DEFAULT 0 COMMENT '后台人数',
    station_count INT DEFAULT 0 COMMENT '驻点人数',
    -- 到店客流量
    morning_traffic INT DEFAULT 0 COMMENT '上午客流量',
    noon_traffic INT DEFAULT 0 COMMENT '午间客流量',
    afternoon_traffic INT DEFAULT 0 COMMENT '下午客流量',
    total_traffic INT DEFAULT 0 COMMENT '总客流量',
    -- 状态
    status TINYINT DEFAULT 0 COMMENT '状态：0-草稿，1-已提交，2-审核中，3-已通过，4-已驳回',
    submit_time DATETIME COMMENT '提交时间',
    submit_by BIGINT COMMENT '提交人ID',
    audit_time DATETIME COMMENT '审核时间',
    audit_by BIGINT COMMENT '审核人ID',
    audit_remark VARCHAR(500) COMMENT '审核备注',
    -- 备注
    remark TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by BIGINT COMMENT '创建人ID',
    update_by BIGINT COMMENT '更新人ID',
    deleted TINYINT DEFAULT 0 COMMENT '删除标志',
    UNIQUE KEY uk_date_center (report_date, center_id),
    INDEX idx_report_date (report_date),
    INDEX idx_center_id (center_id),
    INDEX idx_status (status),
    INDEX idx_report_year_month (report_year, report_month)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='日报主表';

-- 8. 店内业务工作量表
CREATE TABLE etc_daily_business (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    report_id BIGINT NOT NULL COMMENT '日报ID',
    -- 窗口大厅业务
    window_new_obu INT DEFAULT 0 COMMENT '窗口-新办OBU数量',
    window_renew_obu INT DEFAULT 0 COMMENT '窗口-续期OBU数量',
    window_replace_obu INT DEFAULT 0 COMMENT '窗口-更换OBU数量',
    window_cancel_obu INT DEFAULT 0 COMMENT '窗口-注销OBU数量',
    window_reissue_card INT DEFAULT 0 COMMENT '窗口-补换卡数量',
    window_activate INT DEFAULT 0 COMMENT '窗口-激活数量',
    window_unbind INT DEFAULT 0 COMMENT '窗口-解绑数量',
    window_info_change INT DEFAULT 0 COMMENT '窗口-信息变更数量',
    window_recharge INT DEFAULT 0 COMMENT '窗口-充值笔数',
    window_invoice INT DEFAULT 0 COMMENT '窗口-发票笔数',
    window_inquiry INT DEFAULT 0 COMMENT '窗口-查询咨询笔数',
    window_complaint INT DEFAULT 0 COMMENT '窗口-投诉处理笔数',
    -- 后台办公业务
    back_audit INT DEFAULT 0 COMMENT '后台-审核笔数',
    back_data_entry INT DEFAULT 0 COMMENT '后台-数据录入笔数',
    back_exception_handle INT DEFAULT 0 COMMENT '后台-异常处理笔数',
    back_refund INT DEFAULT 0 COMMENT '后台-退款处理笔数',
    back_blacklist INT DEFAULT 0 COMMENT '后台-黑名单处理笔数',
    -- 互联网线上业务
    online_new_obu INT DEFAULT 0 COMMENT '线上-新办OBU数量',
    online_renew_obu INT DEFAULT 0 COMMENT '线上-续期OBU数量',
    online_activate INT DEFAULT 0 COMMENT '线上-激活数量',
    online_recharge INT DEFAULT 0 COMMENT '线上-充值笔数',
    online_invoice INT DEFAULT 0 COMMENT '线上-发票笔数',
    online_inquiry INT DEFAULT 0 COMMENT '线上-咨询笔数',
    -- 现场管理业务
    scene_inspection INT DEFAULT 0 COMMENT '现场-巡检次数',
    scene_equipment_maintain INT DEFAULT 0 COMMENT '现场-设备维护次数',
    scene_trouble_shoot INT DEFAULT 0 COMMENT '现场-故障处理次数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_report_id (report_id),
    INDEX idx_report_id (report_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='店内业务工作量表';

-- 9. 外拓业务工作表
CREATE TABLE etc_daily_outreach (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    report_id BIGINT NOT NULL COMMENT '日报ID',
    -- 上门安装
    door_install_count INT DEFAULT 0 COMMENT '上门安装次数',
    door_install_obu INT DEFAULT 0 COMMENT '上门安装OBU数',
    door_install_user INT DEFAULT 0 COMMENT '上门安装服务用户数',
    -- ETC推广活动
    etc_activity_count INT DEFAULT 0 COMMENT 'ETC活动场次',
    etc_activity_participant INT DEFAULT 0 COMMENT '活动参与人数',
    etc_activity_new_obu INT DEFAULT 0 COMMENT '活动新办OBU数',
    -- 招生推广
    recruit_visit_count INT DEFAULT 0 COMMENT '招生拜访次数',
    recruit_potential_user INT DEFAULT 0 COMMENT '潜在用户发展数',
    recruit_actual_user INT DEFAULT 0 COMMENT '实际用户转化数',
    -- 客户拜访
    customer_visit_count INT DEFAULT 0 COMMENT '客户拜访次数',
    customer_visit_unit INT DEFAULT 0 COMMENT '拜访单位数',
    customer_cooperation_count INT DEFAULT 0 COMMENT '达成合作数',
    -- 银行合作
    bank_visit_count INT DEFAULT 0 COMMENT '银行拜访次数',
    bank_cooperation_count INT DEFAULT 0 COMMENT '银行合作数',
    bank_business_volume INT DEFAULT 0 COMMENT '银行业务量',
    -- 高速路口推广
    highway_promo_count INT DEFAULT 0 COMMENT '高速路口推广次数',
    highway_new_obu INT DEFAULT 0 COMMENT '高速路口新办OBU数',
    -- 停车场推广
    parking_promo_count INT DEFAULT 0 COMMENT '停车场推广次数',
    parking_cooperation_count INT DEFAULT 0 COMMENT '停车场合作数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_report_id (report_id),
    INDEX idx_report_id (report_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='外拓业务工作表';

-- 10. 公司各部门业务工作量表
CREATE TABLE etc_daily_department (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    report_id BIGINT NOT NULL COMMENT '日报ID',
    -- 客服部
    service_hotline_count INT DEFAULT 0 COMMENT '客服-热线电话数',
    service_online_count INT DEFAULT 0 COMMENT '客服-在线咨询数',
    service_complaint_handle INT DEFAULT 0 COMMENT '客服-投诉处理数',
    service_satisfaction_rate DECIMAL(5,2) DEFAULT 100.00 COMMENT '客服-满意度(%)',
    -- 技术部
    tech_system_maintain INT DEFAULT 0 COMMENT '技术-系统维护次数',
    tech_bug_fix INT DEFAULT 0 COMMENT '技术-BUG修复数',
    tech_upgrade_deploy INT DEFAULT 0 COMMENT '技术-升级部署次数',
    tech_support_count INT DEFAULT 0 COMMENT '技术-技术支持次数',
    -- 运营部
    operation_data_report INT DEFAULT 0 COMMENT '运营-数据报表数',
    operation_activity_plan INT DEFAULT 0 COMMENT '运营-活动策划数',
    operation_promotion_exec INT DEFAULT 0 COMMENT '运营-推广执行数',
    operation_analysis_report INT DEFAULT 0 COMMENT '运营-分析报告数',
    -- 财务部
    finance_bill_count INT DEFAULT 0 COMMENT '财务-账单处理数',
    finance_reconcile_count INT DEFAULT 0 COMMENT '财务-对账笔数',
    finance_settlement_amount DECIMAL(12,2) DEFAULT 0.00 COMMENT '财务-结算金额',
    finance_invoice_count INT DEFAULT 0 COMMENT '财务-开票数量',
    -- 市场部
    market_survey_count INT DEFAULT 0 COMMENT '市场-市场调研数',
    market_promo_material INT DEFAULT 0 COMMENT '市场-宣传物料数',
    market_channel_expand INT DEFAULT 0 COMMENT '市场-渠道拓展数',
    market_brand_activity INT DEFAULT 0 COMMENT '市场-品牌活动数',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_report_id (report_id),
    INDEX idx_report_id (report_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公司各部门业务工作量表';

-- 11. 操作日志表
CREATE TABLE sys_operation_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '日志ID',
    user_id BIGINT COMMENT '用户ID',
    username VARCHAR(50) COMMENT '用户名',
    operation_type VARCHAR(50) COMMENT '操作类型',
    operation_desc VARCHAR(200) COMMENT '操作描述',
    request_method VARCHAR(10) COMMENT '请求方法',
    request_url VARCHAR(500) COMMENT '请求URL',
    request_params TEXT COMMENT '请求参数',
    response_data TEXT COMMENT '响应数据',
    ip_address VARCHAR(50) COMMENT 'IP地址',
    user_agent VARCHAR(500) COMMENT '用户代理',
    execution_time INT COMMENT '执行时长(ms)',
    status TINYINT DEFAULT 1 COMMENT '状态：0-失败，1-成功',
    error_msg TEXT COMMENT '错误信息',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_user_id (user_id),
    INDEX idx_operation_type (operation_type),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- 初始化数据

-- 初始化角色
INSERT INTO sys_role (role_code, role_name, description, sort_order) VALUES
('admin', '系统管理员', '拥有所有权限', 1),
('auditor', '审核员', '负责数据审核', 2),
('reporter', '填报员', '负责数据填报', 3);

-- 初始化用户（密码：123456，已加密）
-- 使用 BCrypt 加密，明文密码：123456
INSERT INTO sys_user (username, password, real_name, phone, status) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '系统管理员', '13800138000', 1),
('auditor', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '审核员', '13800138001', 1),
('reporter', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EO', '填报员', '13800138002', 1);

-- 关联用户角色
INSERT INTO sys_user_role (user_id, role_id) VALUES
(1, 1),  -- admin -> admin
(2, 2),  -- auditor -> auditor
(3, 3);  -- reporter -> reporter

-- 初始化菜单
INSERT INTO sys_menu (parent_id, menu_name, menu_type, icon, path, component, permission, sort_order) VALUES
-- 系统管理
(0, '系统管理', 1, 'Setting', '/system', NULL, NULL, 1),
(1, '用户管理', 2, 'User', '/system/user', 'system/user/index', 'system:user:list', 1),
(2, '新增用户', 3, NULL, NULL, NULL, 'system:user:add', 1),
(2, '编辑用户', 3, NULL, NULL, NULL, 'system:user:edit', 2),
(2, '删除用户', 3, NULL, NULL, NULL, 'system:user:delete', 3),
(1, '角色管理', 2, 'Role', '/system/role', 'system/role/index', 'system:role:list', 2),
(6, '新增角色', 3, NULL, NULL, NULL, 'system:role:add', 1),
(6, '编辑角色', 3, NULL, NULL, NULL, 'system:role:edit', 2),
(6, '删除角色', 3, NULL, NULL, NULL, 'system:role:delete', 3),
(1, '菜单管理', 2, 'Menu', '/system/menu', 'system/menu/index', 'system:menu:list', 3),
-- 客服中心管理
(0, '客服中心', 1, 'OfficeBuilding', '/center', NULL, NULL, 2),
(11, '中心管理', 2, 'MapLocation', '/center/manage', 'center/manage/index', 'center:manage:list', 1),
(12, '新增中心', 3, NULL, NULL, NULL, 'center:manage:add', 1),
(12, '编辑中心', 3, NULL, NULL, NULL, 'center:manage:edit', 2),
(12, '删除中心', 3, NULL, NULL, NULL, 'center:manage:delete', 3),
-- 日报管理
(0, '日报管理', 1, 'Document', '/report', NULL, NULL, 3),
(16, '日报填报', 2, 'Edit', '/report/daily', 'report/daily/index', 'report:daily:add', 1),
(16, '我的日报', 2, 'DocumentChecked', '/report/my', 'report/my/index', 'report:my:list', 2),
(16, '日报审核', 2, 'Stamp', '/report/audit', 'report/audit/index', 'report:audit:list', 3),
(16, '日报查询', 2, 'Search', '/report/query', 'report/query/index', 'report:query:list', 4),
-- 统计报表
(0, '统计报表', 1, 'TrendCharts', '/statistics', NULL, NULL, 4),
(21, '日报统计', 2, 'DataAnalysis', '/statistics/daily', 'statistics/daily/index', 'statistics:daily:view', 1),
(21, '月度统计', 2, 'Calendar', '/statistics/monthly', 'statistics/monthly/index', 'statistics:monthly:view', 2),
(21, '中心对比', 2, 'DataLine', '/statistics/compare', 'statistics/compare/index', 'statistics:compare:view', 3),
-- 数据导出
(0, '数据导出', 1, 'Download', '/export', NULL, NULL, 5),
(25, '日报导出', 2, 'Document', '/export/daily', 'export/daily/index', 'export:daily:export', 1),
(25, '汇总导出', 2, 'FolderOpened', '/export/summary', 'export/summary/index', 'export:summary:export', 2);

-- 关联角色菜单（管理员拥有所有权限）
INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, id FROM sys_menu;

-- 审核员权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(2, 11), (2, 16), (2, 18), (2, 19), (2, 20), (2, 21), (2, 22), (2, 23), (2, 24), (2, 25), (2, 26), (2, 27);

-- 填报员权限
INSERT INTO sys_role_menu (role_id, menu_id) VALUES
(3, 11), (3, 16), (3, 17), (3, 18), (3, 21), (3, 22);

-- 初始化客服中心示例数据
INSERT INTO etc_service_center (center_code, center_name, province, city, district, address, contact_person, contact_phone, sort_order) VALUES
('HF001', '合肥客服中心', '安徽省', '合肥市', '蜀山区', '合肥市蜀山区xxx路xxx号', '张三', '0551-12345678', 1),
('WH001', '芜湖客服中心', '安徽省', '芜湖市', '镜湖区', '芜湖市镜湖区xxx路xxx号', '李四', '0553-12345678', 2),
('BB001', '蚌埠客服中心', '安徽省', '蚌埠市', '蚌山区', '蚌埠市蚌山区xxx路xxx号', '王五', '0552-12345678', 3),
('HN001', '淮南客服中心', '安徽省', '淮南市', '田家庵区', '淮南市田家庵区xxx路xxx号', '赵六', '0554-12345678', 4),
('MAS001', '马鞍山客服中心', '安徽省', '马鞍山市', '花山区', '马鞍山市花山区xxx路xxx号', '孙七', '0555-12345678', 5),
('HB001', '淮北客服中心', '安徽省', '淮北市', '相山区', '淮北市相山区xxx路xxx号', '周八', '0561-12345678', 6),
('TL001', '铜陵客服中心', '安徽省', '铜陵市', '铜官区', '铜陵市铜官区xxx路xxx号', '吴九', '0562-12345678', 7),
('AQ001', '安庆客服中心', '安徽省', '安庆市', '迎江区', '安庆市迎江区xxx路xxx号', '郑十', '0556-12345678', 8),
('HS001', '黄山客服中心', '安徽省', '黄山市', '屯溪区', '黄山市屯溪区xxx路xxx号', '钱十一', '0559-12345678', 9),
('CZ001', '滁州客服中心', '安徽省', '滁州市', '琅琊区', '滁州市琅琊区xxx路xxx号', '冯十二', '0550-12345678', 10),
('FY001', '阜阳客服中心', '安徽省', '阜阳市', '颍州区', '阜阳市颍州区xxx路xxx号', '陈十三', '0558-12345678', 11),
('SZ001', '宿州客服中心', '安徽省', '宿州市', '埇桥区', '宿州市埇桥区xxx路xxx号', '褚十四', '0557-12345678', 12),
('LA001', '六安客服中心', '安徽省', '六安市', '金安区', '六安市金安区xxx路xxx号', '卫十五', '0564-12345678', 13),
('BZ001', '亳州客服中心', '安徽省', '亳州市', '谯城区', '亳州市谯城区xxx路xxx号', '蒋十六', '0558-12345679', 14),
('CHZ001', '池州客服中心', '安徽省', '池州市', '贵池区', '池州市贵池区xxx路xxx号', '沈十七', '0566-12345678', 15),
('XC001', '宣城客服中心', '安徽省', '宣城市', '宣州区', '宣城市宣州区xxx路xxx号', '韩十八', '0563-12345678', 16);
