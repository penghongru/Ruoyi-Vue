# 客户表 ----------------------------------------------------------------------------------------------------------------
drop table if exists hki_customer;
create table hki_customer
(
    customer_id   bigint(20) not null auto_increment comment '客户id',
    open_id       varchar(126) comment '微信openId',
    union_id      varchar(126) comment '微信unionId',
    customer_name varchar(32) default '' comment '客户名称',
    licence_type  varchar(16) default '0' comment '证件类型',
    licence       varchar(64) default '' comment '证件号码',
    phone         varchar(32) default '' comment '手机号码',
    email         varchar(64) default '' comment '电子邮箱',
    create_by     varchar(64) default '' comment '创建者',
    create_time   datetime comment '创建时间',
    update_by     varchar(64) default '' comment '更新者',
    update_time   datetime comment '更新时间',
    primary key (customer_id)
) engine = innodb
  auto_increment = 1000000 comment = '客户表';
# ----------------------------------------------------------------------------------------------------------------------
# 车辆表 ----------------------------------------------------------------------------------------------------------------
drop table if exists hki_car;
create table hki_car
(
    car_id                bigint(20) not null auto_increment comment '车辆id',
    customer_id           bigint(20) not null comment '客户id',
    number_plate          varchar(32) default '' comment '车牌号',
    frame_number          varchar(32) default '' comment '车架号',
    engine_number         varchar(32) default '' comment '发动机号',
    seats_number          int(16)     default 0 comment '核定座位数',
    load_quality          varchar(32) default '0.0' comment '核定载质量',
    displacement          varchar(32) default '0.0' comment '排量',
    power                 varchar(32) default '0' comment '功率',
    driving_license_owner varchar(16) default '' comment '行驶证车主',
    create_by             varchar(64) default '' comment '创建者',
    create_time           datetime comment '创建时间',
    update_by             varchar(64) default '' comment '更新者',
    update_time           datetime comment '更新时间',
    primary key (car_id)
) engine = innodb
  auto_increment = 1000000 comment = '车辆表';
