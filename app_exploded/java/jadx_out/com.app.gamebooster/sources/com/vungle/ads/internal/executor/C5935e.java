package com.vungle.ads.internal.executor;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.task.AbstractC6285i;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.executor.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5935e extends AbstractC6285i {

    /* renamed from: a */
    public final /* synthetic */ Runnable f41800a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f41801b;

    public C5935e(Runnable runnable, Runnable runnable2) {
        this.f41800a = runnable;
        this.f41801b = runnable2;
    }

    @Override // com.vungle.ads.internal.task.AbstractC6285i
    /* renamed from: a */
    public final int mo27654a() {
        return ((AbstractC6285i) this.f41800a).mo27654a();
    }

    @Override // com.vungle.ads.internal.task.AbstractC6285i, java.lang.Comparable
    public final int compareTo(Object obj) {
        AbstractC10379bz0.m10865q(obj, C5266r2.f37146d);
        if (!(obj instanceof AbstractC6285i)) {
            return 0;
        }
        return AbstractC10379bz0.m10869u(((AbstractC6285i) obj).mo27654a(), mo27654a());
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = C5940j.f41805b;
        Runnable runnable = this.f41800a;
        Runnable runnable2 = this.f41801b;
        try {
            runnable.run();
        } catch (OutOfMemoryError unused) {
            runnable2.run();
        }
    }
}
