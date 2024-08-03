package com.ruoyi.common.constant;

import java.util.Locale;
import io.jsonwebtoken.Claims;

/**
 * 通用常量信息
 *
 * @author ruoyi
 */
public class Constants
{
    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";

    /**
     * 系统语言
     */
    public static final Locale DEFAULT_LOCALE = Locale.SIMPLIFIED_CHINESE;

    /**
     * www主域
     */
    public static final String WWW = "www.";

    /**
     * http请求
     */
    public static final String HTTP = "http://";

    /**
     * https请求
     */
    public static final String HTTPS = "https://";

    /**
     * 通用成功标识
     */
    public static final String SUCCESS = "0";

    /**
     * 通用失败标识
     */
    public static final String FAIL = "1";

    /**
     * 登录成功
     */
    public static final String LOGIN_SUCCESS = "Success";

    /**
     * 注销
     */
    public static final String LOGOUT = "Logout";

    /**
     * 注册
     */
    public static final String REGISTER = "Register";

    /**
     * 登录失败
     */
    public static final String LOGIN_FAIL = "Error";

    /**
     * 所有权限标识
     */
    public static final String ALL_PERMISSION = "*:*:*";

    /**
     * 管理员角色权限标识
     */
    public static final String SUPER_ADMIN = "admin";

    /**
     * 角色权限分隔符
     */
    public static final String ROLE_DELIMETER = ",";

    /**
     * 权限标识分隔符
     */
    public static final String PERMISSION_DELIMETER = ",";

    /**
     * 验证码有效期（分钟）
     */
    public static final Integer CAPTCHA_EXPIRATION = 2;

    /**
     * 令牌
     */
    public static final String TOKEN = "token";

    /**
     * 令牌前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";

    /**
     * 令牌前缀
     */
    public static final String LOGIN_USER_KEY = "login_user_key";

    /**
     * 用户ID
     */
    public static final String JWT_USERID = "userid";

    /**
     * 用户名称
     */
    public static final String JWT_USERNAME = Claims.SUBJECT;

    /**
     * 用户头像
     */
    public static final String JWT_AVATAR = "avatar";

    /**
     * 创建时间
     */
    public static final String JWT_CREATED = "created";

    /**
     * 用户权限
     */
    public static final String JWT_AUTHORITIES = "authorities";

    /**
     * 资源映射路径 前缀
     */
    public static final String RESOURCE_PREFIX = "/profile";

    /**
     * RMI 远程方法调用
     */
    public static final String LOOKUP_RMI = "rmi:";

    /**
     * LDAP 远程方法调用
     */
    public static final String LOOKUP_LDAP = "ldap:";

    /**
     * LDAPS 远程方法调用
     */
    public static final String LOOKUP_LDAPS = "ldaps:";

    /**
     * 自动识别json对象白名单配置（仅允许解析的包名，范围越小越安全）
     */
    public static final String[] JSON_WHITELIST_STR = { "org.springframework", "com.ruoyi" };

    /**
     * 定时任务白名单配置（仅允许访问的包名，如其他需要可以自行添加）
     */
    public static final String[] JOB_WHITELIST_STR = {"com.ruoyi.quartz.task", "com.ruoyi.business.schedule"};

    /**
     * 定时任务违规的字符
     */
    public static final String[] JOB_ERROR_STR = { "java.net.URL", "javax.naming.InitialContext", "org.yaml.snakeyaml",
            "org.springframework", "org.apache", "com.ruoyi.common.utils.file", "com.ruoyi.common.config", "com.ruoyi.generator" };
    /**
     * C端用户类型
     */
    public static final String USER_CUSTOMER_TYPE = "01";
    /**
     * 投票自动增长
     */
    public static final String NOTE_AUTO_INCREASE = "Y";
    /**
     * 选手真实投票数
     */
    public static final String PLAYER_REAL_NOTE = "player_real_note_%s_%s";
    /**
     * 选手总钻石
     */
    public static final String PLAYER_TOTAL_DIAMOND = "player_total_diamond_%s_%s";
    /**
     * 选手今日钻石
     */
    public static final String PLAYER_TODAY_NOTE = "player_today_note_%s_%s_%s";
    /**
     * 投票活动总投票数
     */
    public static final String NOTE_REAL_NOTE = "note_real_note_%s";
    /**
     * 投票活动总钻石数
     */
    public static final String NOTE_TOTAL_DIAMOND = "note_total_diamond_%s";
    /**
     * 投票活动今日钻石数
     */
    public static final String NOTE_TODAY_DIAMOND = "note_today_diamond_%s_%s";
    /**
     * 投票活动今日投票
     */
    public static final String NOTE_TODAY_NOTE = "note_today_note_%s_%s";
    /**
     * 投票活动虚构投票
     */
    public static final String NOTE_FAKE_NOTE = "note_fake_note_%s";
    /**
     * 用户活动投票数量
     */
    public static final String USER_NOTE_COUNT = "user_note_count_%s_%s";
    /**
     * 用户每日活动投票数量
     */
    public static final String USER_DAY_NOTE_COUNT = "user_day_note_count_%s_%s_%s";
    /**
     * 用户对选手的投票数量
     */
    public static final String USER_PLAY_NOTE_COUNT = "user_player_note_count_%s_%s_%s";
    public static final String PLAYER_TODAY_DIAMOND = "player_today_diamond_%s_%s_%s";
}
