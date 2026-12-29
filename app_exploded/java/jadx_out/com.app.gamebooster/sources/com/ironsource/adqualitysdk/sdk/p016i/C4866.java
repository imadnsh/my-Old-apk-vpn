package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｯ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4866 {

    /* renamed from: ﻏ */
    public static C4866 f34386;

    /* renamed from: ﻐ */
    public C3963 f34387;

    /* renamed from: ﻛ */
    public ChoreographerFrameCallbackC4881 f34388;

    /* renamed from: ﾒ */
    public boolean f34391;

    /* renamed from: ﾇ */
    public final HashMap f34390 = new HashMap();

    /* renamed from: ｋ */
    public final Handler f34389 = new Handler(Looper.getMainLooper());

    /* renamed from: ﾒ */
    public static synchronized C4866 m21073() {
        C4866 c4866;
        synchronized (C4866.class) {
            try {
                if (f34386 == null) {
                    f34386 = new C4866();
                }
                c4866 = f34386;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4866;
    }

    /* renamed from: ﾒ */
    public static void m21074(C4866 c4866) {
        if (c4866.f34391 || new HashMap(c4866.f34390).isEmpty()) {
            return;
        }
        c4866.f34391 = true;
        AbstractC3865n.m20533(new C4878(c4866));
    }
}
