package com.subei.bt.ui.deviceBt.gridView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.subei.bt.R;
import com.subei.bt.data.EntityIot.DeviceTapField;

import java.util.ArrayList;
import java.util.List;

public class GridViewDataFieldHome1Adapter extends BaseAdapter {
    private int sourceId = 0;
    private List<DeviceTapField> rows = new ArrayList<>();
    private OnItemClickListener mItemClickListener;
    private Context context;

    public GridViewDataFieldHome1Adapter(Context context, int sourceId, List<DeviceTapField> fields) {
        super();
        this.sourceId = sourceId;
        this.context = context;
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
            convertView = LayoutInflater.from(context).inflate(sourceId, parent, false);
            holder = new ViewHolder();
            holder.txtFieldNameHome = convertView.findViewById(R.id.txtFieldNameHome);
            holder.txtFieldValueHome = convertView.findViewById(R.id.txtFieldValueHome);
            holder.txtFieldUnitHome = convertView.findViewById(R.id.txtFieldUnitHome);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        String value = rows.get(position).Value;
        if (value == null || value.equals("")) value = " - ";

        holder.txtFieldNameHome.setText(rows.get(position).Name);
        holder.txtFieldValueHome.setText(value);
        holder.txtFieldUnitHome.setText(rows.get(position).Unit);

        return convertView;
    }

    class ViewHolder {
        TextView txtFieldNameHome;
        TextView txtFieldValueHome;
        TextView txtFieldUnitHome;

    }
}