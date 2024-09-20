package com.ruoyi.order.service;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.OrderWriteOff;
import com.ruoyi.order.domain.Purchase;
import com.ruoyi.storage.domain.Outbound;
import com.ruoyi.storage.domain.Packing;
import com.ruoyi.storage.domain.Returned;
import com.ruoyi.storage.domain.Storage;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CommonService {

    public String generateSerial() {
        Date date = new Date();
        return DateUtils.parseDateToStr("YYYYMMddHHmmss", date);
    }

    public void setOrderNo(Order order) {
        if (StringUtils.isEmpty(order.getOrderNo())) {
            order.setOrderNo("O" + generateSerial());
        }
    }

    public void setPurchaseNo(Purchase purchase) {
        if (StringUtils.isEmpty(purchase.getPurchaseOrder())) {
            purchase.setPurchaseOrder("P" + generateSerial());
        }
    }

    public void setStorageNo(Storage storage) {
        if (StringUtils.isEmpty(storage.getStorageNo())) {
            storage.setStorageNo("ST" + generateSerial());
        }
    }

    public void setOutboundNo(Outbound outbound) {
        if (StringUtils.isEmpty(outbound.getOutboundNo())) {
            outbound.setOutboundNo("OB" + generateSerial());
        }
    }

    public void setPackingNo(Packing packing) {
        if (StringUtils.isEmpty(packing.getPackingNo())) {
            packing.setPackingNo("ZX" + generateSerial());
        }
    }

    public void setReturnNo(Returned returned) {
        if (StringUtils.isEmpty(returned.getReturnedNo())) {
            returned.setReturnedNo("RT" + generateSerial());
        }
    }

}
