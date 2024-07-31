#-------------------------------- 投票表 ----------------------------------------------------------------------------------------------------
drop table if exists tn_note;
create table tn_note
(
    note_id                   bigint(20) not null auto_increment comment '投票id',
    banner                    longtext comment '轮播图',
    title                     varchar(128) default '' comment '标题',
    join_start_date           datetime comment '报名开始时间',
    join_end_date             datetime comment '报名结束时间',
    note_start_date           datetime comment '投票开始时间',
    note_end_date             datetime comment '投票结束时间',
    person_note_max_count     double       default 0.0 comment '每人最多投票数量',
    person_day_note_max_count double       default 0.0 comment '每人每天最多投票数量',
    person_one_note_max_count double       default 0.0 comment '每人对一选手最多投票数量',
    need_sure                 varchar(4)   default '0' comment '报名是否需要审核: 0-不需要;1-需要',
    notice                    varchar(512) default '' comment '公告内容',
    introduce                 longtext comment '投票内容介绍',
    prize_set                 longtext comment '奖品设置',
    remark                    varchar(512) default '' comment '备注',
    sort_weight               double       default 0.0 comment '排序权重',
    is_auto                   varchar(4)   default '0' comment '是否自动增长: 0-不自动;1-自动',
    is_visible                varchar(4)   default '1' comment '是否可访问: 0-可访问;1-不可访问',
    business_id               bigint(20) comment '业务员ID',
    business_name             varchar(64) comment '业务员名称',
    record_id                 bigint(20) comment '录单员ID',
    record_name               varchar(64) comment '录单员名称',
    create_by                 varchar(64)  default '' comment '创建者',
    create_time               datetime comment '创建时间',
    update_by                 varchar(64)  default '' comment '更新者',
    update_time               datetime comment '更新时间',
    primary key (note_id)
) engine = innodb
  auto_increment = 0 comment = '投票表';
#--------------------------------------------------------------------------------------------------------------------------------------------
#-------------------------------- 选手表 ----------------------------------------------------------------------------------------------------
drop table if exists tn_player;
create table tn_player
(
    player_id   bigint(20) not null auto_increment comment '选手id',
    note_id     bigint(20) not null comment '投票id',
    player_name varchar(128) default '' comment '选手名称',
    contract    varchar(32)  default '' comment '联系方式',
    face        longtext comment '选手图片',
    introduce   longtext comment '选手介绍',
    remark      varchar(512) default '' comment '备注',
    status      varchar(4)   default '0' comment '选手状态: 0-正常;1-取消投票资格;2-禁止钻石投票;3-禁止普通投票',
    fake_note   double       default 0.0 comment '虚构投票',
    create_by   varchar(64)  default '' comment '创建者',
    create_time datetime comment '创建时间',
    update_by   varchar(64)  default '' comment '更新者',
    update_time datetime comment '更新时间',
    primary key (player_id)
) engine = innodb
  auto_increment = 0 comment = '选手表';
#--------------------------------------------------------------------------------------------------------------------------------------------
#-------------------------------- 投票记录表 ----------------------------------------------------------------------------------------------------
drop table if exists tn_note_record;
create table tn_note_record
(
    record_id       bigint(20) not null auto_increment comment '记录id',
    player_id       bigint(20) not null comment '选手id',
    note_id         bigint(20) not null comment '投票id',
    customer_id     bigint(20) not null comment '用户id',
    player_name     varchar(128) default '' comment '选手名称',
    note_name       varchar(128) default '' comment '投票名称',
    diamond_count   double       default 0.0 comment '钻石',
    wechat_order_id varchar(128) default '' comment '微信订单号',
    ip              varchar(32)  default '' comment 'IP',
    status          varchar(4)   default '0' comment '支付状态: 0-未支付;1-已支付',
    create_by       varchar(64)  default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64)  default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (record_id)
) engine = innodb
  auto_increment = 0 comment = '投票记录表';
#--------------------------------------------------------------------------------------------------------------------------------------------
#-------------------------------- 投诉表 ----------------------------------------------------------------------------------------------------
drop table if exists tn_suggestion;
create table tn_suggestion
(
    suggestion_id bigint(20) not null auto_increment comment '投诉id',
    contract      varchar(64) default '' comment '联系方式',
    content       longtext comment '投诉内容',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (suggestion_id)
) engine = innodb
  auto_increment = 0 comment = '投诉表';
#--------------------------------------------------------------------------------------------------------------------------------------------
