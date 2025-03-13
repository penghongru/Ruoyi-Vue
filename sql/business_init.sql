drop table if exists b_template;
create table b_template
(
    id          bigint unsigned auto_increment comment '编号',
    code        varchar(64) unique default date_format(current_timestamp,'%Y%m%d%H%i%s%f') not null comment '编码',
    status      varchar(32)        default '' comment '状态',
    remark      text comment '备注',
    metadata    json comment '拓展元数据',
    tenant_id   varchar(64)        default null comment '租户id',
    version     bigint unsigned    default 0 comment '乐观锁版本号',
    del_flag    char(1)            default '0'               not null comment '删除标记: 0-正常;2-删除',
    create_by   varchar(64)        default '' comment '创建人',
    create_time datetime           default current_timestamp comment '创建时间',
    update_by   varchar(64)        default '' comment '更新人',
    update_time datetime           default current_timestamp on update current_timestamp comment '更新时间',
    index idx_code (code),
    primary key (id)
) engine = innodb
  default charset = utf8mb4
  auto_increment = 200 comment = '数据库基础表';