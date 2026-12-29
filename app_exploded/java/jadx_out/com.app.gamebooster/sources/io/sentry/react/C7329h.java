package io.sentry.react;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.C6891A0;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.android.core.internal.util.ViewTreeObserverOnDrawListenerC6984h;
import java.util.Objects;

/* renamed from: io.sentry.react.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7329h extends View {

    /* renamed from: h */
    public static final C6926T f49241h = new C6926T("RNSentryOnDrawReporterView");

    /* renamed from: a */
    public final ReactApplicationContext f49242a;

    /* renamed from: b */
    public final C6891A0 f49243b;

    /* renamed from: c */
    public final C6926T f49244c;

    /* renamed from: d */
    public boolean f49245d;

    /* renamed from: e */
    public boolean f49246e;

    /* renamed from: f */
    public boolean f49247f;

    /* renamed from: g */
    public String f49248g;

    public C7329h(ReactApplicationContext reactApplicationContext, C6926T c6926t) {
        super(reactApplicationContext);
        this.f49243b = new C6891A0();
        this.f49245d = false;
        this.f49246e = false;
        this.f49247f = false;
        this.f49248g = null;
        this.f49242a = reactApplicationContext;
        this.f49244c = c6926t;
    }

    /* renamed from: a */
    public final void m31239a() {
        if (this.f49248g == null) {
            return;
        }
        boolean z = this.f49247f;
        C6926T c6926t = f49241h;
        if (z) {
            c6926t.mo30505i(EnumC7361t2.DEBUG, "[TimeToDisplay] Already recorded time to display for spanId: " + this.f49248g, new Object[0]);
            return;
        }
        if (this.f49245d) {
            c6926t.mo30505i(EnumC7361t2.DEBUG, "[TimeToDisplay] Register initial display event emitter.", new Object[0]);
        } else {
            if (!this.f49246e) {
                c6926t.mo30505i(EnumC7361t2.DEBUG, "[TimeToDisplay] Not ready, missing displayType prop.", new Object[0]);
                return;
            }
            c6926t.mo30505i(EnumC7361t2.DEBUG, "[TimeToDisplay] Register full display event emitter.", new Object[0]);
        }
        C6926T c6926t2 = this.f49244c;
        if (c6926t2 == null) {
            c6926t.mo30505i(EnumC7361t2.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, buildInfo is null.", new Object[0]);
            return;
        }
        ReactApplicationContext reactApplicationContext = this.f49242a;
        if (reactApplicationContext == null) {
            c6926t.mo30505i(EnumC7361t2.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, reactContext is null.", new Object[0]);
            return;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            c6926t.mo30505i(EnumC7361t2.DEBUG, "[RNSentryActivityUtils] Given ReactApplicationContext has no activity attached, using CurrentActivityHolder as a fallback.", new Object[0]);
            currentActivity = C6926T.f47825b.m30777a();
        }
        if (currentActivity == null) {
            c6926t.mo30505i(EnumC7361t2.ERROR, "[TimeToDisplay] Won't emit next frame drawn event, activity is null.", new Object[0]);
        } else {
            this.f49247f = true;
            ViewTreeObserverOnDrawListenerC6984h.m30841a(currentActivity, new RunnableC7022t(this, 17), c6926t2);
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("io.sentry", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void setFullDisplay(boolean z) {
        if (z != this.f49246e) {
            this.f49246e = z;
            m31239a();
        }
    }

    public void setInitialDisplay(boolean z) {
        if (z != this.f49245d) {
            this.f49245d = z;
            m31239a();
        }
    }

    public void setParentSpanId(String str) {
        if (Objects.equals(str, this.f49248g)) {
            return;
        }
        this.f49248g = str;
        this.f49247f = false;
        m31239a();
    }
}
