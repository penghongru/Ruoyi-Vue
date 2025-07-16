package com.subei.subei_ui.IotUI;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_ui.ActivityPup.PupInputDate;
import com.subei.subei_ui.ActivityPup.PupInputNumber;
import com.subei.subei_tools.commonDate.SubeiDateUtils;

import java.io.FileInputStream;
import java.util.Date;

public class SubeiUiUtils {

    //显示图片
    static BitmapDrawable GetPhotoBitmap(String Path) {
        try {
            FileInputStream fs = new FileInputStream(Path);
            if (fs == null) return null;
            Bitmap bitmap = BitmapFactory.decodeStream(fs);
            if (bitmap == null) return null;
            return new BitmapDrawable(bitmap);
        } catch (Exception ex) {
            return null;
        }
    }

    public static RelativeLayout GetRelativeLayout(Context context, int x, int y) {

        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        layoutParams.addRule(RelativeLayout.ALIGN_PARENT_LEFT, RelativeLayout.ALIGN_PARENT_TOP);
        layoutParams.setMargins(x, y, 0, 0);

        RelativeLayout layout = new RelativeLayout(context);
        layout.setLayoutParams(layoutParams);
        return layout;
    }

    public static void SetRelativeLayoutPhoto(RelativeLayout r, String path) {
        if (r != null) {
            try {
                Drawable drawable = Drawable.createFromPath(SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePhotoBg);
                r.setBackground(drawable);
            } catch (Exception ex) {
            }
        }
    }

    public static void SetRelativeLayoutPhoto(RelativeLayout r, Bitmap  bitmap) {
        if (r != null) {
            try {
                BitmapDrawable bmp = new BitmapDrawable(bitmap);
                r.setBackground(bmp);
            } catch (Exception ex) {
            }
        }
    }

    public static void SetImageViewPhoto(ImageView img, Bitmap bitmap) {
        if (img != null && bitmap != null) {
            img.setImageBitmap(bitmap);
            if (img.getVisibility() != View.VISIBLE) img.setVisibility(View.VISIBLE);
        }
    }

    public static void SetTextViewFontSizeAuto(TextView tv, int maxWidth, String text) {

        tv.setText(text);

        int avaiWidth = maxWidth - tv.getPaddingLeft() - tv.getPaddingRight();
        if (avaiWidth <= 0) {
            return;
        }

        TextPaint textPaintClone = new TextPaint(tv.getPaint());
        float trySize = textPaintClone.getTextSize();
        while (textPaintClone.measureText(text) > avaiWidth) {
            trySize--;
            textPaintClone.setTextSize(trySize);
        }

        tv.setTextSize(TypedValue.COMPLEX_UNIT_PX, trySize);
    }

    public static void SetTextViewFontSizeAuto(TextView tv, int maxWidth, int maxHeight, String text) {

        tv.setText(text);

        int avaiWidth = maxWidth - tv.getPaddingLeft() - tv.getPaddingRight();
        if (avaiWidth <= 0) {
            return;
        }

        int avaiHeight = maxHeight - tv.getPaddingTop() - tv.getPaddingBottom();
        if (avaiHeight <= 0) {
            return;
        }

        TextPaint textPaintClone = new TextPaint(tv.getPaint());
        float trySize = textPaintClone.getTextSize();

        while (textPaintClone.measureText(text) > avaiWidth) {
            trySize--;
            textPaintClone.setTextSize(trySize);
        }

        Rect rect = new Rect();
        textPaintClone.getTextBounds(text, 0, text.length(), rect);
        //Log.d("文字高度", text + "-【" + trySize + "】-" + rect.height() + "-" + avaiHeight);

        while (rect.height() > avaiHeight * 0.8) {
            //Log.d("文字高度", text + "-【" + trySize + "】-" + rect.height() + "-" + avaiHeight);
            trySize--;
            textPaintClone.setTextSize(trySize);
            textPaintClone.getTextBounds(text, 0, text.length(), rect);
        }

        tv.setTextSize(TypedValue.COMPLEX_UNIT_PX, trySize);
    }

    public static void SetEditTextKeyword(EditText editText) {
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
    }

    public static void SetEditTextKeyword_Date(EditText editText) {
        editText.setFocusable(false);
        editText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Date date = SubeiDateUtils.strToDateLong(editText.getText().toString());
                if (date == null) date = SubeiDateUtils.getNowDate();
                new PupInputDate(editText.getContext(), date, new PupInputDate.Callback() {
                    @Override
                    public void Ok(String date) {
                        editText.setText(date + "");
                    }
                });
            }
        });
    }

    public interface AlertDialogCallback {

        void onYes();

        void onNo();
    }

    public static void AlertDialog(Context context, String title, AlertDialogCallback callback) {

        new AlertDialog.Builder(context).setTitle("信息提示")//设置对话框标题

                .setMessage(title)
                .setPositiveButton("是", new DialogInterface.OnClickListener() {//添加确定按钮

                    @Override
                    public void onClick(DialogInterface dialog, int which) {//确定按钮的响应事件，点击事件没写，自己添加
                        callback.onYes();
                    }
                }).setNegativeButton("否", new DialogInterface.OnClickListener() {//添加返回按钮

                    @Override
                    public void onClick(DialogInterface dialog, int which) {//响应事件，点击事件没写，自己添加
                        callback.onNo();
                    }

                }).show();//在按键响应事件中显示此对话框
    }


}
