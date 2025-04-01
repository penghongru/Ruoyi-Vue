DROP TABLE IF EXISTS cy_purchase;
CREATE TABLE cy_purchase
(
    id                 BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    type VARCHAR(32) COMMENT '类型',
    code               VARCHAR(64) UNIQUE COMMENT '采购单号',
    product_id bigint(20) not null comment '产品编号',
    product_name       VARCHAR(256) COMMENT '产品名称',
    purchase_documents TEXT COMMENT '采购单据（逗号分隔路径）',
    purchase_date      DATE COMMENT '采购日期',
    product_params     VARCHAR(2048) COMMENT '产品参数',
    expected_arrival   DATE COMMENT '预计来料日期',
    actual_arrival     DATE COMMENT '来料日期',
    delivery_documents TEXT COMMENT '送货单据（逗号分隔路径）',
    has_stock          TINYINT         DEFAULT 0 COMMENT '是否有库存（0-否 1-是）',
    status             VARCHAR(32)     DEFAULT '' COMMENT '状态',
    remark             TEXT COMMENT '备注',
    metadata           JSON COMMENT '拓展元数据',
    tenant_id          VARCHAR(64)     DEFAULT NULL COMMENT '租户ID',
    version            BIGINT UNSIGNED DEFAULT 0 COMMENT '版本号',
    del_flag           CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by          VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time        DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by          VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time        DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code),
    INDEX idx_product (product_name(32))
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='采购表';

