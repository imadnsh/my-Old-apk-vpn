package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;
import p000.RunnableC7441j;

/* renamed from: com.vungle.ads.internal.util.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC6340a0 {

    /* renamed from: a */
    public static final Handler f42746a = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public static boolean m28501a() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        return mainLooper.isCurrentThread();
    }

    /* renamed from: b */
    public static final void m28502b(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$tmp0");
        interfaceC13254te0.invoke();
    }

    /* renamed from: a */
    public static void m28500a(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "block");
        if (m28501a()) {
            interfaceC13254te0.invoke();
        } else {
            f42746a.post(new RunnableC7441j(interfaceC13254te0, 8));
        }
    }
}
