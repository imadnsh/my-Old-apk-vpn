package com.ironsource;

import p000.GD0;

/* renamed from: com.ironsource.r2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5266r2 {

    /* renamed from: a */
    public static final C5266r2 f37143a = new C5266r2();

    /* renamed from: b */
    public static final String f37144b = "trials_fail";

    /* renamed from: c */
    public static final String f37145c = "parsing";

    /* renamed from: d */
    public static final String f37146d = "other";

    /* renamed from: e */
    public static final String f37147e = "disabled";

    /* renamed from: f */
    public static final String f37148f = "-1";

    private C5266r2() {
    }

    /* renamed from: a */
    public final String m23533a(boolean z) {
        return !z ? f37148f : GD0.m2529k("fallback_", System.currentTimeMillis());
    }

    /* renamed from: a */
    public static /* synthetic */ String m23532a(C5266r2 c5266r2, boolean z, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return c5266r2.m23534a(z, num);
    }

    /* renamed from: a */
    public final String m23534a(boolean z, Integer num) {
        if (!z) {
            return f37147e;
        }
        if (num == null || num.intValue() != 1003) {
            if (num == null || num.intValue() != 1008) {
                if (num == null || num.intValue() != 1002) {
                    if (num == null || num.intValue() != 1006) {
                        if (num == null || num.intValue() != 1001) {
                            return f37146d;
                        }
                        return f37144b;
                    }
                    return f37144b;
                }
                return f37145c;
            }
            return f37145c;
        }
        return f37145c;
    }
}
