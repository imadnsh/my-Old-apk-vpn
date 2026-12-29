package com.unity3d.coherence;

/* renamed from: com.unity3d.coherence.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC5799b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f41377a;

    public RunnableC5799b(long j) {
        this.f41377a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            CoherenceBridge.warmPlugins(this.f41377a);
        } catch (Throwable unused) {
        }
    }
}
