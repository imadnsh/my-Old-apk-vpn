package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E70 extends C12360o70 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1783b(java.lang.Object r6, p000.AbstractC0017AF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p000.D70
            if (r0 == 0) goto L13
            r0 = r7
            D70 r0 = (p000.D70) r0
            int r1 = r0.f2446j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2446j = r1
            goto L18
        L13:
            D70 r0 = new D70
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f2444h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f2446j
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.io.FileOutputStream r6 = r0.f2443g
            java.io.FileOutputStream r0 = r0.f2442f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L2b
            goto L61
        L2b:
            r6 = move-exception
            goto L71
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            p000.AbstractC13426uh0.m34954S(r7)
            java.util.concurrent.atomic.AtomicBoolean r7 = r5.f53762c
            boolean r7 = r7.get()
            if (r7 != 0) goto L77
            java.io.FileOutputStream r7 = new java.io.FileOutputStream
            java.io.File r2 = r5.f53760a
            r7.<init>(r2)
            java.io.FileOutputStream r7 = io.sentry.config.AbstractC7152a.m31041k(r7, r2)
            KQ1 r2 = r5.f53761b     // Catch: java.lang.Throwable -> L6f
            Hi2 r4 = new Hi2     // Catch: java.lang.Throwable -> L6f
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L6f
            r0.f2442f = r7     // Catch: java.lang.Throwable -> L6f
            r0.f2443g = r7     // Catch: java.lang.Throwable -> L6f
            r0.f2446j = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r2.writeTo(r6, r4, r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L5f
            return r1
        L5f:
            r6 = r7
            r0 = r6
        L61:
            java.io.FileDescriptor r6 = r6.getFD()     // Catch: java.lang.Throwable -> L2b
            r6.sync()     // Catch: java.lang.Throwable -> L2b
            r6 = 0
            p000.AbstractC8978Ga2.m2713q(r0, r6)
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        L6f:
            r6 = move-exception
            r0 = r7
        L71:
            throw r6     // Catch: java.lang.Throwable -> L72
        L72:
            r7 = move-exception
            p000.AbstractC8978Ga2.m2713q(r0, r6)
            throw r7
        L77:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "This scope has already been closed."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.E70.m1783b(java.lang.Object, AF):java.lang.Object");
    }
}
