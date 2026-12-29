package com.ironsource;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.S8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3618S8 extends FrameLayout {

    /* renamed from: a */
    private final String f29788a;

    /* renamed from: b */
    private a f29789b;

    /* renamed from: com.ironsource.S8$a */
    public interface a {
        /* renamed from: a */
        void mo19580a(C3662Ug c3662Ug);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3618S8(Context context) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f29788a = "ISNNativeAdContainer";
    }

    /* renamed from: a */
    private final C3662Ug m19579a() {
        return new C3662Ug(getVisibility() == 0, getWindowVisibility() == 0, isShown());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final a getListener$mediationsdk_release() {
        return this.f29789b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        AbstractC10379bz0.m10865q(view, "changedView");
        Logger.m24169i(this.f29788a, "onVisibilityChanged: " + i);
        a aVar = this.f29789b;
        if (aVar != null) {
            aVar.mo19580a(m19579a());
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        Logger.m24169i(this.f29788a, "onWindowVisibilityChanged: " + i);
        a aVar = this.f29789b;
        if (aVar != null) {
            aVar.mo19580a(m19579a());
        }
    }

    public final void setListener$mediationsdk_release(a aVar) {
        this.f29789b = aVar;
    }
}
