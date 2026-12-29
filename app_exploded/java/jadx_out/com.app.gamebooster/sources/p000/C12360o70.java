package p000;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: o70, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C12360o70 implements InterfaceC1262Sy {

    /* renamed from: a */
    public final File f53760a;

    /* renamed from: b */
    public final KQ1 f53761b;

    /* renamed from: c */
    public final AtomicBoolean f53762c;

    public C12360o70(File file, KQ1 kq1) {
        AbstractC10379bz0.m10865q(kq1, "serializer");
        this.f53760a = file;
        this.f53761b = kq1;
        this.f53762c = new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(4:11|12|13|14)(2:17|18))(3:19|20|21))(2:32|(6:36|37|39|40|(1:42)|43)(2:34|35))|22|23))|63|6|7|(0)(0)|22|23|(3:(0)|(1:58)|(1:28))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0074, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [o70] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, o70] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v3, types: [o70] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Closeable] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object m32944a(p000.C12360o70 r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.C12197n70
            if (r0 == 0) goto L13
            r0 = r8
            n70 r0 = (p000.C12197n70) r0
            int r1 = r0.f52951j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52951j = r1
            goto L18
        L13:
            n70 r0 = new n70
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f52949h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f52951j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.f52947f
            java.io.Closeable r7 = (java.io.Closeable) r7
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L30
            goto La3
        L30:
            r8 = move-exception
            goto La7
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.io.FileInputStream r7 = r0.f52948g
            java.lang.Object r2 = r0.f52947f
            o70 r2 = (p000.C12360o70) r2
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L45
            goto L70
        L45:
            r8 = move-exception
            goto L7b
        L47:
            p000.AbstractC13426uh0.m34954S(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.f53762c
            boolean r8 = r8.get()
            if (r8 != 0) goto Lb2
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L81
            java.io.File r2 = r7.f53760a     // Catch: java.io.FileNotFoundException -> L81
            r8.<init>(r2)     // Catch: java.io.FileNotFoundException -> L81
            java.io.FileInputStream r8 = io.sentry.config.AbstractC7152a.m31037g(r8, r2)     // Catch: java.io.FileNotFoundException -> L81
            KQ1 r2 = r7.f53761b     // Catch: java.lang.Throwable -> L76
            r0.f52947f = r7     // Catch: java.lang.Throwable -> L76
            r0.f52948g = r8     // Catch: java.lang.Throwable -> L76
            r0.f52951j = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r2 = r2.readFrom(r8, r0)     // Catch: java.lang.Throwable -> L76
            if (r2 != r1) goto L6c
            goto La2
        L6c:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L70:
            p000.AbstractC8978Ga2.m2713q(r7, r5)     // Catch: java.io.FileNotFoundException -> L74
            return r8
        L74:
            r7 = r2
            goto L81
        L76:
            r2 = move-exception
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L7b:
            throw r8     // Catch: java.lang.Throwable -> L7c
        L7c:
            r4 = move-exception
            p000.AbstractC8978Ga2.m2713q(r7, r8)     // Catch: java.io.FileNotFoundException -> L74
            throw r4     // Catch: java.io.FileNotFoundException -> L74
        L81:
            java.io.File r8 = r7.f53760a
            KQ1 r2 = r7.f53761b
            boolean r8 = r8.exists()
            if (r8 == 0) goto Lad
            java.io.FileInputStream r8 = new java.io.FileInputStream
            java.io.File r7 = r7.f53760a
            r8.<init>(r7)
            java.io.FileInputStream r7 = io.sentry.config.AbstractC7152a.m31037g(r8, r7)
            r0.f52947f = r7     // Catch: java.lang.Throwable -> L30
            r0.f52948g = r5     // Catch: java.lang.Throwable -> L30
            r0.f52951j = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r2.readFrom(r7, r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto La3
        La2:
            return r1
        La3:
            p000.AbstractC8978Ga2.m2713q(r7, r5)
            return r8
        La7:
            throw r8     // Catch: java.lang.Throwable -> La8
        La8:
            r0 = move-exception
            p000.AbstractC8978Ga2.m2713q(r7, r8)
            throw r0
        Lad:
            java.lang.Object r7 = r2.getDefaultValue()
            return r7
        Lb2:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "This scope has already been closed."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12360o70.m32944a(o70, AF):java.lang.Object");
    }

    @Override // p000.InterfaceC1262Sy
    public final void close() {
        this.f53762c.set(true);
    }
}
