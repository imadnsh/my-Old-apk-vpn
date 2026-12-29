package p000;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C22;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class D22 implements InterfaceC9922Xn0 {

    /* renamed from: k */
    public static final /* synthetic */ int f2387k = 0;

    /* renamed from: a */
    public final InterfaceC11165gp0 f2388a;

    /* renamed from: b */
    public final InterfaceC12297nm0 f2389b;

    /* renamed from: c */
    public final InterfaceC9864Wl0 f2390c;

    /* renamed from: d */
    public final C13980y22 f2391d;

    /* renamed from: e */
    public final C7875pD f2392e;

    /* renamed from: f */
    public final InterfaceC9546Qo0 f2393f;

    /* renamed from: g */
    public final M81 f2394g;

    /* renamed from: h */
    public final InterfaceC10503cm0 f2395h;

    /* renamed from: i */
    public final QD0 f2396i;

    /* renamed from: j */
    public final C9550Qq0 f2397j;

    /* renamed from: D22$a */
    public static final class C0202a {
        public /* synthetic */ C0202a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0202a() {
        }
    }

    static {
        new C0202a(null);
    }

    public D22(InterfaceC11165gp0 interfaceC11165gp0, InterfaceC12297nm0 interfaceC12297nm0, InterfaceC9864Wl0 interfaceC9864Wl0, C13980y22 c13980y22, C7875pD c7875pD, InterfaceC9546Qo0 interfaceC9546Qo0, M81 m81, InterfaceC10503cm0 interfaceC10503cm0, QD0 qd0, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(interfaceC11165gp0, "_subscriptionBackend");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c13980y22, "_subscriptionModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9546Qo0, "_buildUserService");
        AbstractC10379bz0.m10865q(m81, "_newRecordState");
        AbstractC10379bz0.m10865q(interfaceC10503cm0, "_consistencyManager");
        AbstractC10379bz0.m10865q(qd0, "_jwtTokenStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "_identityVerificationService");
        this.f2388a = interfaceC11165gp0;
        this.f2389b = interfaceC12297nm0;
        this.f2390c = interfaceC9864Wl0;
        this.f2391d = c13980y22;
        this.f2392e = c7875pD;
        this.f2393f = interfaceC9546Qo0;
        this.f2394g = m81;
        this.f2395h = interfaceC10503cm0;
        this.f2396i = qd0;
        this.f2397j = c9550Qq0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p000.InterfaceC9922Xn0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo1452a(java.util.List r14, p000.InterfaceC8489yF r15) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.D22.mo1452a(java.util.List, yF):java.lang.Object");
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: b */
    public final List mo1453b() {
        return Uv2.m7484S("create-subscription", "update-subscription", "delete-subscription", "transfer-subscription");
    }

    /* renamed from: c */
    public final C22 m1454c(L22 l22) {
        int i = E22.f3109b[l22.ordinal()];
        if (i == 1) {
            return C22.SMS;
        }
        if (i == 2) {
            return C22.EMAIL;
        }
        C22.C0135a c0135a = C22.Companion;
        EnumC11971lm0 m29774a = ((C6630gT) this.f2389b).m29774a();
        c0135a.getClass();
        return C22.C0135a.m999a(m29774a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01b4, code lost:
    
        if (p000.Ti2.f14964a == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01c7 A[Catch: BackendException -> 0x0040, TryCatch #0 {BackendException -> 0x0040, blocks: (B:14:0x003b, B:15:0x01b7, B:17:0x01c7, B:18:0x01ce, B:20:0x01e2, B:21:0x01eb, B:28:0x0056, B:29:0x016a, B:31:0x016e, B:33:0x0180, B:35:0x018a, B:39:0x01a3), top: B:8:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01e2 A[Catch: BackendException -> 0x0040, TryCatch #0 {BackendException -> 0x0040, blocks: (B:14:0x003b, B:15:0x01b7, B:17:0x01c7, B:18:0x01ce, B:20:0x01e2, B:21:0x01eb, B:28:0x0056, B:29:0x016a, B:31:0x016e, B:33:0x0180, B:35:0x018a, B:39:0x01a3), top: B:8:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x016e A[Catch: BackendException -> 0x0040, TryCatch #0 {BackendException -> 0x0040, blocks: (B:14:0x003b, B:15:0x01b7, B:17:0x01c7, B:18:0x01ce, B:20:0x01e2, B:21:0x01eb, B:28:0x0056, B:29:0x016a, B:31:0x016e, B:33:0x0180, B:35:0x018a, B:39:0x01a3), top: B:8:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0180 A[Catch: BackendException -> 0x0040, TryCatch #0 {BackendException -> 0x0040, blocks: (B:14:0x003b, B:15:0x01b7, B:17:0x01c7, B:18:0x01ce, B:20:0x01e2, B:21:0x01eb, B:28:0x0056, B:29:0x016a, B:31:0x016e, B:33:0x0180, B:35:0x018a, B:39:0x01a3), top: B:8:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005b  */
    /* JADX WARN: Type inference failed for: r4v0, types: [Wl0] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1455d(p000.C7728nH r30, java.util.List r31, p000.AbstractC0017AF r32) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.D22.m1455d(nH, java.util.List, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1456e(p000.C1291TQ r13, p000.AbstractC0017AF r14) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.D22.m1456e(TQ, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1457f(p000.C13742wd2 r11, p000.AbstractC0017AF r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof p000.I22
            if (r0 == 0) goto L14
            r0 = r12
            I22 r0 = (p000.I22) r0
            int r1 = r0.f6166h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f6166h = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            I22 r0 = new I22
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r7.f6164f
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f6166h
            r8 = 1
            if (r1 == 0) goto L34
            if (r1 != r8) goto L2c
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            goto L5e
        L29:
            r0 = move-exception
            r11 = r0
            goto L6c
        L2c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L34:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.String r12 = r11.getOnesignalId()
            QD0 r1 = r10.f2396i
            Qq0 r2 = r10.f2397j
            Cz0 r12 = p000.W20.m7818a(r11, r12, r1, r2)
            gp0 r1 = r10.f2388a     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            java.lang.String r2 = r11.getAppId()     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            java.lang.String r3 = r11.getSubscriptionId()     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            java.lang.String r4 = r12.f2342a     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            java.lang.String r5 = r12.f2343b     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            java.lang.String r6 = r12.f2344c     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            r7.f6166h = r8     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            o22 r1 = (p000.C12347o22) r1     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            java.lang.Object r11 = r1.m32898d(r2, r3, r4, r5, r6, r7)     // Catch: com.onesignal.common.exceptions.BackendException -> L29
            if (r11 != r0) goto L5e
            return r0
        L5e:
            O20 r1 = new O20
            P20 r2 = p000.P20.SUCCESS
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L6c:
            t81 r12 = p000.C13182t81.f57574a
            r12.getClass()
            int r12 = r11.f38453a
            t81$a r12 = p000.C13182t81.m34582a(r12)
            int[] r0 = p000.E22.f3108a
            int r12 = r12.ordinal()
            r12 = r0[r12]
            if (r12 == r8) goto La1
            r0 = 4
            if (r12 == r0) goto L92
            O20 r1 = new O20
            P20 r2 = p000.P20.FAIL_NORETRY
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            goto Laf
        L92:
            O20 r2 = new O20
            P20 r3 = p000.P20.FAIL_UNAUTHORIZED
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            java.lang.Integer r6 = r11.f38455c
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r1 = r2
            goto Laf
        La1:
            O20 r3 = new O20
            P20 r4 = p000.P20.FAIL_RETRY
            r8 = 6
            r9 = 0
            r5 = 0
            r6 = 0
            java.lang.Integer r7 = r11.f38455c
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r1 = r3
        Laf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.D22.m1457f(wd2, AF):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(3:(5:(1:(1:12)(2:64|65))(1:66)|13|14|15|16)(4:67|68|69|70)|20|(2:22|(2:24|(2:26|27)(10:28|(2:30|(3:34|(3:37|(3:39|40|41)(1:42)|35)|43))|44|(1:46)|(1:48)|(1:50)(2:56|(1:58)(1:59))|51|(1:53)|54|55))(2:60|61))(2:62|63))(5:87|88|89|(1:91)|77)|71|72|(4:74|(2:76|77)|15|16)(1:78)))|95|6|7|(0)(0)|71|72|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0136, code lost:
    
        if (p000.Ti2.f14964a == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0123, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0120, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0107 A[Catch: BackendException -> 0x0123, TryCatch #0 {BackendException -> 0x0123, blocks: (B:72:0x0102, B:74:0x0107, B:78:0x0125), top: B:71:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0125 A[Catch: BackendException -> 0x0123, TRY_LEAVE, TryCatch #0 {BackendException -> 0x0123, blocks: (B:72:0x0102, B:74:0x0107, B:78:0x0125), top: B:71:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1458g(p000.C12458ok2 r28, java.util.List r29, p000.AbstractC0017AF r30) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.D22.m1458g(ok2, java.util.List, AF):java.lang.Object");
    }
}
