package com.subei.bt.ui.deviceBt.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.subei.bt.R;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.bt.data.EntityIot.DeviceGatways;

import java.util.ArrayList;
import java.util.List;

public class AdapterIotDeviceGatway extends RecyclerView.Adapter<AdapterIotDeviceGatway.InnerHolder> {

    //构造方法
    private Context mContext;
    private List<DeviceGatways.Item> mlists = new ArrayList<>();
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

    public AdapterIotDeviceGatway(Context context, OnItemClickListener mItemClickListener) {
        this.mContext = context;
        this.mItemClickListener = mItemClickListener;
    }

    @NonNull
    @Override
    public InnerHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.device_room01_activity_main_test_adapter_devicegatway, parent, false);
        return new InnerHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull InnerHolder holder, @SuppressLint("RecyclerView") final int position) {

        //绑定数据
        InnerHolder sr = (InnerHolder) holder;
        DeviceGatways.Item item = mlists.get(position);

        sr.txtGatwayNo.setText(item.GatwayNo);
        sr.txtGatwayIp.setText(item.GatwayIp);
        sr.txtGatwayStatus.setText(item.GatwayStatus+"");
        sr.txtGatwayDateSign.setText(SubeiDateUtils.dateToStrLong(item.GatwayDateSign));
        sr.txtGatwayDateHeart.setText(SubeiDateUtils.dateToStrLong(item.GatwayDateHeart));

    }

    @Override
    public int getItemCount() {
        return mlists.size();
    }

    public void setData(List<DeviceGatways.Item> items) {
        this.mlists = items;
        notifyDataSetChanged();
    }

    public void clean() {
        this.mlists.clear();
        notifyDataSetChanged();
    }

    public class InnerHolder extends RecyclerView.ViewHolder {

        public View mView;
        public TextView txtGatwayNo, txtGatwayIp, txtGatwayStatus, txtGatwayDateSign, txtGatwayDateHeart;

        public InnerHolder(@NonNull View itemView) {
            super(itemView);
            mView = itemView;
            txtGatwayNo = mView.findViewById(R.id.txtGatwayNo);
            txtGatwayIp = mView.findViewById(R.id.txtGatwayIp);
            txtGatwayStatus = mView.findViewById(R.id.txtGatwayStatus);
            txtGatwayDateSign = mView.findViewById(R.id.txtGatwayDateSign);
            txtGatwayDateHeart = mView.findViewById(R.id.txtGatwayDateHeart);
        }

    }

}