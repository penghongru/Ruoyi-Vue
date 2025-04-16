package com.ruoyi.wechat.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.github.binarywang.wxpay.bean.notify.WxPayNotifyResponse;
import com.github.binarywang.wxpay.bean.notify.WxPayOrderNotifyResult;
import com.github.binarywang.wxpay.bean.request.WxPayUnifiedOrderRequest;
import com.github.binarywang.wxpay.bean.result.WxPayUnifiedOrderResult;
import com.github.binarywang.wxpay.service.WxPayService;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.wechat.domain.WxPayOrder;
import com.ruoyi.wechat.service.IWxPayOrderService;

/**
 * 微信支付处理
 */
@RestController
@RequestMapping("/wechat/pay")
public class WxPayController {
    @Autowired
    private WxPayService wxPayService;
    
    @Autowired
    private IWxPayOrderService wxPayOrderService;
    
    /**
     * 统一下单 - 公众号支付
     */
    @PostMapping("/mp/order")
    public AjaxResult createMpOrder(@RequestParam String openid, 
                                    @RequestParam String body, 
                                    @RequestParam Integer totalFee, 
                                    @RequestParam(required = false) String detail) {
        try {
            return createOrder(openid, body, totalFee, detail, 0);
        } catch (Exception e) {
            return AjaxResult.error("创建订单失败：" + e.getMessage());
        }
    }
    
    /**
     * 统一下单 - 小程序支付
     */
    @PostMapping("/ma/order")
    public AjaxResult createMaOrder(@RequestParam String openid, 
                                    @RequestParam String body, 
                                    @RequestParam Integer totalFee, 
                                    @RequestParam(required = false) String detail) {
        try {
            return createOrder(openid, body, totalFee, detail, 1);
        } catch (Exception e) {
            return AjaxResult.error("创建订单失败：" + e.getMessage());
        }
    }
    
    /**
     * 统一下单 - H5支付
     */
    @PostMapping("/h5/order")
    public AjaxResult createH5Order(@RequestParam String openid, 
                                    @RequestParam String body, 
                                    @RequestParam Integer totalFee, 
                                    @RequestParam(required = false) String detail) {
        try {
            return createOrder(openid, body, totalFee, detail, 2);
        } catch (Exception e) {
            return AjaxResult.error("创建订单失败：" + e.getMessage());
        }
    }
    
    /**
     * 统一下单 - 扫码支付
     */
    @PostMapping("/native/order")
    public AjaxResult createNativeOrder(@RequestParam String body, 
                                        @RequestParam Integer totalFee, 
                                        @RequestParam(required = false) String detail) {
        try {
            return createOrder(null, body, totalFee, detail, 3);
        } catch (Exception e) {
            return AjaxResult.error("创建订单失败：" + e.getMessage());
        }
    }
    
