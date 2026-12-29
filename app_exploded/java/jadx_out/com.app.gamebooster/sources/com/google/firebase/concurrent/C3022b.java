package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.concurrent.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C3022b implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a */
    public final /* synthetic */ int f27323a;

    /* renamed from: b */
    public final /* synthetic */ DelegatingScheduledExecutorService f27324b;

    /* renamed from: c */
    public final /* synthetic */ long f27325c;

    /* renamed from: d */
    public final /* synthetic */ TimeUnit f27326d;

    /* renamed from: e */
    public final /* synthetic */ Object f27327e;

    public /* synthetic */ C3022b(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Object obj, long j, TimeUnit timeUnit, int i) {
        this.f27323a = i;
        this.f27324b = delegatingScheduledExecutorService;
        this.f27327e = obj;
        this.f27325c = j;
        this.f27326d = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        ScheduledFuture lambda$schedule$2;
        ScheduledFuture lambda$schedule$5;
        switch (this.f27323a) {
            case 0:
                lambda$schedule$2 = this.f27324b.lambda$schedule$2((Runnable) this.f27327e, this.f27325c, this.f27326d, completer);
                return lambda$schedule$2;
            default:
                lambda$schedule$5 = this.f27324b.lambda$schedule$5((Callable) this.f27327e, this.f27325c, this.f27326d, completer);
                return lambda$schedule$5;
        }
    }
}