DROP TABLE IF EXISTS cy_production_record;
CREATE TABLE cy_production_record
(
    id                        BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code                      VARCHAR(64) UNIQUE COMMENT '记录单号',
    production_order_code     VARCHAR(64) COMMENT '生产单号',
    production_product_name   VARCHAR(256) COMMENT '生产单产品名称',
    order_date                DATE COMMENT '下单日期',
    delivery_date             DATE COMMENT '出货日期',
    order_user                VARCHAR(64) COMMENT '下单人',
    customer_name             VARCHAR(64) COMMENT '客户姓名',
    shipping_method           VARCHAR(64) COMMENT '出货方式',

    -- 冲压工序
    stamping_total            INT COMMENT '冲压总数量',
    stamping_in_progress      INT COMMENT '正在冲压数量',
    stamping_completed        INT COMMENT '冲压完成数量',

    -- 滚轧工序
    rolling_total             INT COMMENT '滚轧总数量',
    rolling_in_progress       INT COMMENT '正在滚轧数量',
    rolling_completed         INT COMMENT '滚轧完成数量',

    -- 剪板工序
    shearing_total            INT COMMENT '剪板总数量',
    shearing_in_progress      INT COMMENT '正在剪板数量',
    shearing_completed        INT COMMENT '剪板完成数量',

    -- 折弯工序
    bending_total             INT COMMENT '折弯总数量',
    bending_in_progress       INT COMMENT '正在折弯数量',
    bending_completed         INT COMMENT '折弯完成数量',

    -- 激光切割
    laser_cutting_total       INT COMMENT '激光切割总数量',
    laser_cutting_in_progress INT COMMENT '正在激光切割数量',
    laser_cutting_completed   INT COMMENT '激光切割完成数量',

    -- 焊接工序
    welding_total             INT COMMENT '焊接总数量',
    welding_in_progress       INT COMMENT '正在焊接数量',
    welding_completed         INT COMMENT '焊接完成数量',

    -- 喷涂工序
    coating_total             INT COMMENT '喷涂总数量',
    coating_in_progress       INT COMMENT '正在喷涂数量',
    coating_completed         INT COMMENT '喷涂完成数量',

    -- 物流状态
    is_prepared               TINYINT         DEFAULT 0 COMMENT '是否备货（0-否 1-是）',
    is_packed                 TINYINT         DEFAULT 0 COMMENT '是否打包',
    is_loaded                 TINYINT         DEFAULT 0 COMMENT '是否装车',
    is_shipped                TINYINT         DEFAULT 0 COMMENT '是否发车',

    -- 模板字段
    status                    VARCHAR(32)     DEFAULT '进行中' COMMENT '状态',
    remark                    TEXT COMMENT '备注',
    metadata                  JSON COMMENT '拓展元数据',
    tenant_id                 VARCHAR(64)     DEFAULT NULL COMMENT '租户ID',
    version                   BIGINT UNSIGNED DEFAULT 0 COMMENT '版本号',
    del_flag                  CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by                 VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time               DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by                 VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time               DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (id),
    INDEX idx_production_order (production_order_code, production_product_name),
    INDEX idx_customer (customer_name),
    INDEX idx_process_status (status)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产记录表';

DROP TABLE IF EXISTS cy_production_order;
CREATE TABLE cy_production_order
(
    id              BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code            VARCHAR(64) UNIQUE COMMENT '单号',
    status          VARCHAR(32)     DEFAULT '' COMMENT '状态',
    contact_person  VARCHAR(64) COMMENT '联系人',
    product_type    VARCHAR(64) COMMENT '产品类型',
    order_date      DATE COMMENT '制单日期',
    delivery_date   DATE COMMENT '出货日期',
    remark          TEXT COMMENT '备注',
    manager         VARCHAR(64) COMMENT '主管',
    auditor         VARCHAR(64) COMMENT '审核',
    order_creator   VARCHAR(64) COMMENT '制单',
    problem_contact VARCHAR(64) COMMENT '问题联系人',
    metadata        JSON COMMENT '拓展元数据',
    tenant_id       VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version         BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag        CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by       VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time     DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by       VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time     DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产单主表';


DROP TABLE IF EXISTS cy_production_product;
CREATE TABLE cy_production_product
(
    id                  BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    production_order_id BIGINT UNSIGNED COMMENT '主表ID',
    product_name        VARCHAR(256) COMMENT '名称',
    product_params      VARCHAR(2048) COMMENT '产品参数',
    quantity            INT COMMENT '数量',
    completed_quantity  INT COMMENT '成品数量',
    material_quantity   INT COMMENT '下料数量',
    remark              TEXT COMMENT '备注',
    shipping_method     VARCHAR(64) COMMENT '出货方式',
    weight              DECIMAL(10, 2) COMMENT '重量',
    responsible_person  VARCHAR(64) COMMENT '负责人',
    metadata            JSON COMMENT '拓展元数据',
    tenant_id           VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version             BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag            CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by           VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time         DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by           VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time         DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_order_id (production_order_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产单产品子表';


DROP TABLE IF EXISTS cy_production_process;
CREATE TABLE cy_production_process
(
    id                    BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    production_order_id   BIGINT UNSIGNED COMMENT '生产单号（关联主表ID）',
    production_product_id BIGINT UNSIGNED COMMENT '产品子表ID',
    process_code          VARCHAR(64) COMMENT '工序编号',
    process_name          VARCHAR(64) COMMENT '工序名称',
    process_type          VARCHAR(64) COMMENT '工序类型',
    metadata              JSON COMMENT '拓展元数据',
    tenant_id             VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version               BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag              CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by             VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time           DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by             VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time           DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_order_id (production_order_id),
    INDEX idx_product_id (production_product_id),
    INDEX idx_process_code (process_code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产单工序子表';

DROP TABLE IF EXISTS cy_custom_quotation;
CREATE TABLE cy_custom_quotation
(
    id                  BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code                VARCHAR(64) UNIQUE COMMENT '核价单号',
    team                VARCHAR(64) COMMENT '团队',
    order_user          VARCHAR(64) COMMENT '下单人',
    order_date          DATE COMMENT '下单日期',
    delivery_date       DATE COMMENT '出货日期',
    production_order_no VARCHAR(64) COMMENT '生产单号',
    shelf_type          VARCHAR(64) COMMENT '货架类型',
    status              VARCHAR(32)     DEFAULT '' COMMENT '状态',
    remark              TEXT COMMENT '备注',
    metadata            JSON COMMENT '拓展元数据',
    tenant_id           VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version             BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag            CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by           VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time         DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by           VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time         DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='定制核价单主表';

DROP TABLE IF EXISTS cy_custom_quotation_item;
CREATE TABLE cy_custom_quotation_item
(
    id             BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    quotation_id   BIGINT UNSIGNED COMMENT '主表ID',
    product_name   VARCHAR(256) COMMENT '产品名称',
    product_params VARCHAR(2048) COMMENT '产品参数',
    quantity       INT COMMENT '数量',
    total_price    DECIMAL(12, 2) COMMENT '总价',
    product_type   VARCHAR(64) COMMENT '产品类型',
    remark         TEXT COMMENT '备注',
    metadata       JSON COMMENT '拓展元数据',
    tenant_id      VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version        BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag       CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by      VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time    DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by      VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time    DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_quotation_id (quotation_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='定制核价单子表';

DROP TABLE IF EXISTS cy_delivery_order;
CREATE TABLE cy_delivery_order
(
    id               BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code             VARCHAR(64) UNIQUE COMMENT '送货单号',
    company_name     VARCHAR(128) COMMENT '甲方公司名称',
    receiver         VARCHAR(64) COMMENT '收货人',
    receiver_phone   VARCHAR(20) COMMENT '收货人电话',
    delivery_address VARCHAR(512) COMMENT '收获地址',
    delivery_date    DATE COMMENT '送货日期',
    status           VARCHAR(32)     DEFAULT '' COMMENT '状态',
    remark           TEXT COMMENT '备注',
    metadata         JSON COMMENT '拓展元数据',
    tenant_id        VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version          BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag         CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by        VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time      DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by        VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time      DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='送货单主表';

DROP TABLE IF EXISTS cy_delivery_order_item;
CREATE TABLE cy_delivery_order_item
(
    id           BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    order_id     BIGINT UNSIGNED COMMENT '主表ID',
    product_name VARCHAR(256) COMMENT '产品名称',
    quantity     INT COMMENT '产品数量',
    remark       TEXT COMMENT '备注',
    metadata     JSON COMMENT '拓展元数据',
    tenant_id    VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version      BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag     CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by    VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time  DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by    VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time  DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_order_id (order_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='送货单子表';

DROP TABLE IF EXISTS cy_shipping_order;
CREATE TABLE cy_shipping_order
(
    id              BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code            VARCHAR(64) UNIQUE COMMENT '出货单号',
    contact_person  VARCHAR(64) COMMENT '联系人',
    product_type    VARCHAR(64) COMMENT '产品类型',
    order_date      DATETIME COMMENT '制单日期',
    manager         VARCHAR(64) COMMENT '主管',
    order_creator   VARCHAR(64) COMMENT '制单',
    problem_contact VARCHAR(64) COMMENT '问题联系人',
    status          VARCHAR(32)     DEFAULT '' COMMENT '状态',
    remark          TEXT COMMENT '备注',
    metadata        JSON COMMENT '拓展元数据',
    tenant_id       VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version         BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag        CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by       VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time     DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by       VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time     DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='出货单主表';

DROP TABLE IF EXISTS cy_shipping_order_item;
CREATE TABLE cy_shipping_order_item
(
    id                 BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    order_id           BIGINT UNSIGNED COMMENT '主表ID',
    product_name       VARCHAR(256) COMMENT '产品名称',
    product_params     VARCHAR(2048) COMMENT '产品参数',
    quantity           INT COMMENT '产品数量',
    completed_quantity INT COMMENT '成品量',
    weight             DECIMAL(10, 2) COMMENT '重量',
    responsible_person VARCHAR(64) COMMENT '负责人',
    remark             TEXT COMMENT '备注',
    metadata           JSON COMMENT '拓展元数据',
    tenant_id          VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version            BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag           CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by          VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time        DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by          VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time        DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_order_id (order_id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='出货单子表';

DROP TABLE IF EXISTS cy_shipping_management;
CREATE TABLE cy_shipping_management
(
    id          BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code        VARCHAR(64) UNIQUE COMMENT '管理单号',
    receiver    VARCHAR(64) COMMENT '接单人',
    salary_base DECIMAL(10, 2) COMMENT '工资基数',
    status      VARCHAR(32)     DEFAULT '' COMMENT '状态',
    remark      TEXT COMMENT '备注',
    metadata    JSON COMMENT '拓展元数据',
    tenant_id   VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version     BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag    CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by   VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by   VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='出货管理主表';

DROP TABLE IF EXISTS cy_shipping_management_detail;
CREATE TABLE cy_shipping_management_detail
(
    id                  BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    management_id       BIGINT UNSIGNED COMMENT '主表ID',
    shipping_order_code VARCHAR(64) COMMENT '出货单号',
    receive_time        DATETIME COMMENT '接单时间',
    transfer_info       JSON COMMENT '转单信息',
    pause_timer         INT COMMENT '暂停计时',
    shipping_method     VARCHAR(64) COMMENT '出货方式',
    shipping_time       DATETIME COMMENT '出货时间',
    complete_time       DATETIME COMMENT '完成时间',
    is_confirmed        TINYINT COMMENT '是否确认完成',
    weight              DECIMAL(10, 2) COMMENT '重量',
    amount              DECIMAL(12, 2) COMMENT '金额',
    remark              TEXT COMMENT '备注',
    metadata            JSON COMMENT '拓展元数据',
    tenant_id           VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version             BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag            CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by           VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time         DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by           VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time         DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_management_id (management_id),
    INDEX idx_shipping_order (shipping_order_code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='出货管理子表';

DROP TABLE IF EXISTS cy_material_list;
CREATE TABLE cy_material_list
(
    id                     BIGINT UNSIGNED AUTO_INCREMENT COMMENT '主键编号',
    code                   VARCHAR(64) UNIQUE COMMENT '材料编号',
    product_name           VARCHAR(256) COMMENT '材料名称',
    length                 DECIMAL(10, 2) COMMENT '长度',
    width                  DECIMAL(10, 2) COMMENT '宽度',
    height                 DECIMAL(10, 2) COMMENT '高度',
    expand_surface_front   DECIMAL(10, 2) COMMENT '展开正面',
    expand_surface_reverse DECIMAL(10, 2) COMMENT '展开反面',
    thickness              DECIMAL(10, 2) COMMENT '厚度',
    weight                 DECIMAL(10, 2) COMMENT '重量',
    spray_surface          DECIMAL(10, 2) COMMENT '喷涂面',
    quantity               INT COMMENT '材料数量',
    summary                decimal(10, 2) COMMENT '合计',
    status                 VARCHAR(32)     DEFAULT '' COMMENT '单据状态',
    remark                 TEXT COMMENT '备注说明',
    metadata               JSON COMMENT '扩展元数据',
    tenant_id              VARCHAR(64)     DEFAULT NULL COMMENT '租户标识',
    version                BIGINT UNSIGNED DEFAULT 0 COMMENT '版本控制',
    del_flag               CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by              VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time            DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by              VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time            DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='材料清单表';

DROP TABLE IF EXISTS cy_inventory_stock;
CREATE TABLE cy_inventory_stock
(
    id             BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code           VARCHAR(64) UNIQUE COMMENT '库存编号',
    product_name   VARCHAR(256) COMMENT '产品名称',
    product_params VARCHAR(2048) COMMENT '产品参数',
    stock_quantity INT COMMENT '库存数量',
    status         VARCHAR(32)     DEFAULT '' COMMENT '状态',
    remark         TEXT COMMENT '备注',
    metadata       JSON COMMENT '拓展元数据',
    tenant_id      VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version        BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag       CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by      VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time    DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by      VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time    DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='现货库存表';

DROP TABLE IF EXISTS cy_production_process;
CREATE TABLE cy_production_process
(
    id                  BIGINT UNSIGNED AUTO_INCREMENT COMMENT '编号',
    code                VARCHAR(64) UNIQUE COMMENT '工序单号',
    status              VARCHAR(32)     DEFAULT '' COMMENT '状态',
    process_type        VARCHAR(64) COMMENT '工序类型',
    production_order_no VARCHAR(64) COMMENT '生产单号',
    process_serial      VARCHAR(64) COMMENT '生产工单工序编号',
    product_name        VARCHAR(256) COMMENT '产品名称',
    product_params      VARCHAR(2048) COMMENT '产品参数',
    total_quantity      INT COMMENT '产品总量',
    producing_quantity  INT COMMENT '生产中数量',
    completed_quantity  INT COMMENT '完成数量',
    start_date          DATETIME COMMENT '开始日期',
    end_date            DATETIME COMMENT '完成日期',
    receiver            VARCHAR(64) COMMENT '接单人',
    receive_time        DATETIME COMMENT '接单时间',
    transfer_info       JSON COMMENT '转单信息',
    pause_timer         INT COMMENT '暂停计时',
    is_confirmed        CHAR(1) COMMENT '是否完成确认',
    area                DECIMAL(10, 2) COMMENT '面积',
    unit_price          DECIMAL(10, 2) COMMENT '单价',
    remark              TEXT COMMENT '备注',
    metadata            JSON COMMENT '拓展元数据',
    tenant_id           VARCHAR(64)     DEFAULT NULL COMMENT '租户id',
    version             BIGINT UNSIGNED DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag            CHAR(1)         DEFAULT '0' NOT NULL COMMENT '删除标记',
    create_by           VARCHAR(64)     DEFAULT '' COMMENT '创建人',
    create_time         DATETIME        DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by           VARCHAR(64)     DEFAULT '' COMMENT '更新人',
    update_time         DATETIME        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_code (code)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='生产工序表';

-- ----------------------------
-- 8、订单产品表
-- ----------------------------
drop table if exists cy_order_product;
create table cy_order_product
(
    id           bigint unsigned auto_increment comment '编号',
    code         varchar(64) unique    default null comment '编码',
    order_id     bigint(20)   not null comment '订单编号',
    product_id   bigint(20)   not null comment '产品编号',
    spec_modal   varchar(512) not null default '' comment '规格模版',
    product_name varchar(64)  not null default '' comment '产品名称',
    name         varchar(64)  not null default '' comment '名称',
    settle       varchar(1024)         default '' comment '配置',
    price        double                default 0.0 comment '价格',
    unit_weight  double                default 0.0 comment '单重',
    count        double                default 0.0 comment '数量',
    weight       double                default 0.0 comment '重量',
    volume       double                default 0.0 comment '体积',
    total_amount double                default 0.0 comment '总价',
    status       varchar(32)           default '' comment '状态',
    remark       text comment '备注',
    metadata     json comment '拓展元数据',
    tenant_id    varchar(64)           default null comment '租户id',
    version      bigint unsigned       default 0 comment '乐观锁版本号',
    del_flag     char(1)               default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by    varchar(64)           default '' comment '创建人',
    create_time  datetime              default current_timestamp comment '创建时间',
    update_by    varchar(64)           default '' comment '更新人',
    update_time  datetime              default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '订单产品表';

-- ----------------------------
-- 7、订单表
-- ----------------------------

drop table if exists cy_order;
create table cy_order
(
    id              bigint unsigned auto_increment comment '编号',
    code            varchar(64) unique default null comment '编码',
    type            varchar(64)        default '' comment '订单类型',
    serial_number   varchar(64)        default '' comment '单号',
    customer_id         bigint(20) comment '客户编号',
    customer_name   varchar(64)        default '' comment '客户',
    phone           varchar(64)        default '' comment '电话',
    address         varchar(256)       default '' comment '地址',
    business_id         bigint(20) comment '业务员编号',
    business_name   varchar(64)        default '' comment '业务员',
    order_people    varchar(64)        default '' comment '下单人',
    order_date          datetime comment '下单日期',
    delivery_date       datetime comment '出货日期',
    install_date        datetime comment '安装日期',
    payment_certificate longtext comment '付款凭证',
    trans_fee       double             default 0.0 comment '运费',
    install_fee     double             default 0.0 comment '安装费',
    tax             double             default 0.0 comment '税金',
    extra_fee       double             default 0.0 comment '其他费用',
    profit          double             default 0.0 comment '利润',
    total_amount    double             default 0.0 comment '合同总价',
    refund          varchar(64)        default '' comment '回单',
    delivery_method varchar(64)        default '' comment '出货方式',
    weight          double             default 0.0 comment '重量',
    volume          double             default 0.0 comment '体积',
    shelves_type    varchar(64)        default '' comment '货架类型',
    status          varchar(64)        default '' comment '订单状态',
    remark          text comment '备注',
    metadata        json comment '拓展元数据',
    tenant_id       varchar(64)        default null comment '租户id',
    version         bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag        char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by       varchar(64)        default '' comment '创建人',
    create_time     datetime           default current_timestamp comment '创建时间',
    update_by       varchar(64)        default '' comment '更新人',
    update_time     datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '订单表';

-- ----------------------------
-- 6、客户回访表
-- ----------------------------
drop table if exists cy_customer_refund;
create table cy_customer_refund
(
    id            bigint unsigned auto_increment comment '编号',
    code          varchar(64) unique default null comment '编码',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64)        default '' comment '客户名称',
    refund_date   datetime comment '售后时间',
    title         varchar(64)        default '' comment '标题',
    content       longtext comment '售后内容',
    charge_id     bigint(20) comment '负责人编号',
    charge_name   varchar(64)        default '' comment '负责人',
    status        varchar(32)        default '' comment '状态',
    remark        text comment '备注',
    metadata      json comment '拓展元数据',
    tenant_id     varchar(64)        default null comment '租户id',
    version       bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag      char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by     varchar(64)        default '' comment '创建人',
    create_time   datetime           default current_timestamp comment '创建时间',
    update_by     varchar(64)        default '' comment '更新人',
    update_time   datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '客户回访表';

-- ----------------------------
-- 5、客户售后表
-- ----------------------------
drop table if exists cy_customer_after;
create table cy_customer_after
(
    id            bigint unsigned auto_increment comment '编号',
    code          varchar(64) unique default null comment '编码',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64)        default '' comment '客户名称',
    after_date    datetime comment '售后时间',
    title         varchar(64)        default '' comment '标题',
    content       longtext comment '售后内容',
    charge_id     bigint(20) comment '负责人编号',
    charge_name   varchar(64)        default '' comment '负责人',
    status        varchar(32)        default '' comment '状态',
    remark        text comment '备注',
    metadata      json comment '拓展元数据',
    tenant_id     varchar(64)        default null comment '租户id',
    version       bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag      char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by     varchar(64)        default '' comment '创建人',
    create_time   datetime           default current_timestamp comment '创建时间',
    update_by     varchar(64)        default '' comment '更新人',
    update_time   datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '客户售后表';

-- ----------------------------
-- 4、客户跟进表
-- ----------------------------
drop table if exists cy_customer_follow;
create table cy_customer_follow
(
    id            bigint unsigned auto_increment comment '编号',
    code          varchar(64) unique default null comment '编码',
    status        varchar(32)        default '' comment '状态',
    customer_id   bigint(20) comment '客户编号',
    customer_name varchar(64)        default '' comment '客户名称',
    follow_date   datetime comment '跟进时间',
    title         varchar(64)        default '' comment '标题',
    content       longtext comment '跟进内容',
    charge_id     bigint(20) comment '负责人编号',
    charge_name   varchar(64)        default '' comment '负责人',
    remark        text comment '备注',
    metadata      json comment '拓展元数据',
    tenant_id     varchar(64)        default null comment '租户id',
    version       bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag      char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by     varchar(64)        default '' comment '创建人',
    create_time   datetime           default current_timestamp comment '创建时间',
    update_by     varchar(64)        default '' comment '更新人',
    update_time   datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '客户跟进表';

-- ----------------------------
-- 3、客户表
-- ----------------------------
drop table if exists cy_customer;
create table cy_customer
(
    id           bigint unsigned auto_increment comment '编号',
    code         varchar(64) unique default null comment '编码',
    name         varchar(64)        default '' comment '名称',
    phone        varchar(64)        default '' comment '电话',
    address      varchar(512)       default '' comment '地址',
    product_id   bigint(20) comment '咨询产品编号',
    product_name varchar(64)        default '' comment '咨询产品',
    store_name   varchar(64)        default '' comment '店铺',
    wang_name    varchar(64)        default '' comment '旺旺',
    order_no     varchar(64)        default '' comment '单号',
    deal_status  varchar(64)        default '' comment '交易状态',
    status       varchar(32)        default '' comment '状态',
    remark       text comment '备注',
    metadata     json comment '拓展元数据',
    tenant_id    varchar(64)        default null comment '租户id',
    version      bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag     char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by    varchar(64)        default '' comment '创建人',
    create_time  datetime           default current_timestamp comment '创建时间',
    update_by    varchar(64)        default '' comment '更新人',
    update_time  datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '客户表';

-- ----------------------------
-- 2、产品规格表
-- ----------------------------
drop table if exists cy_product_spec;
create table cy_product_spec
(
    id          bigint unsigned auto_increment comment '编号',
    code        varchar(64) unique default null comment '编码',
    product_id   bigint(20)  not null comment '产品编号',
    product_name varchar(64) not null default '' comment '产品名称',
    name         varchar(64) not null default '' comment '名称',
    settle       varchar(1024)        default '' comment '配置',
    price        double               default 0.0 comment '价格',
    unit_weight  double               default 0.0 comment '单重',
    status      varchar(32)        default '' comment '状态',
    remark      text comment '备注',
    metadata    json comment '拓展元数据',
    tenant_id   varchar(64)        default null comment '租户id',
    version     bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag    char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by   varchar(64)        default '' comment '创建人',
    create_time datetime           default current_timestamp comment '创建时间',
    update_by   varchar(64)        default '' comment '更新人',
    update_time datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '产品规格表';

-- ----------------------------
-- 1、产品表
-- ----------------------------
drop table if exists cy_product;
create table cy_product
(
    id          bigint unsigned auto_increment comment '编号',
    code        varchar(64) unique default null comment '编码',
    name              varchar(64)  not null default '' comment '名称',
    spec_modal        varchar(512) not null default '' comment '规格模版',
    operation_formula varchar(1024)         default '' comment '运算公式',
    status      varchar(32)        default '' comment '状态',
    remark      text comment '备注',
    metadata    json comment '拓展元数据',
    tenant_id   varchar(64)        default null comment '租户id',
    version     bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag    char(1)            default '0' not null comment '删除标记: 0-正常;2-删除',
    create_by   varchar(64)        default '' comment '创建人',
    create_time datetime           default current_timestamp comment '创建时间',
    update_by   varchar(64)        default '' comment '更新人',
    update_time datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 1 comment = '产品表';
