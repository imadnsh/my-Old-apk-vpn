package com.vungle.ads.internal.task;

import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.task.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC6293q implements Runnable {

    /* renamed from: a */
    public WeakReference f42601a;

    public RunnableC6293q(WeakReference weakReference) {
        AbstractC10379bz0.m10865q(weakReference, "runner");
        this.f42601a = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6294r c6294r = (C6294r) this.f42601a.get();
        if (c6294r != null) {
            c6294r.m28387a();
        }
    }
}
