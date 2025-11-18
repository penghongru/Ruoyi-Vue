package com.subei.bt.data.EntityIot;

public class _LayoutParam {
    public int LoyoutWidth = -1;
    public int LoyoutHeight = -1;
    public int GridViewColumnNumber = 1;

    public _LayoutParam() {
    }

    public _LayoutParam(int gridViewColumnNumber) {
        GridViewColumnNumber = gridViewColumnNumber;
    }

    public _LayoutParam(int width, int height, int gridViewColumnNumber) {
        LoyoutWidth = width;
        LoyoutHeight = height;
        GridViewColumnNumber = gridViewColumnNumber;
    }
}
