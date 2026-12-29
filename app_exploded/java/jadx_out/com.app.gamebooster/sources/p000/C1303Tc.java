package p000;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: Tc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1303Tc {

    /* renamed from: a */
    public final C8061ro f14837a;

    /* renamed from: b */
    public final M11 f14838b;

    /* renamed from: c */
    public final ScheduledExecutorService f14839c;

    /* renamed from: e */
    public long f14841e;

    /* renamed from: f */
    public final C8061ro f14842f;

    /* renamed from: d */
    public boolean f14840d = false;

    /* renamed from: g */
    public final RunnableC1464W3 f14843g = new RunnableC1464W3(this, 6);

    public C1303Tc(C8061ro c8061ro, C8061ro c8061ro2, M11 m11, ScheduledExecutorService scheduledExecutorService) {
        this.f14837a = c8061ro;
        this.f14842f = c8061ro2;
        this.f14838b = m11;
        this.f14839c = scheduledExecutorService;
    }

    /* renamed from: a */
    public final int m7031a() {
        return this.f14837a.f56460c.m35803T();
    }

    /* renamed from: b */
    public final int m7032b(int i) {
        return ((C8183tc) this.f14837a.f56460c.f60442b).f57845e[i];
    }

    /* renamed from: c */
    public final int m7033c() {
        return this.f14837a.f56460c.m35804U();
    }

    /* renamed from: d */
    public final synchronized void m7034d() {
        if (!this.f14840d) {
            this.f14840d = true;
            this.f14839c.schedule(this.f14843g, 1000L, TimeUnit.MILLISECONDS);
        }
    }
}
