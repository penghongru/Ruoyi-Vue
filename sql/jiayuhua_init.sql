-- ----------------------------
-- 1、送货区域表
-- ----------------------------
drop table if exists jiayuhua_delivery_area;
create table jiayuhua_delivery_area
(
    id          bigint(20)   not null auto_increment comment '主键id',
    name        varchar(128) not null default '' comment '名称',
    create_by   varchar(64)  not null default '' comment '创建者',
    create_time datetime     not null default current_timestamp comment '创建时间',
    update_by   varchar(64)  not null default '' comment '更新者',
    update_time datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '送货区域表';

-- ----------------------------
-- 初始化-送货区域表
-- ----------------------------
insert into jiayuhua_delivery_area (name, create_by, update_by)
values ('广东东莞', 'admin', 'admin');

-- ----------------------------
-- 2、品名表
-- ----------------------------
drop table if exists jiayuhua_product_name;
create table jiayuhua_product_name
(
    id          bigint(20)   not null auto_increment comment '主键id',
    name        varchar(128) not null default '' comment '品名',
    unit        varchar(128) not null default '' comment '单位',
    create_by   varchar(64)  not null default '' comment '创建者',
    create_time datetime     not null default current_timestamp comment '创建时间',
    update_by   varchar(64)  not null default '' comment '更新者',
    update_time datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '品名表';

-- ----------------------------
-- 初始化-品名表
-- ----------------------------
insert into jiayuhua_product_name (name, unit, create_by, update_by)
values ('花生', '斤', 'admin', 'admin'),
       ('玉米', '个', 'admin', 'admin'),
       ('葵花籽', '吨', 'admin', 'admin');
-- ----------------------------
-- 3、销售区域表
-- ----------------------------
drop table if exists jiayuhua_sales_area;
create table jiayuhua_sales_area
(
    id          bigint(20)   not null auto_increment comment '主键id',
    port_name   varchar(128) not null default '' comment '港口名称',
    address     varchar(255) not null default '' comment '地址',
    principal   bigint(20)   not null comment '负责人ID',
    principal_name   varchar(255)   not null comment '负责人名称',
    create_by   varchar(64)  not null default '' comment '创建者',
    create_time datetime     not null default current_timestamp comment '创建时间',
    update_by   varchar(64)  not null default '' comment '更新者',
    update_time datetime     not null default current_timestamp comment '更新时间',
    primary key (id)
) engine = innodb
  auto_increment = 1000000 comment = '销售区域表';

-- ----------------------------
-- 初始化-品名表
-- ----------------------------
insert into jiayuhua_sales_area (port_name, address, principal,principal_name, create_by, update_by)
VALUES ('天津港','天津市北辰区',1,'admin','admin','admin'),
       ('惠州港','惠州市大亚湾',1,'admin','admin','admin'),
       ('上海港','上海市普陀区',1,'admin','admin','admin');