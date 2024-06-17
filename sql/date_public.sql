#-------------------------------- 活动表 ----------------------------------------------------------------------------------------------------
drop table if exists dp_activity;
create table dp_activity
(
    activity_id bigint(20)   not null auto_increment comment '活动id',
    title       varchar(256) not null comment '活动标题',
    start_date  datetime     not null comment '活动开始时间',
    end_date    datetime     not null comment '活动结束时间',
    address     varchar(512) comment '活动地址',
    phone       varchar(32) comment '咨询手机',
    wechat      varchar(32) comment '微信',
    male_fee    double      default 0.0 comment '男士费用',
    female_fee  double      default 0.0 comment '女士费用',
    content     longblob     not null comment '活动内',
    type        varchar(8) comment '活动类型',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (activity_id)
) engine = innodb
  auto_increment = 1000000 comment = '活动表';
#--------------------------------------------------------------------------------------------------------------------------------------------
#-------------------------------- 活动-用户关系表 ----------------------------------------------------------------------------------------------
drop table if exists dp_rel_customer_activity;
create table dp_rel_customer_activity
(
    rel_id bigint(20) not null auto_increment comment '报名id',
    activity_id bigint(20) not null comment '活动id',
    user_id     bigint(20) not null comment '用户id',
    name varchar(32) comment '用户名',
    activity_name varchar(32) comment '活动名',
    sex varchar(4) comment '性别',
    phone varchar(32) comment '手机号码',
    licence varchar(32) comment '身份证',
    marry varchar(4) comment '婚姻状况',
    wechat varchar(32) comment '微信',
    qq varchar(32) comment 'qq',
    job varchar(32) comment '工作',
    edu varchar(4) comment '学历',
    height varchar(16) comment '身高',
    status varchar(4) comment '报名状态',
    fee varchar(32) comment '报名费用',
    sign varchar(4) comment '是否签到',
    create_by   varchar(64) default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64) default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (rel_id)
) engine = innodb
  auto_increment = 1000000 comment = '活动-用户关系表';
#--------------------------------------------------------------------------------------------------------------------------------------------