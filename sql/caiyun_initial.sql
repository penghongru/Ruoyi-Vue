-- ----------------------------
-- 采购业务表
-- ----------------------------
DROP TABLE IF EXISTS cy_purchase_order;
CREATE TABLE cy_purchase_order
(
    id               BIGINT UNSIGNED AUTO_INCREMENT COMMENT '主键ID',
    order_no         VARCHAR(64) UNIQUE                               NOT NULL COMMENT '单号（规则：PO20250315-0001）',
    product_name     VARCHAR(255)                           DEFAULT '' COMMENT '产品名称（冗余存储或关联物料表）',
    purchase_docs    VARCHAR(1000)                          DEFAULT '' COMMENT '采购单据（文件路径逗号拼接）',
    order_date       DATETIME                                         NOT NULL COMMENT '采购日期（精确到秒）',
    product_params   TEXT COMMENT '产品参数（大文本，支持JSON/XML格式）',
    expected_arrival DATETIME                                         NOT NULL COMMENT '预计来料日期',
    actual_arrival   DATETIME                               DEFAULT NULL COMMENT '实际来料日期',
    delivery_docs    VARCHAR(1000)                          DEFAULT '' COMMENT '送货单据（文件路径逗号拼接）',
    has_stock        TINYINT(1)                             DEFAULT 0 COMMENT '是否有库存：0-无 1-有',
    status           ENUM ('DRAFT','APPROVING','COMPLETED') DEFAULT 'DRAFT' COMMENT '状态[7](@ref)',
    metadata         JSON COMMENT '扩展元数据（如审批流程参数）[1](@ref)',
    tenant_id        VARCHAR(64)                            DEFAULT 'default' COMMENT '租户隔离标识',
    version          BIGINT UNSIGNED                        DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag         TINYINT(1)                             DEFAULT 0 NOT NULL COMMENT '删除标记：0-正常 1-删除',
    create_by        VARCHAR(64)                            DEFAULT '' COMMENT '创建人',
    create_time      DATETIME                               DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by        VARCHAR(64)                            DEFAULT '' COMMENT '更新人',
    update_time      DATETIME                               DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (id),
    UNIQUE INDEX uniq_order_no (order_no),
    INDEX idx_order_status (order_date, status),
    INDEX idx_product_name (product_name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  AUTO_INCREMENT = 100000 COMMENT ='采购业务';

-- ----------------------------
-- 生产记录
-- ----------------------------
DROP TABLE IF EXISTS cy_production_record;
CREATE TABLE cy_production_record
(
    id                        BIGINT UNSIGNED AUTO_INCREMENT COMMENT '主键ID',
    order_no                  VARCHAR(64) UNIQUE                                   NOT NULL COMMENT '单号（规则：PR20250315-0001）',
    order_date                DATETIME                                             NOT NULL COMMENT '下单日期（精确到秒）',
    delivery_date             DATETIME                                             NOT NULL COMMENT '出货日期（必填业务截止时间）',
    order_user                VARCHAR(64)                                DEFAULT '' COMMENT '下单人（冗余存储姓名+工号）',
    delivery_method           ENUM ('陆运','海运','空运')                DEFAULT '陆运' COMMENT '出货方式[5](@ref)',
    stamping_total            BIGINT UNSIGNED                            DEFAULT 0 COMMENT '冲压总数量',
    stamping_in_progress      BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在冲压数量',
    stamping_completed        BIGINT UNSIGNED                            DEFAULT 0 COMMENT '冲压完成数量',

    rolling_total             BIGINT UNSIGNED                            DEFAULT 0 COMMENT '滚轧总数量',
    rolling_in_progress       BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在滚轧数量',
    rolling_completed         BIGINT UNSIGNED                            DEFAULT 0 COMMENT '滚轧完成数量',

    shearing_total            BIGINT UNSIGNED                            DEFAULT 0 COMMENT '剪板总数量',
    shearing_in_progress      BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在剪板数量',
    shearing_completed        BIGINT UNSIGNED                            DEFAULT 0 COMMENT '剪板完成数量',

    bending_total             BIGINT UNSIGNED                            DEFAULT 0 COMMENT '折弯总数量',
    bending_in_progress       BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在折弯数量',
    bending_completed         BIGINT UNSIGNED                            DEFAULT 0 COMMENT '折弯完成数量',

    laser_cutting_total       BIGINT UNSIGNED                            DEFAULT 0 COMMENT '激光切割总数量',
    laser_cutting_in_progress BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在激光切割数量',
    laser_cutting_completed   BIGINT UNSIGNED                            DEFAULT 0 COMMENT '激光切割完成数量',

    welding_total             BIGINT UNSIGNED                            DEFAULT 0 COMMENT '焊接总数量',
    welding_in_progress       BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在焊接数量',
    welding_completed         BIGINT UNSIGNED                            DEFAULT 0 COMMENT '焊接完成数量',

    spraying_total            BIGINT UNSIGNED                            DEFAULT 0 COMMENT '喷涂总数量',
    spraying_in_progress      BIGINT UNSIGNED                            DEFAULT 0 COMMENT '正在喷涂数量',
    spraying_completed        BIGINT UNSIGNED                            DEFAULT 0 COMMENT '喷涂完成数量',

    rich_remark               TEXT COMMENT '富文本备注（支持HTML图文混排）[4](@ref)',

    status                    ENUM ('PLANNING','PROCESSING','COMPLETED') DEFAULT 'PLANNING' COMMENT '状态[2](@ref)',
    metadata                  JSON COMMENT '扩展元数据（如工艺参数JSON）',
    tenant_id                 VARCHAR(64)                                DEFAULT 'default' COMMENT '租户隔离标识',
    version                   BIGINT UNSIGNED                            DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag                  TINYINT(1)                                 DEFAULT 0 NOT NULL COMMENT '删除标记：0-正常 1-删除',
    create_by                 VARCHAR(64)                                DEFAULT '' COMMENT '创建人',
    create_time               DATETIME                                   DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by                 VARCHAR(64)                                DEFAULT '' COMMENT '更新人',
    update_time               DATETIME                                   DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (id),
    UNIQUE INDEX uniq_order_no (order_no),
    INDEX idx_date_status (order_date, status)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  AUTO_INCREMENT = 100000 COMMENT ='生产记录';
-- ----------------------------
-- 生产单明细
-- ----------------------------
DROP TABLE IF EXISTS cy_production_order_detail;
CREATE TABLE cy_production_order_detail
(
    id                 BIGINT UNSIGNED AUTO_INCREMENT COMMENT '明细ID',
    order_id           BIGINT UNSIGNED                       NOT NULL COMMENT '关联主表ID（业务逻辑维护）',
    product_name       VARCHAR(255)                DEFAULT '' COMMENT '产品名称（冗余字段）',
    product_params     TEXT COMMENT '产品参数（大文本，支持JSON/XML格式）',
    quantity           DECIMAL(12, 3)              DEFAULT 0.000 COMMENT '计划数量（单位：件/千克）',
    finished_quantity  DECIMAL(12, 3)              DEFAULT 0.000 COMMENT '成品数量（实际完成量）',
    cutting_quantity   DECIMAL(12, 3)              DEFAULT 0.000 COMMENT '下料数量（原材料消耗量）',
    remark             TEXT COMMENT '备注（大文本，工艺补充说明）',
    delivery_method    ENUM ('陆运','海运','空运') DEFAULT '陆运' COMMENT '出货方式',
    production_process TEXT COMMENT '生产工艺（大文本，如加工步骤）',
    weight             DECIMAL(10, 2)              DEFAULT 0.00 COMMENT '重量（单位：千克）',
    responsible_person VARCHAR(64)                 DEFAULT '' COMMENT '负责人（产线或班组）',
    del_flag           TINYINT(1)                  DEFAULT 0 NOT NULL COMMENT '删除标记',
    create_time        DATETIME                    DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time        DATETIME                    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (id),
    INDEX idx_order_product (order_id, product_name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  AUTO_INCREMENT = 100000 COMMENT ='生产单明细';
-- ----------------------------
-- 生产单
-- ----------------------------
DROP TABLE IF EXISTS cy_production_order;
CREATE TABLE cy_production_order
(
    id             BIGINT UNSIGNED AUTO_INCREMENT COMMENT '主键ID',
    order_no       VARCHAR(64) UNIQUE                              NOT NULL COMMENT '单号（规则：PO+年月日+4位流水）',
    contact_person VARCHAR(64)                           DEFAULT '' COMMENT '联系人（冗余存储姓名或编号）',
    product_type   VARCHAR(32)                           DEFAULT '' COMMENT '产品类型（如机械件/电子件）',
    order_date     DATETIME                                        NOT NULL COMMENT '制单日期（精确到秒）',
    delivery_date  DATETIME                                        NOT NULL COMMENT '出货日期（必填业务截止时间）',
    remark         TEXT COMMENT '备注（大文本，支持HTML格式）',
    supervisor     VARCHAR(64)                           DEFAULT '' COMMENT '主管（审核人上级）',
    auditor        VARCHAR(64)                           DEFAULT '' COMMENT '审核人（冗余字段）',
    creator        VARCHAR(64)                           DEFAULT '' COMMENT '制单人（冗余字段）',
    issue_contact  VARCHAR(64)                           DEFAULT '' COMMENT '问题联系人（质量/技术对接人）',
    status         ENUM ('DRAFT','APPROVED','COMPLETED') DEFAULT 'DRAFT' COMMENT '状态：草稿/已审核/已完成',
    metadata       JSON COMMENT '扩展元数据（JSON格式动态参数）',
    tenant_id      VARCHAR(64)                           DEFAULT 'default' COMMENT '租户隔离标识',
    version        BIGINT UNSIGNED                       DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag       TINYINT(1)                            DEFAULT 0 NOT NULL COMMENT '删除标记：0-正常 1-删除',
    create_by      VARCHAR(64)                           DEFAULT '' COMMENT '创建人',
    create_time    DATETIME                              DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by      VARCHAR(64)                           DEFAULT '' COMMENT '更新人',
    update_time    DATETIME                              DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE INDEX uniq_order_no (order_no),
    INDEX idx_product_delivery (product_type, delivery_date)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  AUTO_INCREMENT = 100000 COMMENT ='生产单';
-- ----------------------------
-- 9、核价单明细
-- ----------------------------
DROP TABLE IF EXISTS cy_pricing_order_detail;
CREATE TABLE cy_pricing_order_detail
(
    id             BIGINT UNSIGNED AUTO_INCREMENT COMMENT '明细ID',
    order_id       BIGINT UNSIGNED                        NOT NULL COMMENT '关联主表ID',
    product_name   VARCHAR(255)   DEFAULT '' COMMENT '产品名称',
    product_params TEXT COMMENT '产品参数（大文本存储）',
    quantity       DECIMAL(12, 3) DEFAULT 0.000 COMMENT '数量（支持小数）',
    total_price    DECIMAL(16, 2) DEFAULT 0.00 COMMENT '总价（精度到分）',
    product_type   ENUM ('工厂生产产品','非工厂生产产品') NOT NULL COMMENT '生产类型',
    del_flag       TINYINT(1)     DEFAULT 0               NOT NULL COMMENT '删除标记',
    create_time    DATETIME       DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time    DATETIME       DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    INDEX idx_order_product (order_id, product_name)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  AUTO_INCREMENT = 100000 COMMENT ='核价单明细';
-- ----------------------------
-- 9、定制核价单
-- ----------------------------
DROP TABLE IF EXISTS cy_custom_pricing_order;
CREATE TABLE cy_custom_pricing_order
(
    id                  BIGINT UNSIGNED AUTO_INCREMENT COMMENT '主键ID',
    production_order_no VARCHAR(64) UNIQUE DEFAULT NULL COMMENT '生产单号（唯一标识）',
    team_code           VARCHAR(32)        DEFAULT '' COMMENT '团队编码（关联团队表）',
    order_user_id       BIGINT UNSIGNED COMMENT '下单人ID（关联用户表）',
    order_date          DATETIME COMMENT '下单日期',
    delivery_date       DATETIME COMMENT '出货日期',
    shelf_type          VARCHAR(32)        DEFAULT 'A' COMMENT '货架类型（A/B/C型）',
    rich_remark         TEXT COMMENT '富文本备注（支持HTML）',
    status              TINYINT(1)         DEFAULT 1 COMMENT '状态：0-作废 1-生效',
    metadata            JSON COMMENT '扩展元数据',
    tenant_id           VARCHAR(64)        DEFAULT 'default' COMMENT '租户标识',
    version             BIGINT UNSIGNED    DEFAULT 0 COMMENT '乐观锁版本号',
    del_flag            TINYINT(1)         DEFAULT 0 NOT NULL COMMENT '删除标记',
    create_by           VARCHAR(64)        DEFAULT '' COMMENT '创建人',
    create_time         DATETIME           DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by           VARCHAR(64)        DEFAULT '' COMMENT '更新人',
    update_time         DATETIME           DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',

    PRIMARY KEY (id),
    UNIQUE INDEX idx_order_no (production_order_no),
    INDEX idx_team_delivery (team_code, delivery_date)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  AUTO_INCREMENT = 100000 COMMENT ='定制核价单';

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
