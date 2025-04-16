-- ----------------------------
-- 微信用户表
-- ----------------------------
drop table if exists wx_user;
create table wx_user
(
  user_id         bigint(20)      not null                   comment '用户ID',
  openid          varchar(64)     not null                   comment '微信openid',
  union_id         varchar(64)     default ''                 comment '微信unionid',
  nickname        varchar(50)     default ''                 comment '昵称',
  sex             tinyint(1)      default 0                  comment '性别（0：未知，1：男，2：女）',
  head_img_url      varchar(256)    default ''                 comment '头像',
  country         varchar(32)     default ''                 comment '国家',
  province        varchar(32)     default ''                 comment '省份',
  city            varchar(32)     default ''                 comment '城市',
  language        varchar(16)     default ''                 comment '语言',
  subscribe       tinyint(1)      default 0                  comment '是否关注公众号（0：未关注，1：已关注）',
  subscribe_time  bigint(20)      default 0                  comment '关注时间',
  source          tinyint(1)      default 0                  comment '来源（0：公众号，1：小程序）',
  bind_status     tinyint(1)      default 0                  comment '绑定状态（0：未绑定，1：已绑定）',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (user_id),
  unique (openid)
) engine=innodb comment = '微信用户表'; 