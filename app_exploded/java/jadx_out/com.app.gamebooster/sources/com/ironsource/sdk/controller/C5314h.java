package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ironsource.C3327C4;
import com.ironsource.C3577Q2;
import com.ironsource.C4957dc;
import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.InterfaceC5135md;
import com.ironsource.sdk.controller.C5328v;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* renamed from: com.ironsource.sdk.controller.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5314h extends FrameLayout implements InterfaceC5135md {

    /* renamed from: a */
    private Context f37486a;

    /* renamed from: b */
    private C5328v f37487b;

    /* renamed from: c */
    private final InterfaceC3528N7 f37488c;

    /* renamed from: com.ironsource.sdk.controller.h$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = C5314h.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.addView(C5314h.this);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.h$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = C5314h.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.removeView(C5314h.this);
            }
        }
    }

    public C5314h(Context context) {
        super(context);
        this.f37488c = C4957dc.m21521o0().mo20255a();
        this.f37486a = context;
        setClickable(true);
    }

    /* renamed from: b */
    private void m23880b() {
        ((Activity) this.f37486a).runOnUiThread(new b());
    }

    private int getNavigationBarPadding() {
        Activity activity = (Activity) this.f37486a;
        try {
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getDrawingRect(rect);
            Rect rect2 = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (this.f37488c.mo19111A(activity) == 1) {
                int i = rect.bottom - rect2.bottom;
                if (i > 0) {
                    return i;
                }
                return 0;
            }
            int i2 = rect.right - rect2.right;
            if (i2 > 0) {
                return i2;
            }
            return 0;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return 0;
        }
    }

    @SuppressLint({"DiscouragedApi", "InternalInsetResource"})
    private int getStatusBarHeight() {
        int identifier;
        try {
            Context context = this.f37486a;
            if (context == null || (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) <= 0) {
                return 0;
            }
            return this.f37486a.getResources().getDimensionPixelSize(identifier);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return 0;
        }
    }

    private int getStatusBarPadding() {
        int statusBarHeight;
        if ((((Activity) this.f37486a).getWindow().getAttributes().flags & 1024) == 0 && (statusBarHeight = getStatusBarHeight()) > 0) {
            return statusBarHeight;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getWindowDecorViewGroup() {
        Activity activity = (Activity) this.f37486a;
        if (activity != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f37487b.m24056I();
        this.f37487b.m24081b(true, C5126m4.i.f35958c0);
    }

    @Override // com.ironsource.InterfaceC5135md
    public boolean onBackButtonPressed() {
        return C3577Q2.m19376a().m19377a((Activity) this.f37486a);
    }

    @Override // com.ironsource.InterfaceC5135md
    public void onCloseRequested() {
        m23880b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f37487b.m24052E();
        this.f37487b.m24081b(false, C5126m4.i.f35958c0);
        C5328v c5328v = this.f37487b;
        if (c5328v != null) {
            c5328v.m24073a(C5328v.v.Gone);
            this.f37487b.m24053F();
            this.f37487b.m24054G();
        }
        removeAllViews();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.ironsource.InterfaceC5135md
    public void onOrientationChanged(String str, int i) {
    }

    /* renamed from: a */
    public void m23881a(C5328v c5328v) {
        this.f37487b = c5328v;
        c5328v.m24066a(this);
        this.f37487b.m24055H();
        this.f37486a = this.f37487b.m24095q();
        m23879a(getStatusBarPadding(), getNavigationBarPadding());
        m23878a();
    }

    /* renamed from: a */
    private void m23878a() {
        ((Activity) this.f37486a).runOnUiThread(new a());
    }

    /* renamed from: a */
    private void m23879a(int i, int i2) {
        try {
            Context context = this.f37486a;
            if (context != null) {
                int mo19111A = this.f37488c.mo19111A(context);
                if (mo19111A == 1) {
                    setPadding(0, i, 0, i2);
                } else if (mo19111A == 2) {
                    setPadding(0, i, i2, 0);
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }
}
