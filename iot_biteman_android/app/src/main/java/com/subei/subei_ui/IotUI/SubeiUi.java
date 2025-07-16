package com.subei.subei_ui.IotUI;

import android.content.Context;
import android.graphics.Color;
import android.text.InputType;
import android.util.Log;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.subei.subei_ui.IotUI.UtilsDataField.SubeiControlsDataField;
import com.subei.subei_ui.IotControls.Common.EntityIotStruct;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumControlsAlign;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumControlsType;
import com.subei.subei_ui.IotUI.UtilsSwitch.SubeiSwitchButton;
import com.subei.subei_ui.ActivityPup.PupInputNumber;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_tools.common.SubeiCommonDisplay;

import java.util.ArrayList;
import java.util.List;

public class SubeiUi {

    public static double design_w = 1024;
    public static double design_h = 600;
    private double r_w = 0;
    private double r_h = 0;

    List<EntityIotStruct> iotStructList = new ArrayList<>();

    public static String TAG = "节点信息";
    public RelativeLayout v;

    public SubeiUi(String name, RelativeLayout view) {
        v = view;
        r_w = v.getWidth() * 1.00 / design_w;
        r_h = v.getHeight() * 1.00 / design_h;
        Log.d(TAG, name + "---节点尺寸---【" + r_w + "," + r_h + "】，【" + v.getWidth() + "," + v.getHeight() + "】");
    }

    public SubeiUi(String name, RelativeLayout view, boolean isRate) {
        v = view;
        if (isRate) {
            r_w = v.getWidth() * 1.00 / design_w;
            r_h = v.getHeight() * 1.00 / design_h;
        } else {
            r_w = SubeiCommonDisplay.DisplayWidth * 1.00 / design_w;
            r_h = SubeiCommonDisplay.DisplayHeight * 1.00 / design_h;
        }
        Log.d(TAG, name + "---节点尺寸---【" + r_w + "," + r_h + "】，【" + v.getWidth() + "," + v.getHeight() + "】");
    }

    public SubeiUi(String name, RelativeLayout view, int x, int y, boolean isRate) {

        v = view;

        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.addRule(RelativeLayout.ALIGN_PARENT_LEFT, RelativeLayout.ALIGN_PARENT_TOP);
        layoutParams.setMargins(x, y, 0, 0);

        RelativeLayout layout = new RelativeLayout(view.getContext());
        layout.setLayoutParams(layoutParams);
        view.addView(layout);

        if (isRate) {
            r_w = v.getWidth() * 1.00 / design_w;
            r_h = v.getHeight() * 1.00 / design_h;
        } else {
            r_w = SubeiCommonDisplay.DisplayWidth * 1.00 / design_w;
            r_h = SubeiCommonDisplay.DisplayHeight * 1.00 / design_h;
        }
    }

    public Integer GetById(String name) {
        EntityIotStruct iotStruct = null;
        for (int i = 0; i < iotStructList.size(); i++) {
            if (iotStructList.get(i).ElemName.equals(name)) {
                iotStruct = iotStructList.get(i);
                break;
            }
        }
        return iotStruct == null ? 0 : iotStruct.Id;
    }

    public int GetWidth(int w) {
        return (int) (w * r_w);
    }

    public int GetHeight(int h) {
        return (int) (h * r_h);
    }

    public void SetImageViewBgSize(ImageView imageView) {

        imageView.setScaleType(ImageView.ScaleType.FIT_XY);

//        // 获取屏幕密度(方法1)
//        // 屏幕宽(像素，如：480px)
//        int screenWidth = v.getWidth();
//        // 屏幕高(像素，如：800p)
//        int screenHeight = v.getHeight();
//
//        //ivShareBg是该显示控件的绑定，不要忘记了
//        ViewGroup.LayoutParams params = imageView.getLayoutParams();
//        params.width = screenWidth;
//        params.height = (int) (600f / 1024 * screenWidth);//1334和750是背景原图的宽高
//        imageView.setLayoutParams(params);
    }

    private EntityIotStruct GetStruct(EntityIotStruct struct) {

        struct.ElemLocationX = (int) (struct.ElemLocationX * r_w);
        struct.ElemLocationY = (int) (struct.ElemLocationY * r_h);
        struct.ElemWidth = (int) (struct.ElemWidth * r_w);
        struct.ElemHeight = (int) (struct.ElemHeight * r_h);
        struct.ElemIconSize = (int) (struct.ElemIconSize * r_w);
        return struct;
    }

