package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.concurrent.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3025e implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a */
    public final /* synthetic */ int f27335a;

    /* renamed from: b */
    public final /* synthetic */ DelegatingScheduledExecutorService f27336b;

    /* renamed from: c */
    public final /* synthetic */ Runnable f27337c;

    /* renamed from: d */
    public final /* synthetic */ long f27338d;

    /* renamed from: e */
    public final /* synthetic */ long f27339e;

    /* renamed from: f */
    public final /* synthetic */ TimeUnit f27340f;

    public /* synthetic */ C3025e(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j, long j2, TimeUnit timeUnit, int i) {
        this.f27335a = i;
        this.f27336b = delegatingScheduledExecutorService;
        this.f27337c = runnable;
        this.f27338d = j;
        this.f27339e = j2;
        this.f27340f = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        ScheduledFuture lambda$scheduleAtFixedRate$8;
        ScheduledFuture lambda$scheduleWithFixedDelay$11;
        switch (this.f27335a) {
            case 0:
                lambda$scheduleAtFixedRate$8 = this.f27336b.lambda$scheduleAtFixedRate$8(this.f27337c, this.f27338d, this.f27339e, this.f27340f, completer);
                return lambda$scheduleAtFixedRate$8;
            default:
                lambda$scheduleWithFixedDelay$11 = this.f27336b.lambda$scheduleWithFixedDelay$11(this.f27337c, this.f27338d, this.f27339e, this.f27340f, completer);
                return lambda$scheduleWithFixedDelay$11;
        }
    }
}
