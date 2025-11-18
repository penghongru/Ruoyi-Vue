package com.subei.subei_ui.IotControls.ViewGroup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.subei.bt.R;
import com.subei.subei_ui.IotUI.Entity.EntityData;

import java.util.ArrayList;
import java.util.List;

public class GridViewEntityFieldAdapter extends BaseAdapter {
    private Context context;
    //12星座图片
    private List<EntityData> rows = new ArrayList<>();
    private OnItemClickListener mItemClickListener;

    public GridViewEntityFieldAdapter(Context context, List<EntityData> fields, OnItemClickListener itemClickListener) {
        super();
        this.context = context;
        this.mItemClickListener = itemClickListener;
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
            convertView = LayoutInflater.from(context).inflate(R.layout.common_controls_field, parent, false);
            holder = new ViewHolder();
            holder.layFieldItem = (LinearLayout) convertView.findViewById(R.id.layFieldItem);
            holder.layFieldString = (LinearLayout) convertView.findViewById(R.id.layFieldString);
            holder.txtFieldName = (TextView) convertView.findViewById(R.id.txtFieldName);
            holder.txtFieldValue = (TextView) convertView.findViewById(R.id.txtFieldValue);
            holder.txtFieldUnit = (TextView) convertView.findViewById(R.id.txtFieldUnit);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        holder.txtFieldName.setText(rows.get(position).name);
        holder.txtFieldValue.setText(rows.get(position).value);
        holder.txtFieldUnit.setText(rows.get(position).unit);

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