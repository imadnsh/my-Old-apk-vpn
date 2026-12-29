package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ṝ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4594 extends RelativeLayout {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4533 f33493;

    /* renamed from: ﾒ */
    public final /* synthetic */ boolean f33494;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4594(C4533 c4533, Context context, boolean z) {
        super(context);
        this.f33493 = c4533;
        this.f33494 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    public final int getVisibility() {
        if (this.f33494) {
            return 4;
        }
        return super.getVisibility();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C4533.m20874(this.f33493, motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }
}
