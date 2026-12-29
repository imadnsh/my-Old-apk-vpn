package com.ironsource;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5666h;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.w8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5402w8 extends FrameLayout implements InterfaceC3708X8 {

    /* renamed from: b */
    private static final String f38150b = "IronSourceAdContainer";

    /* renamed from: a */
    private C3313B8 f38151a;

    /* renamed from: com.ironsource.w8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f38152a;

        /* renamed from: b */
        final /* synthetic */ String f38153b;

        public a(String str, String str2) {
            this.f38152a = str;
            this.f38153b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5402w8 c5402w8 = C5402w8.this;
            c5402w8.removeView(c5402w8.f38151a.getPresentingView());
            C5402w8.this.f38151a.mo17818a(this.f38152a, this.f38153b);
            C5402w8.this.f38151a = null;
        }
    }

    public C5402w8(Context context) {
        super(context);
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: c */
    public void mo17825c(JSONObject jSONObject, String str, String str2) throws JSONException {
        this.f38151a.mo17825c(jSONObject, str, str2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41167f, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.ironsource.InterfaceC3708X8
    public WebView getPresentingView() {
        return this.f38151a.getPresentingView();
    }

    public C5364u8 getSize() {
        C3313B8 c3313b8 = this.f38151a;
        return c3313b8 != null ? c3313b8.m17824c() : new C5364u8();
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
        Logger.m24169i(f38150b, "onVisibilityChanged: " + i);
        C3313B8 c3313b8 = this.f38151a;
        if (c3313b8 == null) {
            return;
        }
        try {
            c3313b8.m17821b().m24942a(C5383v8.f38077k, i, isShown());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        Logger.m24169i(f38150b, "onWindowVisibilityChanged: " + i);
        C3313B8 c3313b8 = this.f38151a;
        if (c3313b8 == null) {
            return;
        }
        try {
            c3313b8.m17821b().m24942a(C5383v8.f38078l, i, isShown());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public C5402w8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: b */
    private void m24569b() throws Exception {
        JSONObject jsonObjectInit;
        try {
            jsonObjectInit = this.f38151a.m17821b().m24939a().getJSONObject(C5383v8.f38082p).getJSONObject(C5383v8.f38085s);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        }
        jsonObjectInit.put("adViewId", this.f38151a.m17817a());
        this.f38151a.m17821b().m24945a(C5126m4.h.f35873S, jsonObjectInit);
    }

    /* renamed from: a */
    public void m24571a() throws Exception {
        C3313B8 c3313b8 = this.f38151a;
        if (c3313b8 == null || c3313b8.m17821b() == null) {
            throw new Exception("mAdPresenter or mAdPresenter.getAdViewLogic() are null");
        }
        m24569b();
    }

    public C5402w8(C3313B8 c3313b8, Context context) {
        super(context);
        setLayoutParams(new FrameLayout.LayoutParams(c3313b8.m17824c().m24372c(), c3313b8.m17824c().m24370a()));
        this.f38151a = c3313b8;
        addView(c3313b8.getPresentingView());
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: a */
    public void mo17820a(JSONObject jSONObject, String str, String str2) {
        this.f38151a.mo17820a(jSONObject, str, str2);
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: a */
    public synchronized void mo17818a(String str, String str2) {
        C3313B8 c3313b8 = this.f38151a;
        if (c3313b8 != null && c3313b8.m17821b() != null && this.f38151a.getPresentingView() != null) {
            this.f38151a.m17821b().m24951e();
            C5032h8.f35160a.m21895d(new a(str, str2));
        }
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: a */
    public void mo17819a(String str, String str2, String str3) {
        C3313B8 c3313b8 = this.f38151a;
        if (c3313b8 == null) {
            return;
        }
        c3313b8.mo17819a(str, str2, str3);
    }

    @Override // com.ironsource.InterfaceC3708X8
    /* renamed from: b */
    public void mo17823b(JSONObject jSONObject, String str, String str2) {
        this.f38151a.mo17823b(jSONObject, str, str2);
    }
}
