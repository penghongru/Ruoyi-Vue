package com.subei.subei_iot.SubeiCamera.utils;

import android.util.Size;

public class CompareSizeByArea implements java.util.Comparator<Size> {
    @Override
    public int compare(Size lhs, Size rhs) {
        return Long.signum((long) lhs.getWidth() * lhs.getHeight() -
                (long) rhs.getWidth() * rhs.getHeight());
    }
}
