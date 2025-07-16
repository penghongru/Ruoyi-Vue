package com.subei.subei_ui.IotControls.ViewGroup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.subei.bt.R;
import com.subei.bt.data.EntityIot.DeviceTapField;

import java.util.ArrayList;
import java.util.List;

public class GridViewDataFieldAdapter extends BaseAdapter {
    private int sourceId = 0;
    //12星座图片
    private List<DeviceTapField> rows = new ArrayList<>();
    private OnItemClickListener mItemClickListener;
    private Context context;

    public GridViewDataFieldAdapter(Context context, int sourceId, List<DeviceTapField> fields, OnItemClickListener itemClickListener) {
        super();
        this.context = context;
        this.sourceId = sourceId;
        this.mItemClickListener = itemClickListener;
        this.rows = fields;
    }

    public GridViewDataFieldAdapter(Context context, int sourceId, List<DeviceTapField> fields ) {
        super();
        this.context = context;
        this.sourceId = sourceId;
        this.rows = fields;
    }

    public interface OnItemClickListener {
        void onClick(int pos);
    }

    @Override
    public int getCount() {
        return rows.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            if (sourceId == 0) sourceId = R.layout.common_controls_field;
            convertView = LayoutInflater.from(context).inflate(sourceId, parent, false);
            holder = new ViewHolder();
            holder.layFieldItem = convertView.findViewById(R.id.layFieldItem);
            holder.layFieldString = convertView.findViewById(R.id.layFieldString);
            holder.txtFieldName = convertView.findViewById(R.id.txtFieldName);
            holder.txtFieldValue = convertView.findViewById(R.id.txtFieldValue);
            holder.txtFieldUnit = convertView.findViewById(R.id.txtFieldUnit);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        String value = rows.get(position).Value;
        if (value == null) value = "";

        holder.txtFieldName.setText(rows.get(position).Name);
        holder.txtFieldValue.setText(value);
        holder.txtFieldUnit.setText(rows.get(position).Unit);

        return convertView;
    }

    class ViewHolder {

        LinearLayout layFieldItem;
        LinearLayout layFieldString;

        TextView txtFieldName;
        TextView txtFieldValue;
        TextView txtFieldUnit;

    }
}