package com.vungle.ads.internal.p022ui.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.internal.C6252r1;
import com.vungle.ads.internal.util.AbstractC6344c0;
import p000.AbstractC10379bz0;
import p000.ViewOnClickListenerC7924pv;

/* renamed from: com.vungle.ads.internal.ui.view.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6331k extends LinearLayout {

    /* renamed from: a */
    public final int f42701a;

    /* renamed from: b */
    public final int f42702b;

    /* renamed from: c */
    public final ImageView f42703c;

    /* renamed from: d */
    public ImageView f42704d;

    /* renamed from: e */
    public boolean f42705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6331k(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        int m28510a = AbstractC6344c0.m28510a(context, 20);
        this.f42701a = m28510a;
        this.f42702b = AbstractC6344c0.m28510a(context, 4);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(m28510a, m28510a));
        this.f42703c = imageView;
        setOrientation(0);
        setGravity(16);
    }

    /* renamed from: a */
    public final void m28457a(FrameLayout frameLayout, int i, C6252r1 c6252r1) {
        AbstractC10379bz0.m10865q(frameLayout, "rootView");
        AbstractC10379bz0.m10865q(c6252r1, "nativeAdInternal");
        if (getParent() != null) {
            ViewParent parent = getParent();
            AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        frameLayout.addView(this);
        removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, this.f42701a);
        if (i == 0) {
            layoutParams.gravity = 8388659;
        } else if (i == 1) {
            layoutParams.gravity = 8388661;
        } else if (i == 2) {
            layoutParams.gravity = 8388691;
        } else if (i != 3) {
            layoutParams.gravity = 8388661;
        } else {
            layoutParams.gravity = 8388693;
        }
        setLayoutParams(layoutParams);
        addView(this.f42703c);
        this.f42703c.setOnClickListener(new ViewOnClickListenerC7924pv(c6252r1, 23));
        c6252r1.m28306d(this.f42703c);
        if (c6252r1.m28318u()) {
            ImageView imageView = this.f42704d;
            if (imageView == null) {
                imageView = new ImageView(getContext());
                imageView.setAdjustViewBounds(true);
                this.f42704d = imageView;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.f42701a);
            if (i == 0 || i == 2) {
                layoutParams2.setMarginStart(this.f42702b);
                addView(imageView, layoutParams2);
            } else {
                layoutParams2.setMarginEnd(this.f42702b);
                addView(imageView, 0, layoutParams2);
            }
            c6252r1.m28300a(imageView);
        }
        frameLayout.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    /* renamed from: a */
    public static final void m28455a(C6252r1 c6252r1, View view) {
        AbstractC10379bz0.m10865q(c6252r1, "$nativeAdInternal");
        c6252r1.m28319v();
    }

    /* renamed from: a */
    public final void m28456a() {
        if (this.f42705e) {
            return;
        }
        this.f42705e = true;
        removeAllViews();
        this.f42703c.setImageDrawable(null);
        ImageView imageView = this.f42704d;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        this.f42704d = null;
        if (getParent() != null) {
            ViewParent parent = getParent();
            AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
    }
}
