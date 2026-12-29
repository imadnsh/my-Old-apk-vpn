package p000;

/* renamed from: yu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14116yu0 implements InterfaceC0487HK {

    /* renamed from: a */
    public final int f61491a;

    /* renamed from: b */
    public final /* synthetic */ C14278zu0 f61492b;

    public C14116yu0(C14278zu0 c14278zu0, int i) {
        this.f61492b = c14278zu0;
        this.f61491a = i;
    }

    @Override // p000.InterfaceC0487HK
    /* renamed from: a */
    public final void mo3050a(InterfaceC0890NJ interfaceC0890NJ) {
        if (this.f61491a == 0) {
            this.f61492b.m34536i(((AbstractC8140t0) interfaceC0890NJ).m34531d());
        }
    }

    @Override // p000.InterfaceC0487HK
    /* renamed from: b */
    public final void mo3051b(InterfaceC0890NJ interfaceC0890NJ) {
        C14278zu0.m36395m(this.f61492b, this.f61491a, interfaceC0890NJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    @Override // p000.InterfaceC0487HK
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3052c(p000.InterfaceC0890NJ r6) {
        /*
            r5 = this;
            boolean r0 = r6.mo4920a()
            if (r0 == 0) goto L6f
            zu0 r0 = r5.f61492b
            int r1 = r5.f61491a
            t0 r6 = (p000.AbstractC8140t0) r6
            boolean r2 = r6.m34533f()
            monitor-enter(r0)
            int r3 = r0.f62102i     // Catch: java.lang.Throwable -> L2b
            NJ r4 = r0.m36397o(r1)     // Catch: java.lang.Throwable -> L2b
            if (r6 != r4) goto L41
            int r4 = r0.f62102i     // Catch: java.lang.Throwable -> L2b
            if (r1 != r4) goto L1e
            goto L41
        L1e:
            NJ r4 = r0.m36398p()     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L2f
            if (r2 == 0) goto L2d
            int r2 = r0.f62102i     // Catch: java.lang.Throwable -> L2b
            if (r1 >= r2) goto L2d
            goto L2f
        L2b:
            r6 = move-exception
            goto L6d
        L2d:
            r2 = r3
            goto L32
        L2f:
            r0.f62102i = r1     // Catch: java.lang.Throwable -> L2b
            r2 = r1
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L33:
            if (r3 <= r2) goto L42
            NJ r4 = r0.m36396n(r3)
            if (r4 == 0) goto L3e
            r4.close()
        L3e:
            int r3 = r3 + (-1)
            goto L33
        L41:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L42:
            NJ r2 = r0.m36398p()
            if (r6 != r2) goto L59
            if (r1 != 0) goto L52
            boolean r1 = r6.m34533f()
            if (r1 == 0) goto L52
            r1 = 1
            goto L53
        L52:
            r1 = 0
        L53:
            java.util.Map r6 = r6.f57492a
            r2 = 0
            r0.m34537j(r2, r1, r6)
        L59:
            java.util.concurrent.atomic.AtomicInteger r6 = r0.f62104k
            int r6 = r6.incrementAndGet()
            int r1 = r0.f62103j
            if (r6 != r1) goto L7f
            java.lang.Throwable r6 = r0.f62105l
            if (r6 == 0) goto L7f
            java.util.Map r1 = r0.f62106m
            r0.m34535h(r6, r1)
            return
        L6d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r6
        L6f:
            r0 = r6
            t0 r0 = (p000.AbstractC8140t0) r0
            boolean r0 = r0.m34533f()
            if (r0 == 0) goto L7f
            zu0 r0 = r5.f61492b
            int r1 = r5.f61491a
            p000.C14278zu0.m36395m(r0, r1, r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14116yu0.mo3052c(NJ):void");
    }
}
