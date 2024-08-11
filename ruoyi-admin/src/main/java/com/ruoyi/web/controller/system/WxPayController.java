package com.ruoyi.web.controller.system;

import com.ruoyi.business.domain.NoteRecord;
import com.ruoyi.business.service.INoteRecordService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.RequestUtil;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.web.service.WxPayService;
import com.wechat.pay.java.core.notification.NotificationParser;
import com.wechat.pay.java.service.partnerpayments.jsapi.model.Transaction;
import com.wechat.pay.java.service.refund.model.Refund;
import com.wechat.pay.java.service.refund.model.Status;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Api(tags = "微信支付接口" )
@RestController
@RequestMapping("/wx/pay" )
public class WxPayController  extends BaseController {
    private static final Logger LOGGER = LoggerFactory.getLogger(WxPayController.class);
    @Resource
    private WxPayService wxPayService;
    @Resource
    private INoteRecordService recordService;

    @ApiOperation("创建预支付订单" )
    @PostMapping("/prepay" )
    public Object prepay(@RequestBody Map<String, Object> params) throws Exception {
        String openId = String.valueOf(params.get("wxOpenId"));
        String playerName = String.valueOf(params.get("playerName"));
        String orderID = UUID.randomUUID().toString().replace("-", "");
        BigDecimal payAmount = new BigDecimal(String.valueOf(params.get("payAmount" )));
        String payDes = playerName;
        return AjaxResult.success(wxPayService.getPreparePayInfo(openId, orderID, payAmount, payDes));
    }

