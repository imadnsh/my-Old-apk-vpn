package com.vungle.ads.internal.executor;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.task.AbstractC6285i;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.executor.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5936f implements InterfaceRunnableC5938h {

    /* renamed from: a */
    public final /* synthetic */ Runnable f41802a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f41803b;

    public C5936f(Runnable runnable, Runnable runnable2) {
        this.f41802a = runnable;
        this.f41803b = runnable2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AbstractC10379bz0.m10865q(obj, C5266r2.f37146d);
        Runnable runnable = this.f41802a;
        if (runnable instanceof AbstractC6285i) {
            return ((AbstractC6285i) runnable).compareTo(obj);
        }
        return 0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = C5940j.f41805b;
        Runnable runnable = this.f41802a;
        Runnable runnable2 = this.f41803b;
        try {
            runnable.run();
        } catch (OutOfMemoryError unused) {
            runnable2.run();
        }
    }
}
