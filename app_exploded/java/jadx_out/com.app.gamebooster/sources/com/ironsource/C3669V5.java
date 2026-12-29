package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* renamed from: com.ironsource.V5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class C3669V5 {

    /* renamed from: a */
    static final String f30035a = "ironbeast";

    /* renamed from: b */
    static final String f30036b = "outcome";

    /* renamed from: c */
    static final int f30037c = 4;

    /* renamed from: d */
    static final int f30038d = 3;

    /* renamed from: e */
    static final int f30039e = 2;

    /* renamed from: f */
    static final int f30040f = 0;

    /* renamed from: a */
    public static AbstractC4963e m19917a(String str, int i) {
        if (f30035a.equals(str)) {
            return new C3297Aa(i);
        }
        if (f30036b.equals(str)) {
            return new C5258qd(i);
        }
        if (i == 2) {
            return new C3297Aa(i);
        }
        if (i == 3) {
            return new C5258qd(i);
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NATIVE, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i + ")", 2);
        return null;
    }
}
