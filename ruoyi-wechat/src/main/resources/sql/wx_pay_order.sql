-- ----------------------------
-- 微信支付订单表
-- ----------------------------
create table wx_pay_order
(
  order_id        varchar(32)     not null                   comment '订单ID',
  transaction_id  varchar(32)     default ''                 comment '微信支付订单号',
  out_trade_no    varchar(32)     not null                   comment '商户订单号',
  body            varchar(128)    default ''                 comment '商品描述',
  detail          varchar(512)    default ''                 comment '商品详情',
  total_fee       int(11)         default 0                  comment '订单金额（分）',
  pay_status      tinyint(1)      default 0                  comment '支付状态（0：未支付，1：支付成功，2：支付失败，3：已退款）',
  pay_time        varchar(19)     default ''                 comment '支付时间',
  openid          varchar(64)     default ''                 comment '微信openid',
  user_id         bigint(20)      default null               comment '用户ID',
  pay_from        tinyint(1)      default 0                  comment '支付来源（0：公众号支付，1：小程序支付，2：H5支付，3：NATIVE支付）',
  notify_status   tinyint(1)      default 0                  comment '回调状态（0：未回调，1：已回调）',
  notify_time     varchar(19)     default ''                 comment '回调时间',
  create_by       varchar(64)     default ''                 comment '创建者',
  create_time     datetime                                   comment '创建时间',
  update_by       varchar(64)     default ''                 comment '更新者',
  update_time     datetime                                   comment '更新时间',
  remark          varchar(500)    default null               comment '备注',
  primary key (order_id),
  unique (out_trade_no)
) engine=innodb comment = '微信支付订单表'; 