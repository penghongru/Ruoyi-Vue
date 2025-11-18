package com.subei.bt.base;

import android.content.Context;


public class BaseAdapter {

    //构造方法
    private Context mContext;
    private OnItemClickListener mItemClickListener;

    public interface OnItemClickListener {
        void onClick(int pos);
    }

    //先声明一个int成员变量
    private int thisPosition;

    //再定义一个int类型的返回值方法
    public int getThisPosition() {
        return thisPosition;
    }

    //其次定义一个方法用来绑定当前参数值的方法
    //此方法是在调用此适配器的地方调用的，此适配器内不会被调用到
    public void setThisPosition(int thisPosition) {
        this.thisPosition = thisPosition;
    }

    public BaseAdapter(Context context, OnItemClickListener mItemClickListener) {
        this.mContext = context;
        this.mItemClickListener = mItemClickListener;
    }

}
