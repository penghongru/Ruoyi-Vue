-- ----------------------------
-- 1、产品表
-- ----------------------------
drop table if exists cy_product;
create table cy_product
(
    id           bigint(20)   not null auto_increment comment 'ID',
    product_name varchar(64)  not null default '' comment '产品名称',
    spec_modal   varchar(512) not null default '' comment '产品规格模版',
    spec_name    varchar(64)  not null default '' comment '产品规格名称',
    create_by    varchar(64)           default '' comment '创建者',
    create_time  datetime comment '创建时间',
    update_by    varchar(64)           default '' comment '更新者',
    update_time  datetime comment '更新时间',
    remark       varchar(500)          default null comment '备注',
    primary key (id)
) engine = innodb comment = '产品表';