    @ApiOperation("订单支付回调" )
    @PostMapping("/pay_notify" )
    public void pay_notify(HttpServletRequest request, HttpServletResponse response) throws Exception {
        //获取报文
        String body = RequestUtil.getRequestBody(request);
        //随机串
        String nonceStr = request.getHeader("Wechatpay-Nonce" );
        //微信传递过来的签名
        String signature = request.getHeader("Wechatpay-Signature" );
        //证书序列号（微信平台）
        String serialNo = request.getHeader("Wechatpay-Serial" );
        //时间戳
        String timestamp = request.getHeader("Wechatpay-Timestamp" );
        try (InputStream is = request.getInputStream()) {
            // 构造 RequestParam
            com.wechat.pay.java.core.notification.RequestParam requestParam = new com.wechat.pay.java.core.notification.RequestParam.Builder()
                    .serialNumber(serialNo)
                    .nonce(nonceStr)
                    .signature(signature)
                    .timestamp(timestamp)
                    .body(body)
                    .build();
            // 如果已经初始化了 RSAAutoCertificateConfig，可以直接使用  config
            // 初始化 NotificationParser
            NotificationParser parser = new NotificationParser(wxPayService.getConfig());
            // 验签、解密并转换成 Transaction
            Transaction transaction = parser.parse(requestParam, Transaction.class);
            //记录日志信息
            Transaction.TradeStateEnum state = transaction.getTradeState();
            String orderNo = transaction.getOutTradeNo();
            LOGGER.info("订单号：{}" , orderNo);
            if (state == Transaction.TradeStateEnum.SUCCESS) {
                LOGGER.info("支付成功" );
                //TODO------
                //根据自己的需求处理相应的业务逻辑,异步
                recordService.setRecordPayStatus(orderNo,true);
                //通知微信回调成功
                response.getWriter().write("<xml><return_code><![CDATA[SUCCESS]]></return_code></xml>" );
            } else {
                LOGGER.info("微信回调失败,JsapiPayController.payNotify.transaction：" + transaction);
                //通知微信回调失败
                response.getWriter().write("<xml><return_code><![CDATA[FAIL]]></return_code></xml>" );
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }
    }

    @ApiOperation("查询支付结果" )
    @PostMapping("/pay_check" )
    public Object pay_check(@RequestBody Map<String, Object> params) throws Exception {
        String orderID = String.valueOf(params.get("orderID" ));
        com.wechat.pay.java.service.payments.model.Transaction transaction = wxPayService.getPayOrderInfo(orderID);
        com.wechat.pay.java.service.payments.model.Transaction.TradeStateEnum state = transaction.getTradeState();
        if (state == com.wechat.pay.java.service.payments.model.Transaction.TradeStateEnum.SUCCESS) {
            return AjaxResult.success(transaction);
        } else {
            return AjaxResult.error(transaction.toString());
        }
    }

    @ApiOperation("申请退款" )
    @PostMapping("/back" )
    public Object back(@RequestBody Map<String, Object> params) throws Exception {
        String orderID = String.valueOf(params.get("orderID" ));
        String backID = String.valueOf(params.get("backID" ));
        BigDecimal backAmount = new BigDecimal(String.valueOf(params.get("backAmount" )));
        wxPayService.applyRefund(orderID, backID, backAmount);
        return AjaxResult.success();
    }

    @ApiOperation("退款回调" )
    @PostMapping("/back_notify" )
    public void back_notify(HttpServletRequest request, HttpServletResponse response) throws Exception {
        //获取报文
        String body = RequestUtil.getRequestBody(request);
        //随机串
        String nonceStr = request.getHeader("Wechatpay-Nonce" );
        //微信传递过来的签名
        String signature = request.getHeader("Wechatpay-Signature" );
        //证书序列号（微信平台）
        String serialNo = request.getHeader("Wechatpay-Serial" );
        //时间戳
        String timestamp = request.getHeader("Wechatpay-Timestamp" );
        try (InputStream is = request.getInputStream()) {
            // 构造 RequestParam
            com.wechat.pay.java.core.notification.RequestParam requestParam = new com.wechat.pay.java.core.notification.RequestParam.Builder()
                    .serialNumber(serialNo)
                    .nonce(nonceStr)
                    .signature(signature)
                    .timestamp(timestamp)
                    .body(body)
                    .build();
            // 如果已经初始化了 RSAAutoCertificateConfig，可以直接使用  config
            // 初始化 NotificationParser
            NotificationParser parser = new NotificationParser(wxPayService.getConfig());
            // 验签、解密并转换成 Transaction
            Refund refund = parser.parse(requestParam, Refund.class);
            //记录日志信息
            Status state = refund.getStatus();
            String orderID = refund.getOutTradeNo();
            String backID = refund.getOutRefundNo();
            LOGGER.info("订单ID：{}" , orderID);
            LOGGER.info("退款ID：{}" , backID);
            if (state == Status.PROCESSING) {
                //TODO------
                //根据自己的需求处理相应的业务逻辑,异步

                //通知微信回调成功
                response.getWriter().write("<xml><return_code><![CDATA[SUCCESS]]></return_code></xml>" );
                LOGGER.info("退款处理中" );
            } else if (state == Status.SUCCESS) {
                //TODO------
                //根据自己的需求处理相应的业务逻辑,异步
                recordService.setRecordPayStatus(orderID,false);

                //通知微信回调成功
                response.getWriter().write("<xml><return_code><![CDATA[SUCCESS]]></return_code></xml>" );
                LOGGER.info("退款完成" );
            } else {
                LOGGER.info("微信回调失败,JsapiPayController.Refund：{}" , state.toString());
                //通知微信回调失败
                response.getWriter().write("<xml><return_code><![CDATA[FAIL]]></return_code></xml>" );
            }
        } catch (Exception e) {
            LOGGER.error(e.getMessage());
        }
    }

    @ApiOperation("查询退款状态" )
    @PostMapping("/back_check" )
    public Object back_check(@RequestBody Map<String, Object> params) throws Exception {
        String backID = String.valueOf(params.get("backID" ));
        Refund refund = wxPayService.getRefundOrderInfo(backID);
        if (refund.getStatus() == Status.SUCCESS) {
            return AjaxResult.success(refund);
        }
        if (refund.getStatus() == Status.PROCESSING) {
            return AjaxResult.success("退款处理中" , refund);
        } else {
            return AjaxResult.error(refund.toString());
        }
    }

}
