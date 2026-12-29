package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

/* renamed from: com.google.firebase.concurrent.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC3023c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27328a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f27329b;

    /* renamed from: c */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f27330c;

    public /* synthetic */ RunnableC3023c(Runnable runnable, DelegatingScheduledFuture.Completer completer, int i) {
        this.f27328a = i;
        this.f27329b = runnable;
        this.f27330c = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27328a) {
            case 0:
                DelegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$9(this.f27329b, this.f27330c);
                break;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$0(this.f27329b, this.f27330c);
                break;
            default:
                DelegatingScheduledExecutorService.lambda$scheduleAtFixedRate$6(this.f27329b, this.f27330c);
                break;
        }
    }
}
