package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.task.AbstractC6285i;
import java.util.concurrent.Callable;
import p000.AbstractC10379bz0;
import p000.CallableC6414d9;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.executor.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5937g {
    /* renamed from: a */
    public static final InterfaceRunnableC5938h m27777a(Runnable runnable, Runnable runnable2) {
        int i = C5940j.f41805b;
        return runnable instanceof AbstractC6285i ? new C5935e(runnable, runnable2) : new C5936f(runnable, runnable2);
    }

    /* renamed from: b */
    public static Callable m27780b(Callable callable, C5939i c5939i) {
        return new CallableC6414d9(13, callable, c5939i);
    }

    /* renamed from: a */
    public static final Object m27778a(Callable callable, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(callable, "$command");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$failFallback");
        try {
            return callable.call();
        } catch (OutOfMemoryError unused) {
            interfaceC13254te0.invoke();
            return null;
        }
    }
}
