package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔥ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4432 {

    /* renamed from: ｋ */
    public static C4432 f32838;

    /* renamed from: ﾒ */
    public final C4285 f32840 = new C4285();

    /* renamed from: ﾇ */
    public final C4220 f32839 = new C4220();

    /* renamed from: ﾇ */
    public static synchronized void m20777() {
        synchronized (C4432.class) {
            f32838 = null;
        }
    }

    /* renamed from: ﾒ */
    public static synchronized C4432 m20778() {
        C4432 c4432;
        synchronized (C4432.class) {
            try {
                if (f32838 == null) {
                    f32838 = new C4432();
                }
                c4432 = f32838;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4432;
    }
}
