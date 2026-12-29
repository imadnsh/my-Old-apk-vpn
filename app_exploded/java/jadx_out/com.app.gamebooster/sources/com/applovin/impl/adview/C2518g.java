package com.applovin.impl.adview;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.AbstractC2516e;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.applovin.impl.adview.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2518g extends FrameLayout {

    /* renamed from: a */
    private AbstractC2516e f23305a;

    /* renamed from: b */
    private int f23306b;

    public C2518g(AbstractC2516e.a aVar, Activity activity) {
        super(activity);
        setBackgroundColor(0);
        AbstractC2516e m11753a = AbstractC2516e.m11753a(aVar, activity);
        this.f23305a = m11753a;
        addView(m11753a);
    }

    /* renamed from: a */
    public void m11775a(AbstractC2516e.a aVar) {
        if (aVar == null || aVar == this.f23305a.getStyle()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f23305a.getLayoutParams();
        removeView(this.f23305a);
        AbstractC2516e m11753a = AbstractC2516e.m11753a(aVar, getContext());
        this.f23305a = m11753a;
        addView(m11753a);
        this.f23305a.setLayoutParams(layoutParams);
        this.f23305a.mo11754a(this.f23306b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* renamed from: a */
    public void m11774a(int i, int i2, int i3, int i4) {
        this.f23306b = i;
        int i5 = i2 + i + i3;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i5;
            layoutParams.width = i5;
        } else {
            setLayoutParams(new FrameLayout.LayoutParams(i5, i5));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i, i4);
        layoutParams2.setMargins(i3, i3, i3, 0);
        this.f23305a.setLayoutParams(layoutParams2);
        this.f23305a.mo11754a(i);
    }
}