    /**
     * 统一下单
     */
    private AjaxResult createOrder(String openid, String body, Integer totalFee, String detail, Integer payFrom) throws Exception {
        // 生成商户订单号
        String outTradeNo = UUID.fastUUID().toString().replace("-", "");
        
        // 构建统一下单请求参数
        WxPayUnifiedOrderRequest request = new WxPayUnifiedOrderRequest();
        request.setBody(body);
        request.setOutTradeNo(outTradeNo);
        request.setTotalFee(totalFee);
        request.setSpbillCreateIp("127.0.0.1");
        
        if (StringUtils.isNotEmpty(detail)) {
            request.setDetail(detail);
        }
        
        if (StringUtils.isNotEmpty(openid)) {
            request.setOpenid(openid);
        }
        
        // 根据支付方式设置交易类型
        switch (payFrom) {
            case 0: // 公众号支付
                request.setTradeType("JSAPI");
                break;
            case 1: // 小程序支付
                request.setTradeType("JSAPI");
                break;
            case 2: // H5支付
                request.setTradeType("MWEB");
                break;
            case 3: // 扫码支付
                request.setTradeType("NATIVE");
                break;
            default:
                request.setTradeType("JSAPI");
        }
        
        // 调用微信支付接口
        WxPayUnifiedOrderResult result = wxPayService.unifiedOrder(request);
        
        // 保存支付订单信息
        WxPayOrder wxPayOrder = new WxPayOrder();
        wxPayOrder.setOrderId(UUID.fastUUID().toString().replace("-", ""));
        wxPayOrder.setOutTradeNo(outTradeNo);
        wxPayOrder.setBody(body);
        wxPayOrder.setDetail(detail);
        wxPayOrder.setTotalFee(totalFee);
        wxPayOrder.setPayStatus(0);
        wxPayOrder.setOpenid(openid);
        wxPayOrder.setPayFrom(payFrom);
        wxPayOrder.setNotifyStatus(0);
        wxPayOrderService.insertWxPayOrder(wxPayOrder);
        
        // 返回支付参数
        Map<String, Object> data = new HashMap<>();
        data.put("orderId", wxPayOrder.getOrderId());
        data.put("outTradeNo", outTradeNo);
        
        switch (payFrom) {
            case 0: // 公众号支付
            case 1: // 小程序支付
                data.put("appId", result.getAppid());
                data.put("timeStamp", String.valueOf(System.currentTimeMillis() / 1000));
                data.put("nonceStr", result.getNonceStr());
                data.put("package", "prepay_id=" + result.getPrepayId());
                data.put("signType", "MD5");
                data.put("paySign", wxPayService.createSign(data, "MD5", null, null));
                break;
            case 2: // H5支付
                data.put("mwebUrl", result.getMwebUrl());
                break;
            case 3: // 扫码支付
                data.put("codeUrl", result.getCodeURL());
                break;
        }
        
        return AjaxResult.success("下单成功", data);
    }
    
    /**
     * 支付结果通知
     */
    @PostMapping("/notify")
    public String payNotify(HttpServletRequest request, HttpServletResponse response) {
        try {
            String xmlData = readData(request);
            
            // 解析微信支付通知结果
            WxPayOrderNotifyResult result = wxPayService.parseOrderNotifyResult(xmlData);
            
            // 支付成功
            if ("SUCCESS".equals(result.getResultCode())) {
                String outTradeNo = result.getOutTradeNo();
                String transactionId = result.getTransactionId();
                String timeEnd = result.getTimeEnd();
                
                // 更新支付订单状态
                WxPayOrder wxPayOrder = wxPayOrderService.selectWxPayOrderByOutTradeNo(outTradeNo);
                
                if (wxPayOrder != null) {
                    wxPayOrder.setTransactionId(transactionId);
                    wxPayOrder.setPayStatus(1);
                    wxPayOrder.setPayTime(timeEnd);
                    wxPayOrder.setNotifyStatus(1);
                    wxPayOrder.setNotifyTime(String.valueOf(System.currentTimeMillis()).substring(0, 10));
                    
                    wxPayOrderService.updateWxPayOrder(wxPayOrder);
                }
            }
            
            // 返回成功应答
            return WxPayNotifyResponse.success("成功");
        } catch (Exception e) {
            return WxPayNotifyResponse.fail(e.getMessage());
        }
    }
    
    /**
     * 查询支付结果
     */
    @GetMapping("/query")
    public AjaxResult queryPayResult(@RequestParam String orderId) {
        try {
            WxPayOrder wxPayOrder = wxPayOrderService.selectWxPayOrderById(orderId);
            
            if (wxPayOrder == null) {
                return AjaxResult.error(HttpStatus.NOT_FOUND, "订单不存在");
            }
            
            Map<String, Object> data = new HashMap<>();
            data.put("orderId", wxPayOrder.getOrderId());
            data.put("outTradeNo", wxPayOrder.getOutTradeNo());
            data.put("transactionId", wxPayOrder.getTransactionId());
            data.put("payStatus", wxPayOrder.getPayStatus());
            data.put("totalFee", wxPayOrder.getTotalFee());
            
            return AjaxResult.success("查询成功", data);
        } catch (Exception e) {
            return AjaxResult.error("查询失败：" + e.getMessage());
        }
    }
    
    /**
     * 读取请求体数据
     */
    private String readData(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        return sb.toString();
    }
} 