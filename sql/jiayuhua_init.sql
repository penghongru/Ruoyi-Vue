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
insert into jiayuhua_delivery_area (name,create_by,update_by)
values ('广东东莞','admin','admin')