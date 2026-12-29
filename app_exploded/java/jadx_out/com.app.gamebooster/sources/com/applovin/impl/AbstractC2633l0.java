package com.applovin.impl;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.applovin.impl.adview.AppLovinWebViewBase;
import com.applovin.impl.sdk.C2803p;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.impl.l0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2633l0 extends AppLovinWebViewBase {

    /* renamed from: b */
    private static Boolean f24681b;

    /* renamed from: a */
    private final AtomicReference f24682a;

    public AbstractC2633l0(Context context) {
        super(context);
        this.f24682a = new AtomicReference();
        if (f24681b == null) {
            try {
                WebView.class.getDeclaredMethod("onTouchEvent", MotionEvent.class);
                f24681b = Boolean.TRUE;
            } catch (NoSuchMethodException unused) {
                C2803p.m15046h("AppLovinSdk", "WebView.onTouchEvent() not implemented");
                f24681b = Boolean.FALSE;
            }
        }
    }

    /* renamed from: a */
    public boolean m12876a() {
        return this.f24682a.get() != null;
    }

    @Override // com.applovin.impl.adview.AppLovinWebViewBase, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public MotionEvent getAndClearLastClickEvent() {
        return (MotionEvent) this.f24682a.getAndSet(null);
    }

    public MotionEvent getLastClickEvent() {
        return (MotionEvent) this.f24682a.get();
    }

    @Override // com.applovin.impl.adview.AppLovinWebViewBase, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f24682a.set(MotionEvent.obtain(motionEvent));
        if (f24681b.booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
