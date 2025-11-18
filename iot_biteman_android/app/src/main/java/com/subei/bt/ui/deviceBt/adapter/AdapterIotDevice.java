package com.subei.bt.ui.deviceBt.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.subei.bt.R;
import com.subei.bt.data.EntityIot.DeviceTaps;
import com.subei.bt.data.Enum.EnumDeviceStatus;

import java.util.ArrayList;
import java.util.List;

public class AdapterIotDevice extends RecyclerView.Adapter<AdapterIotDevice.InnerHolder> {

    //构造方法
    private Context mContext;
    private List<DeviceTaps.Item> mlists = new ArrayList<>();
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

    public AdapterIotDevice(Context context, OnItemClickListener mItemClickListener) {
        this.mContext = context;
        this.mItemClickListener = mItemClickListener;
    }

    @NonNull
    @Override
    public InnerHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.device_room01_fragment_home3device_adapter_device, parent, false);
        return new InnerHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull InnerHolder holder, @SuppressLint("RecyclerView") final int position) {

        //绑定数据
        InnerHolder sr = (InnerHolder) holder;
        DeviceTaps.Item item = mlists.get(position);

        sr.txtDeviceType.setText(item.DeviceType);
        sr.txtDeviceGatway.setText(item.DeviceGatway);
        sr.txtDeviceNo.setText(item.DeviceNo);
        sr.txtDeviceName.setText(item.DeviceName);

        sr.txtDeviceDateRead.setText(item.DeviceDateRead);
        sr.txtDeviceStatus.setText(item.DeviceStatus);
        sr.txtDeviceStatusErr.setText(item.DeviceStatusErr);
        sr.txtDeviceWarnIntro.setText(item.DeviceWarnIntro + "");

        if (item.DeviceStatus.equals(EnumDeviceStatus.Status2Run.getName())) {
            sr.txtDeviceStatus.setTextColor(Color.parseColor("#409EFF"));
        } else if (item.DeviceStatus.equals(EnumDeviceStatus.Status3Err.getName())) {
            sr.txtDeviceStatus.setTextColor(Color.parseColor("#F56C6C"));
        } else {
            sr.txtDeviceStatus.setTextColor(Color.parseColor("#909399"));
        }

        //设置点击和长按事件
        if (mItemClickListener != null) {
            holder.txtDeviceItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mItemClickListener.onClick(position);
                    setThisPosition(position);
                    notifyDataSetChanged();
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return mlists.size();
    }

    public void setData(List<DeviceTaps.Item> items) {
        this.mlists = items;
        notifyDataSetChanged();
    }

    public void clean() {
        this.mlists.clear();
        notifyDataSetChanged();
    }

    public class InnerHolder extends RecyclerView.ViewHolder {

        public LinearLayout txtDeviceItem;
        public TextView txtDeviceType, txtDeviceGatway, txtDeviceNo, txtDeviceName, txtDeviceStatus, txtDeviceStatusErr, txtDeviceDateRead, txtDeviceWarnIntro;

        public InnerHolder(@NonNull View itemView) {
            super(itemView);

            txtDeviceItem = itemView.findViewById(R.id.txtDeviceItem);
            txtDeviceType = itemView.findViewById(R.id.txtDeviceType);
            txtDeviceGatway = itemView.findViewById(R.id.txtDeviceGatway);
            txtDeviceNo = itemView.findViewById(R.id.txtDeviceNo);
            txtDeviceName = itemView.findViewById(R.id.txtDeviceName);

            txtDeviceStatus = itemView.findViewById(R.id.txtDeviceStatus);
            txtDeviceStatusErr = itemView.findViewById(R.id.txtDeviceStatusErr);
            txtDeviceDateRead = itemView.findViewById(R.id.txtDeviceDateRead);
            txtDeviceWarnIntro = itemView.findViewById(R.id.txtDeviceWarnIntro);

        }

    }

}