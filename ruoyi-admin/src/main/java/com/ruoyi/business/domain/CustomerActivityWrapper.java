package com.ruoyi.business.domain;

import com.ruoyi.common.utils.bean.BeanUtils;

public class CustomerActivityWrapper extends CustomerActivity {
    public CustomerActivityWrapper() {
    }

    public CustomerActivityWrapper(CustomerActivity customerActivity) {
        BeanUtils.copyBeanProp(this, customerActivity);
    }

    private Activity activity;

    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }
}
