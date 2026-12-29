package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import p000.AbstractC13426uh0;
import p000.AbstractC1609YI;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.RW0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaterialDivider extends View {

    /* renamed from: a */
    public final RW0 f27116a;

    /* renamed from: b */
    public int f27117b;

    /* renamed from: c */
    public int f27118c;

    /* renamed from: d */
    public int f27119d;

    /* renamed from: e */
    public int f27120e;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130969531, 2132018672), attributeSet, 2130969531);
        Context context2 = getContext();
        this.f27116a = new RW0();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context2, attributeSet, AbstractC9615Rv1.f13500u, 2130969531, 2132018672, new int[0]);
        this.f27117b = m29064g0.getDimensionPixelSize(3, getResources().getDimensionPixelSize(2131166050));
        this.f27119d = m29064g0.getDimensionPixelOffset(2, 0);
        this.f27120e = m29064g0.getDimensionPixelOffset(1, 0);
        setDividerColor(AbstractC1609YI.m8529k(context2, m29064g0, 0).getDefaultColor());
        m29064g0.recycle();
    }

    public int getDividerColor() {
        return this.f27118c;
    }

    public int getDividerInsetEnd() {
        return this.f27120e;
    }

    public int getDividerInsetStart() {
        return this.f27119d;
    }

    public int getDividerThickness() {
        return this.f27117b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i;
        super.onDraw(canvas);
        boolean z = getLayoutDirection() == 1;
        int i2 = z ? this.f27120e : this.f27119d;
        if (z) {
            width = getWidth();
            i = this.f27119d;
        } else {
            width = getWidth();
            i = this.f27120e;
        }
        int i3 = width - i;
        int bottom = getBottom() - getTop();
        RW0 rw0 = this.f27116a;
        rw0.setBounds(i2, 0, i3, bottom);
        rw0.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f27117b;
            if (i3 > 0 && measuredHeight != i3) {
                measuredHeight = i3;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i) {
        if (this.f27118c != i) {
            this.f27118c = i;
            this.f27116a.m6417q(ColorStateList.valueOf(i));
            invalidate();
        }
    }

    public void setDividerColorResource(int i) {
        setDividerColor(getContext().getColor(i));
    }

    public void setDividerInsetEnd(int i) {
        this.f27120e = i;
    }

    public void setDividerInsetEndResource(int i) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerInsetStart(int i) {
        this.f27119d = i;
    }

    public void setDividerInsetStartResource(int i) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerThickness(int i) {
        if (this.f27117b != i) {
            this.f27117b = i;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i));
    }
}
