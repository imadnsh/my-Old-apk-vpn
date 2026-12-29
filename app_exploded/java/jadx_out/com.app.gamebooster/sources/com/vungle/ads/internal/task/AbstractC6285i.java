package com.vungle.ads.internal.task;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.executor.InterfaceRunnableC5938h;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC6285i implements InterfaceRunnableC5938h {
    /* renamed from: a */
    public abstract int mo27654a();

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        AbstractC10379bz0.m10865q(obj, C5266r2.f37146d);
        if (!(obj instanceof AbstractC6285i)) {
            return -1;
        }
        return AbstractC10379bz0.m10869u(((AbstractC6285i) obj).mo27654a(), mo27654a());
    }
}
