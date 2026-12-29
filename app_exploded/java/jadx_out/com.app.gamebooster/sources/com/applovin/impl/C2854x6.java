package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import p000.AbstractC8323vk;

/* renamed from: com.applovin.impl.x6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2854x6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final Runnable f26305g;

    public C2854x6(C2782l c2782l, String str, Runnable runnable) {
        this(c2782l, false, str, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f26305g.run();
    }

    public C2854x6(C2782l c2782l, boolean z, String str, Runnable runnable) {
        super(AbstractC8323vk.m35202m("TaskRunnable:", str), c2782l, z);
        this.f26305g = runnable;
    }
}
