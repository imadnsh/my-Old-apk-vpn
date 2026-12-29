package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.TextView;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4533 {

    /* renamed from: ﻐ */
    public static C4533 f33275;

    /* renamed from: ﻛ */
    public static final String f33276 = StringFog.decrypt("/bvjOlBaEyzPtOQUWEUzJtSy/gtURDEq2bI=\n", "uteMWDE2R0M=\n");

    /* renamed from: ﾒ */
    public C4620 f33279;

    /* renamed from: ﾇ */
    public final WeakHashMap f33278 = new WeakHashMap();

    /* renamed from: ｋ */
    public C3892w f33277 = new C3892w(-1, -1, -1, -1);

    /* renamed from: ﾒ */
    public static void m20875(C4533 c4533, ViewGroup viewGroup, ViewOnLayoutChangeListenerC4602 viewOnLayoutChangeListenerC4602) {
        JSONObject jSONObject;
        c4533.getClass();
        if (viewGroup != null) {
            try {
                if (viewGroup.getChildCount() != 0) {
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        if (viewGroup.getChildAt(i) instanceof TextView) {
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                String str = f33276;
                AbstractC4050.m20627(str, str, StringFog.decrypt("D/mo4hGFRV4v6LHkDcIGXyyrjOQG0mFEJf6qrQDKSEIr4rT+Q8pIWjOrjugb0XBfL/yp\n", "SovajWOlJjY=\n"), th, null, false);
            }
            C4623 c4623 = (C4623) AbstractC4622.m20895();
            synchronized (c4623) {
                jSONObject = c4623.f32993;
            }
            if (jSONObject.optBoolean(StringFog.decrypt("P/ZW\n", "TJkhxM6jRiY=\n"), false)) {
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                if (layoutParams instanceof WindowManager.LayoutParams) {
                    WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
                    int i2 = layoutParams2.type;
                    if ((layoutParams2.flags & 16) != 0 || i2 == 2005 || i2 == 2003 || i2 == 2038) {
                        return;
                    }
                }
            }
            Activity m20551 = AbstractC3869o0.m20551(viewGroup);
            if (C3889v.m20573().m20576(m20551)) {
                if (viewGroup.findViewById(160766228) == null) {
                    c4533.m20879(viewGroup, viewOnLayoutChangeListenerC4602);
                }
            } else if (C3889v.m20573().m20574(m20551)) {
                new Handler(Looper.getMainLooper()).post(new C4584(c4533, viewGroup, new C4587(c4533), viewOnLayoutChangeListenerC4602));
            }
        }
    }

    /* renamed from: ﻛ */
    public final synchronized void m20876() {
        try {
            if (this.f33279 != null) {
                for (ViewGroup viewGroup : this.f33278.keySet()) {
                    ViewParent parent = viewGroup.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(viewGroup);
                    }
                }
                this.f33278.clear();
                C4424.m20767().m20768(this.f33279);
                this.f33279 = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ｋ */
    public final synchronized void m20877() {
        if (this.f33279 == null) {
            this.f33279 = new C4620(this);
            C4424.m20767().m20769(this.f33279);
        }
    }

    /* renamed from: ﾇ */
    public final synchronized C3892w m20878() {
        return this.f33277;
    }

    /* renamed from: ﾒ */
    public static void m20874(C4533 c4533, MotionEvent motionEvent) {
        c4533.getClass();
        try {
            AbstractC3865n.m20533(new C4579(c4533, MotionEvent.obtain(motionEvent)));
        } catch (Throwable th) {
            AbstractC4831.m21035(f33276, StringFog.decrypt("qmOUmcu1Vr+bZY+Y3rVFtZpyjtbL9EaCz36U1sv0RoM=\n", "7xHm9rmVMdo=\n"), th, false);
        }
    }

    /* renamed from: ﾒ */
    public static synchronized C4533 m20873() {
        C4533 c4533;
        synchronized (C4533.class) {
            try {
                if (f33275 == null) {
                    f33275 = new C4533();
                }
                c4533 = f33275;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4533;
    }

    /* renamed from: ﾒ */
    public final void m20879(ViewGroup viewGroup, ViewOnLayoutChangeListenerC4602 viewOnLayoutChangeListenerC4602) {
        C4594 c4594 = new C4594(this, viewGroup.getContext(), AbstractC4622.m20895().mo20901());
        c4594.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        synchronized (this) {
            this.f33278.put(c4594, new Object());
        }
        c4594.setId(160766228);
        new Handler(Looper.getMainLooper()).post(new C4591(viewGroup, c4594, viewOnLayoutChangeListenerC4602));
    }
}
