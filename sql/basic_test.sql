drop table if exists basic_test;
create table basic_test
(
    test_id     bigint(20)  not null auto_increment comment '主键ID',
    value_char  varchar(64)  default '' comment '文本类型',
    value_blob  blob comment '父文本类型',
    value_int   bigint(20)   default 0 comment '数值类型',
    remark      varchar(500) default '' comment '备注',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (test_id)
) engine = innodb
  auto_increment = 1000000 comment = '测试表';