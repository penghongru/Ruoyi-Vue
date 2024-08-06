package com.ruoyi.framework.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.domain.WxWebAccessTokenResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class WechatToken {
    private static final Logger LOGGER = LoggerFactory.getLogger(WechatToken.class);

    private static final String    URL    = "https://api.weixin.qq.com/cgi-bin/token";
    /**
     * 获取微信H5分享的js_ticket 过期时间为 7200s == 2小时
     */
    public static final String   TICKET_URL = "https://api.weixin.qq.com/cgi-bin/ticket/getticket";

    public static Map TOKENS = new ConcurrentHashMap<>();

    public static Map TICKET_TOKENS = new ConcurrentHashMap<>();

    public static String getAccessToken(String appId, String secret) {
        TokenItem tokenItem = (TokenItem) TOKENS.get(appId);
        Long now = System.currentTimeMillis();
        if (tokenItem != null && tokenItem.expiresIn - now > 0) {
            return tokenItem.token;
        }
        synchronized (WechatToken.class) {
            now = System.currentTimeMillis();
            if (tokenItem != null && tokenItem.expiresIn.compareTo(now) > 0) {
                return tokenItem.token;
            }
            String rawResponse = HttpUtils.sendPost(URL,String.format("grant_type=client_credential&appid=%s&secret=%s",appId,secret));
            WxWebAccessTokenResponse response = JSONObject.parseObject(rawResponse, WxWebAccessTokenResponse.class);
            if (response.getErrcode() != null) {
                // TODO EXCEPTION
                LOGGER.info("get weChat Access_Token has error! rawResponse={}",rawResponse);
                return null;
            }
            if (tokenItem == null) {
                tokenItem = new TokenItem();
                TOKENS.put(appId, tokenItem);
            }
            // 提前2分钟
            if (response != null) {
                tokenItem.expiresIn = now + (response.getExpires_in() - 120) * 1000L;
            }
            if (response != null) {
                tokenItem.token = response.getAccess_token();
            }
            return tokenItem.token;
        }
    }

    public static class TokenItem {
        private String token     = null;
        private Long   expiresIn = -1L;
    }


    public static String getJsapiTicket(String access_token) {

        TicketItem ticketItem = (TicketItem) WechatToken.TICKET_TOKENS.get(WechatConstant.TICKET_TOKEN_STR);
        Long now = System.currentTimeMillis();
        if (ticketItem != null && ticketItem.expiresIn - now > 0) {
            return ticketItem.ticket;
        }
        synchronized (WechatToken.class) {
            now = System.currentTimeMillis();
            if (ticketItem != null && ticketItem.expiresIn.compareTo(now) > 0) {
                return ticketItem.ticket;
            }
            String params = "type=jsapi&access_token=" + access_token;
            String result = HttpUtils.sendGet(TICKET_URL,params);
            JSONObject response = JSON.parseObject(result);
            if (0 != (int)response.get("errcode") && !("ok").equals(response.get("errmsg"))) {
                LOGGER.info("get weChat Ticket_Token has error! result={}", result);
                    return null;
                }
            if (ticketItem == null) {
                ticketItem = new TicketItem();
                TICKET_TOKENS.put(WechatConstant.TICKET_TOKEN_STR, ticketItem);
            }

            // 提前2分钟
            ticketItem.expiresIn = now + (response.getLong("expires_in") - 120) * 1000;
            ticketItem.ticket = response.getString("ticket");
            return ticketItem.ticket;
        }
    }


    public static class TicketItem {
        private  Integer errcode;
        private String errmsg;
        private String ticket = null;
        private Long expiresIn = -1L;

        public Integer getErrcode() {
            return errcode;
        }

        public void setErrcode(Integer errcode) {
            this.errcode = errcode;
        }

        public String getErrmsg() {
            return errmsg;
        }

        public void setErrmsg(String errmsg) {
            this.errmsg = errmsg;
        }

        public String getTicket() {
            return ticket;
        }

        public void setTicket(String ticket) {
            this.ticket = ticket;
        }

        public Long getExpiresIn() {
            return expiresIn;
        }

        public void setExpiresIn(Long expiresIn) {
            this.expiresIn = expiresIn;
        }
    }

}
