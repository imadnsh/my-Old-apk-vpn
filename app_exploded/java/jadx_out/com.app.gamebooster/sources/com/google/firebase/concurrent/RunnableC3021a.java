package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

/* renamed from: com.google.firebase.concurrent.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC3021a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27320a;

    /* renamed from: b */
    public final /* synthetic */ Object f27321b;

    /* renamed from: c */
    public final /* synthetic */ Object f27322c;

    public /* synthetic */ RunnableC3021a(int i, Object obj, Object obj2) {
        this.f27320a = i;
        this.f27321b = obj;
        this.f27322c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f27320a) {
            case 0:
                ((CustomThreadFactory) this.f27321b).lambda$newThread$0((Runnable) this.f27322c);
                break;
            case 1:
                DelegatingScheduledExecutorService.lambda$schedule$3((Callable) this.f27321b, (DelegatingScheduledFuture.Completer) this.f27322c);
                break;
            default:
                ((LimitedConcurrencyExecutor) this.f27321b).lambda$decorate$0((Runnable) this.f27322c);
                break;
        }
    }
}
