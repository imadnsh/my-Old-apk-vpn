package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* renamed from: com.google.firebase.concurrent.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC3024d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27331a;

    /* renamed from: b */
    public final /* synthetic */ DelegatingScheduledExecutorService f27332b;

    /* renamed from: c */
    public final /* synthetic */ Runnable f27333c;

    /* renamed from: d */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f27334d;

    public /* synthetic */ RunnableC3024d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer, int i) {
        this.f27331a = i;
        this.f27332b = delegatingScheduledExecutorService;
        this.f27333c = runnable;
        this.f27334d = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27331a) {
            case 0:
                this.f27332b.lambda$scheduleWithFixedDelay$10(this.f27333c, this.f27334d);
                break;
            case 1:
                this.f27332b.lambda$scheduleAtFixedRate$7(this.f27333c, this.f27334d);
                break;
            default:
                this.f27332b.lambda$schedule$1(this.f27333c, this.f27334d);
                break;
        }
    }
}
