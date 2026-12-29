package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* renamed from: com.google.firebase.concurrent.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class CallableC3027g implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f27344a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f27345b;

    public /* synthetic */ CallableC3027g(Runnable runnable, int i) {
        this.f27344a = i;
        this.f27345b = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$submit$1;
        switch (this.f27344a) {
            case 0:
                return LimitedConcurrencyExecutorService.lambda$submit$1(this.f27345b);
            default:
                lambda$submit$1 = PausableExecutorServiceImpl.lambda$submit$1(this.f27345b);
                return lambda$submit$1;
        }
    }
}