    private RelativeLayout.LayoutParams GetLayoutParams(EntityIotStruct struct) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(struct.ElemWidth, struct.ElemHeight);
        if (struct.ElemLocationX > -1 && struct.ElemLocationY > -1) {
            layoutParams.setMargins(struct.ElemLocationX, struct.ElemLocationY, 0, 0);
        }
        return layoutParams;
    }

    private View GetView(String name) {
        try {

            if (name.equals("")) return null;

            int id = GetById(name);
            if (id <= 0) return null;

            View field = v.findViewById(id);
            if (field == null) {
                LinearLayout layout = (LinearLayout) (v.getChildAt(0));
                while (layout != null) {
                    field = layout.findViewById(id);
                    if (field != null) break;
                    layout = (LinearLayout) (layout.getChildAt(0));
                }
            }
            return field;

        } catch (Exception ex) {
            return null;
        }
    }

    //region add

    public void AddControls(List<EntityIotStruct> structs) {

        iotStructList = structs;
        Log.d(TAG, "节点装载---【" + structs.size() + "】个");

        for (EntityIotStruct struct : iotStructList) {
            try {
                struct = GetStruct(struct);
                //文本
                if (struct.ElemType == EnumControlsType.TextView) {
                    v.addView(AddTextView(v.getContext(), struct));
                }
                //输入框
                else if (struct.ElemType == EnumControlsType.EditText) {
                    v.addView(AddEditView(v.getContext(), struct));
                }
                //按纽switch
                else if (struct.ElemType == EnumControlsType.ButtonSwitch) {
                    v.addView(AddButtonSwtich(v.getContext(), struct));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void AddGroups(String Name, int rowCount, List<EntityIotStruct> structs) {

        for (EntityIotStruct struct : structs) {
            struct = GetStruct(struct);
        }
        iotStructList = structs;

        if (structs.size() == 0) return;
        if (rowCount == 0) rowCount = 1;

        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2, 1);
        layoutParams.setMargins(0, 0, 6, 6);
        LinearLayout layout = new LinearLayout(v.getContext());
        layout.setLayoutParams(layoutParams);
        layout.setOrientation(LinearLayout.VERTICAL);

        int count = structs.size() / rowCount + (structs.size() % rowCount == 0 ? 0 : 1);
        for (int i = 0; i < count; i++) {

            LinearLayout.LayoutParams layoutParams_row = new LinearLayout.LayoutParams(-2, -2, 1);
            layoutParams_row.setMargins(0, 0, 6, 6);
            LinearLayout layoutRow = new LinearLayout(v.getContext());
            layoutRow.setLayoutParams(layoutParams_row);
            layoutRow.setOrientation(LinearLayout.HORIZONTAL);

            for (int j = 0; j < rowCount; j++) {
                //
                int rowId = i * rowCount + j;
                if (rowId >= structs.size()) {
                    break;
                }

                try {

                    EntityIotStruct struct = structs.get(rowId);

                    LinearLayout.LayoutParams layoutParams_cell = new LinearLayout.LayoutParams(-1, -2, 1);
                    layoutParams_cell.setMargins(0, 0, 6, 6);
                    LinearLayout layoutCell = new LinearLayout(v.getContext());
                    layoutCell.setLayoutParams(layoutParams_cell);
                    layoutCell.setPadding(6, 6, 6, 6);

                    //文本
                    if (struct.ElemType == EnumControlsType.TextView) {
                        layoutCell.addView(AddTextView(v.getContext(), struct));
                    }
                    //输入框
                    else if (struct.ElemType == EnumControlsType.EditText) {
                        layoutCell.addView(AddEditView(v.getContext(), struct));
                    }
                    //按纽switch
                    else if (struct.ElemType == EnumControlsType.ButtonSwitch) {
                        layoutCell.addView(AddButtonSwtich(v.getContext(), struct));
                    }
                    //数据控件
                    else if (struct.ElemType == EnumControlsType.DataField) {
                        layoutCell.addView(AddDataField(v.getContext(), struct));
                    }

                    layoutRow.addView(layoutCell);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            layout.addView(layoutRow);

        }

        v.addView(layout);

    }

    //endregion

    //region TextView

    public TextView AddTextView(Context context, EntityIotStruct struct) {

        TextView textView = new TextView(context);

        if (struct.ElemHeight > 0) textView.setHeight(struct.ElemHeight);
        if (struct.ElemWidth > 0) textView.setWidth(struct.ElemWidth);
        textView.setLayoutParams(GetLayoutParams(struct));

        textView.setId(struct.Id);
        textView.setText(struct.ElemName);
        textView.setTextColor(Color.BLACK);
        textView.setTextSize(GetWidth(20));

        if (struct.ElemAlign == EnumControlsAlign.Left) {

        } else if (struct.ElemAlign == EnumControlsAlign.Right) {

        } else {
            textView.setGravity(Gravity.CENTER);
        }

        textView.setText("-");

        if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTestUI) {
            textView.setBackgroundColor(Color.parseColor("#70F30F30"));
        }

        return textView;
    }

    public void SetTextViewValue(String name, String val) {
        try {
            if (!name.equals("")) {
                TextView textView = v.findViewById(GetById(name));
                //textView.setText(val);
                SubeiUiUtils.SetTextViewFontSizeAuto(textView, textView.getMaxWidth(), textView.getMaxHeight(), val);
            }
        } catch (Exception ex) {
            Log.e(SubeiUi.TAG, name + "---失败:" + ex.getMessage() + "");
        }
    }

    //endregion

    //region EditText

    public EditText AddEditView(Context context, EntityIotStruct struct) {

        EditText editText = new EditText(context);

        if (struct.ElemHeight > 0) editText.setHeight(struct.ElemHeight);
        if (struct.ElemWidth > 0) editText.setWidth(struct.ElemWidth);
        editText.setLayoutParams(GetLayoutParams(struct));

        editText.setId(struct.Id);
        editText.setHint(struct.ElemName + "");
        editText.setTextColor(Color.BLACK);
        editText.setTextSize(GetWidth(20));
        editText.setText("");
        editText.setBackgroundColor(Color.parseColor("#20000000"));
        editText.setGravity(Gravity.CENTER);
        editText.setInputType(InputType.TYPE_NULL);// 禁用软键盘
        editText.setFocusable(false);

        editText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new PupInputNumber(editText.getContext(), editText.getText().toString(), 0, new PupInputNumber.Callback() {
                    @Override
                    public void Ok(String num) {
                        editText.setText(num + "");
                    }
                });
            }
        });

        return editText;
    }

    public EditText GetEditText(String name) {
        if (!name.equals("")) {
            EditText editText = v.findViewById(GetById(name));
            return editText;
        }
        return null;
    }

    public String GetEditTextValue(String name) {
        try {

            if (!name.equals("")) {
                EditText editText = v.findViewById(GetById(name));
                return editText.getText().toString();
            }
        } catch (Exception ex) {
        }
        return "";
    }

    public String GetEditTextTag(String name) {
        try {
            if (!name.equals("")) {
                EditText editText = v.findViewById(GetById(name));
                return editText.getTag() + "";
            }
        } catch (Exception ex) {

        }
        return "";
    }

    public void SetEditTextTag(String name, String val) {
        try {

            if (!name.equals("")) {
                EditText editText = v.findViewById(GetById(name));
                editText.setTag(val);
            }
        } catch (Exception ex) {
        }
    }

    public void SetEditTextValue(String name, String val) {
        try {

            if (!name.equals("")) {
                EditText editText = v.findViewById(GetById(name));
                editText.setText(val);
            }
        } catch (Exception ex) {
        }
    }

    public void SetEditTextEnable(String name, boolean flag) {
        try {
            if (!name.equals("")) {
                EditText editText = v.findViewById(GetById(name));
                editText.setEnabled(flag);
            }
        } catch (Exception ex) {
        }
    }


    //endregion

    //region button

    public void SetImageButtonVisible(String name, boolean flag) {
        try {
            if (!name.equals("")) {
                ImageButton imageButton = v.findViewById(GetById(name));
                imageButton.setVisibility(flag ? View.VISIBLE : View.GONE);
            }
        } catch (Exception ex) {
        }
    }

    //endregion

    //region buttonSwitch

    // 控件上一次所处的坐标
    float lastX = 0;
    float lastY = 0;
    // 记录控件开始位置
    float beginX = 0;
    float beginY = 0;

    public SubeiSwitchButton AddButtonSwtich(Context context, EntityIotStruct struct) {

        SubeiSwitchButton switchButton = new SubeiSwitchButton(context, struct);
        switchButton.setId(struct.Id);
        switchButton.setLayoutParams(GetLayoutParams(struct));
        switchButton.setParam(struct.ElemSwitchNo, struct.ElemSwitchFlag, struct.ElemSwitchType, struct.ElemName, struct.ElemCallback);

        if (SubeiDeviceInfo.getInstance().deviceInfoBase.DeviceRunIsTestUI) {
            switchButton.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    switch (event.getAction()) {

                        case MotionEvent.ACTION_DOWN:

                            Log.d("拖动操作", "down---" + event.getX() + ":" + event.getY());
                            //获取点击时x y 轴的数据
                            lastX = event.getRawX();
                            lastY = event.getRawY();
                            // 记录控件开始位置
                            beginX = lastX;
                            beginY = lastY;
                            break;

                        case MotionEvent.ACTION_UP:

                            Log.d("拖动操作", "up-----" + event.getX() + ":" + event.getY());
                            // 解决拖拽的时候松手点击事件触发
                            if (Math.abs(lastX - beginX) < 10 && Math.abs(lastY - beginY) < 10) {
                            } else {
                                return true;
                            }
                            break;

                        case MotionEvent.ACTION_MOVE:

                            //获得x y轴的偏移量
                            Log.d("拖动操作", "move---" + event.getX() + ":" + event.getY());
                            int dx = (int) (event.getRawX() - lastX);
                            int dy = (int) (event.getRawY() - lastY);
                            //获得控件上下左右的位置信息,加上我们的偏移量,新得到的位置就是我们控件将要出现的位置
                            int l = v.getLeft() + dx;
                            int b = v.getBottom() + dy;
                            int r = v.getRight() + dx;
                            int t = v.getTop() + dy;

                            //判断四个实际位置,如果有一边已经划出屏幕,那就把这边位置设置为0然后相反的边的位置就设置成控件的高度或者宽度
                            if (l < 0) {
                                l = 0;
                                r = l + v.getWidth();
                            }

                            if (t < 0) {
                                t = 0;
                                b = t + v.getHeight();
                            }

                            //然后使用我们view的layout重新在布局中把我们的控件画出来
                            v.layout(l, t, r, b);

                            //并把现在的x y设置给lastx lasty
                            lastX = (int) event.getRawX();
                            lastY = (int) event.getRawY();
                            v.postInvalidate();//绘制

                            break;

                        default:
                            break;

                    }

                    return false;

                }

            });
        }

        return switchButton;
    }

    public SubeiSwitchButton GetButtonSwitch(String name) {
        return (SubeiSwitchButton) GetView(name);
    }

    public boolean GetButtonSwitchStatus(String name) {
        SubeiSwitchButton switchButton = (SubeiSwitchButton) GetView(name);
        if (switchButton != null) {
            return switchButton.getStatus();
        }
        return false;
    }

    public void SetButtonSwitchStatus(String name, boolean status) {
        SubeiSwitchButton switchButton = (SubeiSwitchButton) GetView(name);
        if (switchButton != null) {
            switchButton.setStatus(status);
        }
    }

    public void SetButtonSwitchEnable(String name, boolean Enable) {
        SubeiSwitchButton switchButton = (SubeiSwitchButton) GetView(name);
        if (switchButton != null) {
            switchButton.setEnable(Enable);
        }
    }

    //endregion

    //region Fields

    public SubeiControlsDataField AddDataField(Context context, EntityIotStruct struct) {
        SubeiControlsDataField field = new SubeiControlsDataField(context, struct);
        field.setId(struct.Id);
        field.setLayoutParams(GetLayoutParams(struct));
        return field;
    }

    public void SetDataFieldValue(String name, String val) {
        try {
            if (!name.equals("")) {
                SubeiControlsDataField field = (SubeiControlsDataField) GetView(name);
                if (field != null) field.setValue(val);
            }
        } catch (Exception ex) {
            Log.e(SubeiUi.TAG, name + "---失败:" + ex.getMessage() + "");
        }
    }

    //endregion

}
