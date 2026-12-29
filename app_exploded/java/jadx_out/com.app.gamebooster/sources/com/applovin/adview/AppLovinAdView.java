package com.applovin.adview;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinAdView extends RelativeLayout {
    public static final String NAMESPACE = "http://schemas.applovin.com/android/1.0";

    /* renamed from: a */
    private C2508a f23076a;

    public AppLovinAdView(AppLovinAdSize appLovinAdSize) {
        this(appLovinAdSize, (String) null);
    }

    /* renamed from: a */
    private void m11440a(AppLovinAdSize appLovinAdSize, String str, AppLovinSdk appLovinSdk, Context context, AttributeSet attributeSet) {
        if (isInEditMode()) {
            m11439a(attributeSet, context);
            return;
        }
        C2508a c2508a = new C2508a();
        this.f23076a = c2508a;
        c2508a.m11677a(this, context, appLovinAdSize, str, appLovinSdk, attributeSet);
    }

    public void destroy() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11688b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public C2508a getController() {
        return this.f23076a;
    }

    public AppLovinAdSize getSize() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            return c2508a.m11702k();
        }
        return null;
    }

    public String getZoneId() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            return c2508a.m11703l();
        }
        return null;
    }

    public void loadNextAd() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11704t();
        } else {
            C2803p.m15047i("AppLovinSdk", "Unable to load next ad: AppLovinAdView is not initialized.");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11669A();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11670B();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.RelativeLayout, android.view.View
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
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11695c(z);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11691c(i);
        }
    }

    public void pause() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11671C();
        }
    }

    public void renderAd(AppLovinAd appLovinAd) {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11694c(appLovinAd);
        }
    }

    public void resume() {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11672D();
        }
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11682a(appLovinAdClickListener);
        }
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11683a(appLovinAdDisplayListener);
        }
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11684a(appLovinAdLoadListener);
        }
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener appLovinAdViewEventListener) {
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11678a(appLovinAdViewEventListener);
        }
    }

    public void setExtraInfo(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        C2508a c2508a = this.f23076a;
        if (c2508a != null) {
            c2508a.m11686a(str, obj);
        }
    }

    @Override // android.view.View
    public String toString() {
        return "AppLovinAdView{zoneId='" + getZoneId() + "\", size=" + getSize() + '}';
    }

    public AppLovinAdView(AppLovinAdSize appLovinAdSize, String str) {
        super(C2782l.m14609p());
        m11440a(appLovinAdSize, str, AppLovinSdk.getInstance(C2782l.m14609p()), C2782l.m14609p(), null);
    }

    public AppLovinAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppLovinAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m11440a(null, null, null, context, attributeSet);
    }

    /* renamed from: a */
    private void m11439a(AttributeSet attributeSet, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int applyDimension = (int) TypedValue.applyDimension(1, 50.0f, displayMetrics);
        TextView textView = new TextView(context);
        textView.setBackgroundColor(Color.rgb(220, 220, 220));
        textView.setTextColor(-16777216);
        textView.setText("AppLovin Ad");
        textView.setGravity(17);
        addView(textView, i, applyDimension);
    }

    @Deprecated
    public AppLovinAdView(AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinAdSize, (String) null, context);
    }

    @Deprecated
    public AppLovinAdView(AppLovinAdSize appLovinAdSize, String str, Context context) {
        super(context);
        m11440a(appLovinAdSize, str, null, context, null);
    }

    @Deprecated
    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, Context context) {
        this(appLovinSdk, appLovinAdSize, null, context);
    }

    @Deprecated
    public AppLovinAdView(AppLovinSdk appLovinSdk, AppLovinAdSize appLovinAdSize, String str, Context context) {
        super(context.getApplicationContext());
        m11440a(appLovinAdSize, str, appLovinSdk, context, null);
    }
}
