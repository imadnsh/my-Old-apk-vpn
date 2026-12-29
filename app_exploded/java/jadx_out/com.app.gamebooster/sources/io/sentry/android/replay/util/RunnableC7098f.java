package io.sentry.android.replay.util;

import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.replay.util.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC7098f implements Runnable {

    /* renamed from: a */
    public final String f48525a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f48526b;

    public RunnableC7098f(Runnable runnable, String str) {
        AbstractC10379bz0.m10865q(str, "taskName");
        AbstractC10379bz0.m10865q(runnable, "delegate");
        this.f48525a = str;
        this.f48526b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48526b.run();
    }
}