# ----------------------------------------------------------------------------------------------------------------------
# 保单表 ----------------------------------------------------------------------------------------------------------------
drop table if exists hki_policy;
create table hki_policy
(
    policy_id              bigint(20) not null auto_increment comment '保单id',
    policy_brand           varchar(64)  default '' comment '保险品牌',
    policy_type            varchar(16)  default '' comment '保险类型',
    policy_number          varchar(64)  default '' comment '保险单号',
    policy_name            varchar(32)  default '' comment '投保人姓名',
    policy_licence_type    varchar(16)  default '' comment '投保人证件类型',
    policy_licence         varchar(64)  default '' comment '投保人证件号码',
    policy_phone           varchar(32)  default '' comment '投保人手机号码',
    insured_name           varchar(32)  default '' comment '被保险人姓名',
    insured_address        varchar(255) default '' comment '被保险人地址',
    insured_contract       varchar(32)  default '' comment '被保险人联系人',
    insured_contract_phone varchar(32)  default '' comment '被保险人联系人电话',
    insured_licence_type   varchar(16)  default '' comment '被保险人证件类型',
    insured_licence        varchar(64)  default '' comment '被保险人证件号码',
    scheme_name            varchar(64)  default '' comment '方案名称',
    buy_copies             int(16)      default 0 comment '购买份数',
    brand_model            varchar(64)  default '' comment '厂牌型号',
    plate_number           varchar(32)  default '' comment '车牌号',
    frame_number           varchar(64)  default '' comment '车架号',
    engine_number          varchar(64)  default '' comment '发动机号',
    seats_number           int(16)      default 0 comment '核定座位数',
    load_quality           varchar(32)  default '0.0' comment '核定载质量',
    displacement           varchar(32)  default '0.0' comment '排量',
    power                  varchar(32)  default '0' comment '功率',
    driving_license_owner  varchar(16)  default '' comment '行驶证车主',
    registration_date      datetime comment '初次登记日期',
    vehicle_usage_nature   varchar(16)  default '' comment '车辆使用性质',
    properties             varchar(16)  default '' comment '所属性质',
    motor_vehicle_type     varchar(16)  default '' comment '机动车种类',
    drive_area             varchar(16)  default '' comment '中国境内',
    new_car_purchase_price varchar(16)  default '' comment '新车购置价',
    driver_1               varchar(16)  default '' comment '驾驶员一姓名',
    driver_1_licence       varchar(32)  default '' comment '驾驶员一驾驶证号',
    driver_1_register_date datetime comment '驾驶人一初次领取驾驶证时间',
    driver_1_allow_type    varchar(16)  default '' comment '驾驶人一准架车型',
    driver_1_gender        varchar(8)   default '' comment '驾驶人一性别',
    driver_1_birthday      datetime comment '驾驶人一出生年月',
    driver_2               varchar(16)  default '' comment '驾驶员二姓名',
    driver_2_licence       varchar(32)  default '' comment '驾驶员二驾驶证号',
    driver_2_register_date datetime comment '驾驶人二初次领取驾驶证时间',
    driver_2_allow_type    varchar(16)  default '' comment '驾驶人二准架车型',
    driver_2_gender        varchar(8)   default '' comment '驾驶人二性别',
    driver_2_birthday      datetime comment '驾驶人二出生年月',
    social_security        varchar(8)   default '否' comment '是否有社保',
    beneficiary_type       varchar(16)  default '' comment '受益人类型',
    policy_start_time      datetime comment '保险开始时间',
    policy_end_time        datetime comment '保险截止时间',
    absolute_deductible    varchar(16)  default '' comment '绝对免赔额',
    insurance_fee          varchar(16)  default '' comment '保险费用(合计)',
    tax                    varchar(16)  default '' comment '税额',
    relief_fund            varchar(8)   default '' comment '救助基金(1.0%)',
    dispute_resolution     varchar(16)  default '' comment '争议解决方式',
    charge_confirm_time    datetime comment '收费确认时间',
    insurance_time         datetime comment '保单生成时间/投保确认时间',
    policy_printing_time   datetime comment '保单打印时间',
    bank_serial_number     varchar(32)  default '' comment '银行流水号',
    salesman               varchar(16)  default '' comment '业务员姓名',
    salesman_licence       varchar(128) default '' comment '业务员执业证编码',
    sign_company           varchar(64)  default '' comment '中介机构名称/代理人/签单公司名称',
    sign_company_post_code varchar(32)  default '' comment '公司邮编',
    sign_company_tel       varchar(32)  default '' comment '公司电话/服务电话',
    sign_company_address   varchar(255) default '' comment '签单公司地址',
    confirm_name           varchar(16)  default '' comment '核保人员',
    confirm_date           datetime comment '核保时间',
    bill_name              varchar(16)  default '' comment '制单人员',
    bill_date              datetime comment '制单时间',
    handle_name            varchar(16)  default '' comment '经办人员',
    sign_date              datetime comment '签单日期',
    curb_weight            varchar(16)  default '' comment '整备质量',
    tax_number             varchar(64)  default '' comment '纳税人识别号',
    payable_current        varchar(16)  default '' comment '当年应缴',
    payable_pass           varchar(16)  default '' comment '往年补缴',
    late_payment           varchar(16)  default '' comment '滞纳金',
    travel_tax             varchar(16)  default '' comment '车船税代缴合计',
    tax_certificate        varchar(64)  default '' comment '完税证明号(减免税证明号)',
    tax_authorities        varchar(128) default '' comment '开具税务机关',
    create_by              varchar(64)  default '' comment '创建者',
    create_time            datetime comment '创建时间',
    update_by              varchar(64)  default '' comment '更新者',
    update_time            datetime comment '更新时间',
    primary key (policy_id)
) engine = innodb
  auto_increment = 1000000 comment = '保单表';
# ----------------------------------------------------------------------------------------------------------------------
# 入境表 ----------------------------------------------------------------------------------------------------------------
drop table if exists hki_entry;
create table hki_entry
(
    entry_id        bigint(20) not null auto_increment comment '入境id',
    customer_id     bigint(20) not null comment '客户id',
    customer_name   varchar(64) comment '客户名称',
    customer_phone  varchar(64) comment '手机号码',
    number_plate    varchar(32) default '' comment '车牌号',
    entry_date      datetime comment '入境日期',
    leave_date      datetime comment '离境日期',
    check_status    varchar(16) default '' comment '验车状态',
    policy_status   varchar(16) default '' comment '保险状态',
    policy_number   varchar(64) default '' comment '保单号',
    policy_end_date datetime comment '保险截止日期',
    next_check_date datetime comment '下次验单日期',
    create_by       varchar(64) default '' comment '创建者',
    create_time     datetime comment '创建时间',
    update_by       varchar(64) default '' comment '更新者',
    update_time     datetime comment '更新时间',
    primary key (entry_id)
) engine = innodb
  auto_increment = 1000000 comment = '入境表';
# ----------------------------------------------------------------------------------------------------------------------