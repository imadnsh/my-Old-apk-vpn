package p000;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: t70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13178t70 implements InterfaceC1262Sy {

    /* renamed from: a */
    public final File f57559a;

    /* renamed from: b */
    public final KQ1 f57560b;

    /* renamed from: c */
    public final VU1 f57561c;

    /* renamed from: d */
    public final C7684ma f57562d;

    /* renamed from: e */
    public final AtomicBoolean f57563e;

    /* renamed from: f */
    public final C11537j41 f57564f;

    public C13178t70(File file, KQ1 kq1, VU1 vu1, C7684ma c7684ma) {
        AbstractC10379bz0.m10865q(kq1, "serializer");
        AbstractC10379bz0.m10865q(vu1, "coordinator");
        this.f57559a = file;
        this.f57560b = kq1;
        this.f57561c = vu1;
        this.f57562d = c7684ma;
        this.f57563e = new AtomicBoolean(false);
        this.f57564f = new C11537j41();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|40|41|(1:43)(1:44))(2:53|54))|14|15|16|(2:(1:19)|20)(1:22)))|56|6|7|(0)(0)|14|15|16|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:22:0x007a, B:28:0x008b, B:31:0x0088, B:27:0x0083), top: B:7:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [t70] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, r70] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [t70] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [cK] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m34580a(p000.C2008cK r8, p000.AbstractC0017AF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.C12852r70
            if (r0 == 0) goto L13
            r0 = r9
            r70 r0 = (p000.C12852r70) r0
            int r1 = r0.f55967k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f55967k = r1
            goto L18
        L13:
            r70 r0 = new r70
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f55965i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f55967k
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            boolean r8 = r0.f55964h
            o70 r1 = r0.f55963g
            t70 r0 = r0.f55962f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L2e
            goto L6a
        L2e:
            r9 = move-exception
            goto L83
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            p000.AbstractC13426uh0.m34954S(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.f57563e
            boolean r9 = r9.get()
            if (r9 != 0) goto L99
            j41 r9 = r7.f57564f
            boolean r9 = r9.m31420f()
            o70 r2 = new o70     // Catch: java.lang.Throwable -> L8c
            java.io.File r5 = r7.f57559a     // Catch: java.lang.Throwable -> L8c
            KQ1 r6 = r7.f57560b     // Catch: java.lang.Throwable -> L8c
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L8c
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L7d
            r0.f55962f = r7     // Catch: java.lang.Throwable -> L7d
            r0.f55963g = r2     // Catch: java.lang.Throwable -> L7d
            r0.f55964h = r9     // Catch: java.lang.Throwable -> L7d
            r0.f55967k = r3     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r8 = r8.invoke(r2, r5, r0)     // Catch: java.lang.Throwable -> L7d
            if (r8 != r1) goto L65
            return r1
        L65:
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L6a:
            r1.close()     // Catch: java.lang.Throwable -> L6f
            r1 = r4
            goto L70
        L6f:
            r1 = move-exception
        L70:
            if (r1 != 0) goto L7a
            if (r8 == 0) goto L79
            j41 r8 = r0.f57564f
            r8.m31421g(r4)
        L79:
            return r9
        L7a:
            throw r1     // Catch: java.lang.Throwable -> L7b
        L7b:
            r9 = move-exception
            goto L91
        L7d:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L83:
            r1.close()     // Catch: java.lang.Throwable -> L87
            goto L8b
        L87:
            r1 = move-exception
            p000.C90.m1089h(r9, r1)     // Catch: java.lang.Throwable -> L7b
        L8b:
            throw r9     // Catch: java.lang.Throwable -> L7b
        L8c:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
        L91:
            if (r8 == 0) goto L98
            j41 r8 = r0.f57564f
            r8.m31421g(r4)
        L98:
            throw r9
        L99:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "StorageConnection has already been disposed."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13178t70.m34580a(cK, AF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00da A[Catch: all -> 0x011a, IOException -> 0x011c, TRY_ENTER, TryCatch #5 {all -> 0x011a, blocks: (B:18:0x00da, B:20:0x00e0, B:23:0x00e3, B:25:0x00f9, B:26:0x0119, B:32:0x0127, B:60:0x0136, B:62:0x013c, B:63:0x013f, B:39:0x0134, B:42:0x0131, B:47:0x0096, B:49:0x00b2), top: B:46:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0127 A[Catch: all -> 0x011a, IOException -> 0x011c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x011a, blocks: (B:18:0x00da, B:20:0x00e0, B:23:0x00e3, B:25:0x00f9, B:26:0x0119, B:32:0x0127, B:60:0x0136, B:62:0x013c, B:63:0x013f, B:39:0x0134, B:42:0x0131, B:47:0x0096, B:49:0x00b2), top: B:46:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m34581b(p000.C8562zK r13, p000.AbstractC0017AF r14) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13178t70.m34581b(zK, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC1262Sy
    public final void close() {
        this.f57563e.set(true);
        this.f57562d.invoke();
    }
}
