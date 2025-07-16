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
import com.subei.bt.data.EntityIot.DeviceWarns;
import com.subei.bt.data.Enum.EnumDeviceWarnStatus;

import java.util.ArrayList;
import java.util.List;

public class AdapterIotDeviceWarn extends RecyclerView.Adapter<AdapterIotDeviceWarn.InnerHolder> {

    //构造方法
    private Context mContext;
    private List<DeviceWarns.Item> mlists = new ArrayList<>();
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

    public AdapterIotDeviceWarn(Context context, OnItemClickListener mItemClickListener) {
        this.mContext = context;
        this.mItemClickListener = mItemClickListener;
    }

    @NonNull
    @Override
    public InnerHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.device_room01_fragment_home5devicewarn_adapter, parent, false);
        return new InnerHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull InnerHolder holder, @SuppressLint("RecyclerView") final int position) {

        //绑定数据
        InnerHolder sr = (InnerHolder) holder;
        DeviceWarns.Item item = mlists.get(position);

        sr.txtDeviceNo.setText(item.WarnDeviceNo);
        sr.txtDeviceName.setText(item.WarnDeviceName);
        sr.txtWarnDateStart.setText(item.WarnDateStart);
        sr.txtWarnDateEnd.setText(item.WarnDateEnd.equals("") ? "-" : "");
        sr.txtWarnFieldName.setText(item.WarnFieldName);
        sr.txtWarnFieldIntro.setText(item.WarnFieldIntro);

        try {
            if (item.WarnStatus == 1)
                sr.txtWarnStatus.setText(EnumDeviceWarnStatus.Status1Start.getName());
            else if (item.WarnStatus == 2)
                sr.txtWarnStatus.setText(EnumDeviceWarnStatus.Status2End.getName());
        } catch (Exception ex) {
        }

    }

    @Override
    public int getItemCount() {
        return mlists.size();
    }

    public void setData(List<DeviceWarns.Item> items) {
        this.mlists = items;
        notifyDataSetChanged();
    }

    public void clean() {
        this.mlists.clear();
        notifyDataSetChanged();
    }

    public class InnerHolder extends RecyclerView.ViewHolder {

        TextView txtDeviceNo, txtDeviceName, txtWarnDateStart, txtWarnDateEnd, txtWarnFieldName, txtWarnFieldIntro, txtWarnStatus;

        public InnerHolder(@NonNull View itemView) {
            super(itemView);

            txtDeviceNo = itemView.findViewById(R.id.txtDeviceNo);
            txtDeviceName = itemView.findViewById(R.id.txtDeviceName);
            txtWarnDateStart = itemView.findViewById(R.id.txtWarnDateStart);
            txtWarnDateEnd = itemView.findViewById(R.id.txtWarnDateEnd);
            txtWarnFieldName = itemView.findViewById(R.id.txtWarnFieldName);
            txtWarnFieldIntro = itemView.findViewById(R.id.txtWarnFieldIntro);
            txtWarnStatus = itemView.findViewById(R.id.txtWarnStatus);

        }

    }

}