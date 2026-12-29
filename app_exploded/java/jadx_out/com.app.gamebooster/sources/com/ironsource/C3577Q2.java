package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.C3385F8;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.C5328v;

/* renamed from: com.ironsource.Q2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3577Q2 {

    /* renamed from: a */
    public static C3577Q2 f29604a;

    /* renamed from: com.ironsource.Q2$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f29605a;

        static {
            int[] iArr = new int[C3385F8.a.values().length];
            f29605a = iArr;
            try {
                iArr[C3385F8.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29605a[C3385F8.a.Device.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29605a[C3385F8.a.Controller.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static C3577Q2 m19376a() {
        C3577Q2 c3577q2 = f29604a;
        return c3577q2 == null ? new C3577Q2() : c3577q2;
    }

    /* renamed from: a */
    public boolean m19377a(Activity activity) {
        if (a.f29605a[C5404wa.m24577e().m24582b().ordinal()] != 3) {
            return false;
        }
        try {
            C5328v c5328v = (C5328v) C5053ia.m22031b((Context) activity).mo22040a().m23852k();
            if (c5328v == null) {
                return true;
            }
            c5328v.m24091l("back");
            return true;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return false;
        }
    }
}
