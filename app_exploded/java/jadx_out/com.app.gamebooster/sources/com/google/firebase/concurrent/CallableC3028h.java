package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* renamed from: com.google.firebase.concurrent.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class CallableC3028h implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f27346a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f27347b;

    /* renamed from: c */
    public final /* synthetic */ Object f27348c;

    public /* synthetic */ CallableC3028h(Runnable runnable, Object obj, int i) {
        this.f27346a = i;
        this.f27347b = runnable;
        this.f27348c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$submit$0;
        switch (this.f27346a) {
            case 0:
                lambda$submit$0 = LimitedConcurrencyExecutorService.lambda$submit$0(this.f27347b, this.f27348c);
                return lambda$submit$0;
            default:
                return PausableExecutorServiceImpl.lambda$submit$0(this.f27347b, this.f27348c);
        }
    }
}
