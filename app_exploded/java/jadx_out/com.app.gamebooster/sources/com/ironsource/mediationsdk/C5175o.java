package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.ironsource.C3559P2;
import com.ironsource.InterfaceC3656Ua;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.ironsource.mediationsdk.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5175o extends FrameLayout {

    /* renamed from: a */
    private ISBannerSize f36499a;

    /* renamed from: b */
    private String f36500b;

    /* renamed from: c */
    private boolean f36501c;

    /* renamed from: d */
    private a f36502d;

    /* renamed from: com.ironsource.mediationsdk.o$a */
    public interface a {
        void onWindowFocusChanged(boolean z);
    }

    public C5175o(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f36501c = false;
        this.f36499a = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    /* renamed from: a */
    public void m22837a() {
        this.f36501c = true;
        this.f36499a = null;
        this.f36500b = null;
        this.f36502d = null;
        C3559P2.m19272a().m19295a((InterfaceC3656Ua) null);
    }

    /* renamed from: b */
    public boolean m22838b() {
        return this.f36501c;
    }

    /* renamed from: c */
    public C5175o m22839c() {
        C5175o c5175o = new C5175o(getContext(), this.f36499a);
        c5175o.f36500b = this.f36500b;
        return c5175o;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    public ISBannerSize getSize() {
        return this.f36499a;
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
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        a aVar = this.f36502d;
        if (aVar != null) {
            aVar.onWindowFocusChanged(z);
        }
    }

    public void setBannerSize(ISBannerSize iSBannerSize) {
        this.f36499a = iSBannerSize;
    }

    public C5175o(Context context, ISBannerSize iSBannerSize) {
        super(context);
        this.f36501c = false;
        this.f36499a = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
    }

    public C5175o(Context context) {
        super(context);
        this.f36501c = false;
    }
}
