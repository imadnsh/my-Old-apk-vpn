package com.vungle.ads.internal.executor;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.vungle.ads.internal.executor.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5934d implements InterfaceC5931a {

    /* renamed from: a */
    public C5940j f41791a;

    /* renamed from: b */
    public C5940j f41792b;

    /* renamed from: c */
    public C5940j f41793c;

    /* renamed from: d */
    public C5940j f41794d;

    /* renamed from: e */
    public C5940j f41795e;

    /* renamed from: f */
    public C5940j f41796f;

    /* renamed from: g */
    public C5940j f41797g;

    /* renamed from: h */
    public C5940j f41798h;

    /* renamed from: i */
    public C5940j f41799i;

    public C5934d() {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f41793c = new C5940j(availableProcessors, availableProcessors, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_jr"));
        this.f41791a = new C5940j(1, 1, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_io"));
        this.f41799i = new C5940j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_api"));
        this.f41794d = new C5940j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_logger"));
        this.f41792b = new C5940j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_background"));
        this.f41795e = new C5940j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_ua"));
        this.f41796f = new C5940j(4, 4, 1L, timeUnit, new PriorityBlockingQueue(), new ThreadFactoryC5933c("vng_down"));
        this.f41797g = new C5940j(2, 2, 1L, timeUnit, new PriorityBlockingQueue(), new ThreadFactoryC5933c("vng_pre_down"));
        this.f41798h = new C5940j(1, 1, 10L, timeUnit, new LinkedBlockingQueue(), new ThreadFactoryC5933c("vng_ol"));
    }

    /* renamed from: a */
    public final C5940j m27771a() {
        return this.f41799i;
    }

    /* renamed from: b */
    public final C5940j m27772b() {
        return this.f41792b;
    }

    /* renamed from: c */
    public final C5940j m27773c() {
        return this.f41791a;
    }

    /* renamed from: d */
    public final C5940j m27774d() {
        return this.f41793c;
    }

    /* renamed from: e */
    public final C5940j m27775e() {
        return this.f41794d;
    }

    /* renamed from: f */
    public final C5940j m27776f() {
        return this.f41798h;
    }
}
