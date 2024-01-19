# 渠道-------------------------------------------------------------------------------------------------------------------
drop table if exists bm_channel;
create table bm_channel
(
    channel_id       bigint(20) not null auto_increment comment '渠道ID',
    channel_name     varchar(128) default '' comment '渠道名称',
    channel_owner    varchar(256) default '' comment '渠道联系人',
    channel_contract varchar(256) default '' comment '渠道联系方式',
    remark           blob comment '备注',
    create_by        varchar(64)  default '' comment '创建者',
    create_time      datetime comment '创建时间',
    update_by        varchar(64)  default '' comment '更新者',
    update_time      datetime comment '更新时间',
    primary key (channel_id)
) engine = innodb
  auto_increment = 1000000 comment = '渠道表';
# ----------------------------------------------------------------------------------------------------------------------
# 项目-------------------------------------------------------------------------------------------------------------------
drop table if exists bm_project;
create table bm_project
(
    project_id     bigint(20)  not null auto_increment comment '项目ID',
    channel_id     bigint(20)  not null comment '渠道ID',
    channel_name   varchar(64) not null comment '渠道名称',
    project_name   varchar(128) default '' comment '项目名称',
    project_type   varchar(64)  default '0' comment '项目类型',
    project_status varchar(64)  default '0' comment '项目状态',
    budget         float        default 0.0 comment '预算',
    work_day       int          default 0 comment '项目期限',
    start_date     datetime comment '开始时间',
    deliver_date   datetime comment '交付时间',
    end_date       datetime comment '实际结束时间',
    remark         blob comment '备注',
    create_by      varchar(64)  default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64)  default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (project_id)
) engine = innodb
  auto_increment = 1000000 comment = '项目表';
# ----------------------------------------------------------------------------------------------------------------------
# 款项-------------------------------------------------------------------------------------------------------------------
drop table if exists bm_payment;
create table bm_payment
(
    payment_id     bigint(20) not null auto_increment comment '款项ID',
    project_id     bigint(20) not null comment '项目ID',
    payment_type   varchar(64) default '0' comment '款项类型',
    amount         float       default 0.0 comment '款项金额',
    payment_status varchar(64) default '0' comment '款项状态',
    create_by      varchar(64) default '' comment '创建者',
    create_time    datetime comment '创建时间',
    update_by      varchar(64) default '' comment '更新者',
    update_time    datetime comment '更新时间',
    primary key (payment_id)
) engine = innodb
  auto_increment = 1000000 comment = '款项表';
# ----------------------------------------------------------------------------------------------------------------------
# 参与者-----------------------------------------------------------------------------------------------------------------
drop table if exists bm_partner;
create table bm_partner
(
    partner_id    bigint(20)  not null auto_increment comment '参与者ID',
    project_id    bigint(20)  not null comment '项目ID',
    user_id       bigint(20)  not null comment '用户ID',
    user_name     varchar(64) not null comment '用户名称',
    partner_type  varchar(64) default '0' comment '参与者类型',
    allocate_type varchar(64) default '0' comment '分成方式',
    allocate      varchar(64) default '0' comment '分配值',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (partner_id)
) engine = innodb
  auto_increment = 1000000 comment = '参与者表';
# ----------------------------------------------------------------------------------------------------------------------