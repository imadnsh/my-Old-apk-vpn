package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.ironsource.C3541O2;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ISDemandOnlyBannerLayout extends FrameLayout {

    /* renamed from: a */
    private View f36226a;

    /* renamed from: b */
    private ISBannerSize f36227b;

    /* renamed from: c */
    private String f36228c;

    /* renamed from: d */
    private Activity f36229d;

    /* renamed from: e */
    private boolean f36230e;

    /* renamed from: f */
    private C3541O2 f36231f;

    /* renamed from: com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout$a */
    public class RunnableC5143a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f36232a;

        /* renamed from: b */
        final /* synthetic */ FrameLayout.LayoutParams f36233b;

        public RunnableC5143a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f36232a = view;
            this.f36233b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            ISDemandOnlyBannerLayout.this.removeAllViews();
            ViewParent parent = this.f36232a.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f36232a);
            }
            ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout = ISDemandOnlyBannerLayout.this;
            View view = this.f36232a;
            iSDemandOnlyBannerLayout.f36226a = view;
            iSDemandOnlyBannerLayout.addView(view, 0, this.f36233b);
        }
    }

    public ISDemandOnlyBannerLayout(Activity activity, ISBannerSize iSBannerSize) {
        super(activity);
        this.f36230e = false;
        this.f36229d = activity;
        this.f36227b = iSBannerSize == null ? ISBannerSize.BANNER : iSBannerSize;
        this.f36231f = new C3541O2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    public Activity getActivity() {
        return this.f36229d;
    }

    public ISDemandOnlyBannerListener getBannerDemandOnlyListener() {
        return this.f36231f.m23225a();
    }

    public View getBannerView() {
        return this.f36226a;
    }

    public C3541O2 getListener() {
        return this.f36231f;
    }

    public String getPlacementName() {
        return this.f36228c;
    }

    public ISBannerSize getSize() {
        return this.f36227b;
    }

    public boolean isDestroyed() {
        return this.f36230e;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void removeBannerListener() {
        IronLog.API.info();
        this.f36231f.m23228b((C3541O2) null);
    }

    public void setBannerDemandOnlyListener(ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
        IronLog.API.info();
        this.f36231f.m23228b((C3541O2) iSDemandOnlyBannerListener);
    }

    public void setPlacementName(String str) {
        this.f36228c = str;
    }

    /* renamed from: a */
    public void m22597a() {
        this.f36230e = true;
        this.f36229d = null;
        this.f36227b = null;
        this.f36228c = null;
        this.f36226a = null;
        removeBannerListener();
    }

    private ISDemandOnlyBannerLayout(Context context) {
        super(context);
        this.f36230e = false;
    }

    /* renamed from: a */
    public void m22598a(View view, FrameLayout.LayoutParams layoutParams) {
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new RunnableC5143a(view, layoutParams));
    }
}
