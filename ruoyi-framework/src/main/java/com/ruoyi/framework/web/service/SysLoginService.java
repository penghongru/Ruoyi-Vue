package com.ruoyi.framework.web.service;

import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.domain.model.RegisterBody;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.exception.user.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.MessageUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.framework.manager.AsyncManager;
import com.ruoyi.framework.manager.factory.AsyncFactory;
import com.ruoyi.framework.security.context.AuthenticationContextHolder;
import com.ruoyi.framework.utils.WxAuthLoginUtils;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Stream;

/**
 * 登录校验方法
 *
 * @author ruoyi
 */
@Component
public class SysLoginService {
    private static final Logger LOGGER = LoggerFactory.getLogger(SysLoginService.class);

    @Autowired
    private TokenService tokenService;

    @Resource
    private AuthenticationManager authenticationManager;

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysConfigService configService;

    @Resource
    private ISysConfigService sysConfigService;
    @Autowired
    private SysRegisterService registerService;

    public String login(String username, String password, String code, String uuid) {
        return login(username, password, code, uuid, "0");
    }

    /**
     * 登录验证
     *
     * @param username 用户名
     * @param password 密码
     * @param code     验证码
     * @param uuid     唯一标识
     * @return 结果
     */
    public String login(String username, String password, String code, String uuid, String userType) {
        if ("0".equals(userType)) {
            // 验证码校验
            validateCaptcha(username, code, uuid);
            // 登录前置校验
            loginPreCheck(username, password);
        }
        // 用户验证
        Authentication authentication = null;
        try {
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, password);
            AuthenticationContextHolder.setContext(authenticationToken);
            // 该方法会去调用UserDetailsServiceImpl.loadUserByUsername
            authentication = authenticationManager.authenticate(authenticationToken);
        } catch (Exception e) {
            if (e instanceof BadCredentialsException) {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
                throw new UserPasswordNotMatchException();
            } else {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, e.getMessage()));
                throw new ServiceException(e.getMessage());
            }
        } finally {
            AuthenticationContextHolder.clearContext();
        }
        AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        recordLoginInfo(loginUser.getUserId());
        // 生成token
        return tokenService.createToken(loginUser);
    }

    /**
     * 校验验证码
     *
     * @param username 用户名
     * @param code     验证码
     * @param uuid     唯一标识
     * @return 结果
     */
    public void validateCaptcha(String username, String code, String uuid) {
        boolean captchaEnabled = configService.selectCaptchaEnabled();
        if (captchaEnabled) {
            String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + StringUtils.nvl(uuid, "");
            String captcha = redisCache.getCacheObject(verifyKey);
            redisCache.deleteObject(verifyKey);
            if (captcha == null) {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.expire")));
                throw new CaptchaExpireException();
            }
            if (!code.equalsIgnoreCase(captcha)) {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.jcaptcha.error")));
                throw new CaptchaException();
            }
        }
    }

    /**
     * 登录前置校验
     *
     * @param username 用户名
     * @param password 用户密码
     */
    public void loginPreCheck(String username, String password) {
        // 用户名或密码为空 错误
        if (StringUtils.isEmpty(username) || StringUtils.isEmpty(password)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("not.null")));
            throw new UserNotExistsException();
        }
        LOGGER.error("password: {}", password);
        // 密码如果不在指定范围内 错误
        if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
                || password.length() > UserConstants.PASSWORD_MAX_LENGTH) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
            throw new UserPasswordNotMatchException();
        }
        // 用户名不在指定范围内 错误
        if (username.length() < UserConstants.USERNAME_MIN_LENGTH
                || username.length() > UserConstants.USERNAME_MAX_LENGTH) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("user.password.not.match")));
            throw new UserPasswordNotMatchException();
        }
        // IP黑名单校验
        String blackStr = configService.selectConfigByKey("sys.login.blackIPList");
        if (IpUtils.isMatchedIp(blackStr, IpUtils.getIpAddr())) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(username, Constants.LOGIN_FAIL, MessageUtils.message("login.blocked")));
            throw new BlackListException();
        }
    }

    /**
     * 记录登录信息
     *
     * @param userId 用户ID
     */
    public void recordLoginInfo(Long userId) {
        SysUser sysUser = new SysUser();
        sysUser.setUserId(userId);
        sysUser.setLoginIp(IpUtils.getIpAddr());
        sysUser.setLoginDate(DateUtils.getNowDate());
        userService.updateUserProfile(sysUser);
    }

    @Transactional
    public String loginByWxPhone(LoginBody loginBody) {
        String phone = getWxUserPhone(loginBody.getWxPhoneCode());
        SysUser userQuery = new SysUser();
        userQuery.setPhonenumber(phone);
        SysUser sysUser = Optional.ofNullable(userService.selectUserList(userQuery))
                .map(Collection::stream)
                .orElse(Stream.empty())
                .findFirst()
                .orElseGet(() -> registerUserByPhone(loginBody, phone));
        return login(sysUser.getUserName(), sysUser.getPassword(), loginBody.getCode(),
                loginBody.getUuid());
    }

    @Transactional
    public SysUser registerUserByPhone(LoginBody loginBody, String phone) {
        RegisterBody registerBody = new RegisterBody();
        registerBody.setUsername("用户_" + UUID.fastUUID());
        registerBody.setPassword(UUID.fastUUID().toString());
        BeanUtils.copyBeanProp(registerBody, loginBody);
        registerService.register(registerBody);
        SysUser user = userService.selectUserByUserName(registerBody.getUsername());
        user.setPhonenumber(phone);
        userService.updateUser(user);
        return user;
    }


    public String getWxUserPhone(String code) {
        String appId = sysConfigService.selectConfigByKey("wx.app_id");
        String appSecret = sysConfigService.selectConfigByKey("wx.app_secret");

        WxAuthLoginUtils wxAuthLoginUtils = new WxAuthLoginUtils();
        String wxAccessToken = wxAuthLoginUtils.getWxAccessToken(appId, appSecret);

        if (wxAccessToken.equals("error")) {
            throw new ServiceException("获取Access_Token失败");
        }

        String phone = wxAuthLoginUtils.getWxUserPhone(wxAccessToken, code);
        if (phone.equals("error")) {
            throw new ServiceException("授权获取手机号码失败");
        }
        return phone;
    }

    public Map<String, String> getUserPhoneByPublic(String code) {
        String appId = sysConfigService.selectConfigByKey("wx.app_id");
        String appSecret = sysConfigService.selectConfigByKey("wx.app_secret");

        WxAuthLoginUtils wxAuthLoginUtils = new WxAuthLoginUtils();
        Map<String, String> wxPublicAccessToken = wxAuthLoginUtils.getWxPublicAccessToken(appId, appSecret, code);

        if (wxPublicAccessToken.isEmpty()) {
            throw new ServiceException("获取Access_Token失败");
        }

        Map<String, String> result = wxAuthLoginUtils.getWxUserPhoneByPublic(wxPublicAccessToken, code);
        if (result.isEmpty()) {
            throw new ServiceException("授权获取手机号码失败");
        }
        return result;

    }

    public String loginByPublic(LoginBody loginBody) {
        Map<String, String> userPhoneByPublic = getUserPhoneByPublic(loginBody.getWxPhoneCode());
        SysUser sysUser = userService.selectUserByOpenId(userPhoneByPublic.get("openid"));
        if (Objects.isNull(sysUser)) {
            sysUser = registerUserByPublic(userPhoneByPublic);
            return login(sysUser.getUserName(), sysUser.getPassword(), loginBody.getCode(),
                    loginBody.getUuid(), loginBody.getUserType());
        } else {
            LoginUser user = new LoginUser();
            user.setLoginTime(System.currentTimeMillis());
            user.setUser(sysUser);
            user.setUserId(sysUser.getUserId());
            return tokenService.createToken(user);
        }
    }


    public SysUser registerUserByPublic(Map<String, String> userPhoneByPublic) {
        RegisterBody registerBody = new RegisterBody();
        registerBody.setUsername("user_" + getRandomString(13));
        registerBody.setPassword(getRandomString(8));
        String register = registerService.register(registerBody);
        LOGGER.error("register: {}", register);
        SysUser user = userService.selectUserByUserName(registerBody.getUsername());
        user.setNickName(userPhoneByPublic.get("nickname"));
        user.setSex(userPhoneByPublic.get("sex"));
        user.setWxOpenId(userPhoneByPublic.get("openid"));
        userService.updateUser(user);
        user.setPassword(registerBody.getPassword());
        return user;
    }

    public static String getRandomString(int length) {
        String str = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < length; i++) {
            int number = random.nextInt(62);
            sb.append(str.charAt(number));
        }
        return sb.toString();
    }
}
