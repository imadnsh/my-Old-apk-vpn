package p000;

import java.util.Set;

/* renamed from: bS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1953bS {

    /* renamed from: b */
    public static final Set f21795b = AbstractC13019s81.m34095f0(EnumC11410iI0.f47033e);

    /* renamed from: c */
    public static final Set f21796c = AbstractC7626li.m32280R0(new EnumC11410iI0[]{EnumC11410iI0.f47034f, EnumC11410iI0.f47037i});

    /* renamed from: d */
    public static final C12340o01 f21797d;

    /* renamed from: e */
    public static final C12340o01 f21798e;

    /* renamed from: a */
    public C0834MR f21799a;

    static {
        new C12340o01(new int[]{1, 1, 2}, false);
        f21797d = new C12340o01(new int[]{1, 1, 11}, false);
        f21798e = new C12340o01(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        if (p000.C1953bS.f21796c.contains(r0.f49912a) != false) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C6760iS m10651a(p000.InterfaceC9753Uj1 r14, p000.EF1 r15) {
        /*
            r13 = this;
            java.lang.String r1 = "Could not read data from "
            java.lang.String r0 = "kotlinClass"
            p000.AbstractC10379bz0.m10865q(r15, r0)
            jI0 r0 = r15.f3258b
            java.lang.String[] r2 = r0.f49914c
            if (r2 != 0) goto Lf
            java.lang.String[] r2 = r0.f49915d
        Lf:
            r3 = 0
            if (r2 == 0) goto L1d
            iI0 r4 = r0.f49912a
            java.util.Set r5 = p000.C1953bS.f21796c
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L1d
            goto L1e
        L1d:
            r2 = r3
        L1e:
            if (r2 != 0) goto L21
            goto L5e
        L21:
            o01 r8 = r0.f49913b
            java.lang.String[] r0 = r0.f49916e
            if (r0 != 0) goto L28
            goto L5e
        L28:
            kotlin.Pair r0 = p000.FD0.m2252h(r2, r0)     // Catch: java.lang.Throwable -> L2d kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L2f
            goto L5c
        L2d:
            r0 = move-exception
            goto L46
        L2f:
            r0 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2d
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r15.m1845a()     // Catch: java.lang.Throwable -> L2d
            r4.append(r1)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L2d
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L2d
            throw r2     // Catch: java.lang.Throwable -> L2d
        L46:
            MR r1 = r13.m10653c()
            java.lang.Object r1 = r1.f9336c
            TA1 r1 = (p000.TA1) r1
            r1.getClass()
            o01 r1 = r13.m10655e()
            boolean r1 = r8.m32891b(r1)
            if (r1 != 0) goto La1
            r0 = r3
        L5c:
            if (r0 != 0) goto L5f
        L5e:
            return r3
        L5f:
            java.lang.Object r1 = r0.f51157a
            r5 = r1
            kD0 r5 = (p000.C11726kD0) r5
            java.lang.Object r0 = r0.f51158b
            r4 = r0
            ou1 r4 = (p000.C12488ou1) r4
            lD0 r2 = new lD0
            r13.m10654d(r15)
            boolean r6 = r13.m10656f(r15)
            YR r7 = r13.m10652b(r15)
            r3 = r15
            r2.<init>(r3, r4, r5, r6, r7)
            iS r15 = new iS
            MR r10 = r13.m10653c()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "scope for "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = " in "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r11 = r0.toString()
            LH r12 = p000.C0757LH.f8573e
            r9 = r2
            r6 = r4
            r7 = r5
            r5 = r14
            r4 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r4
        La1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1953bS.m10651a(Uj1, EF1):iS");
    }

    /* renamed from: b */
    public final EnumC1618YR m10652b(EF1 ef1) {
        ((TA1) m10653c().f9336c).getClass();
        int i = ef1.f3258b.f49918g;
        return ((i & 16) == 0 || (i & 32) != 0) ? EnumC1618YR.f18569a : EnumC1618YR.f18570b;
    }

    /* renamed from: c */
    public final C0834MR m10653c() {
        C0834MR c0834mr = this.f21799a;
        if (c0834mr != null) {
            return c0834mr;
        }
        AbstractC10379bz0.m10851d0("components");
        throw null;
    }

    /* renamed from: d */
    public final C13628vu0 m10654d(EF1 ef1) {
        ((TA1) m10653c().f9336c).getClass();
        if (ef1.f3258b.f49913b.m32891b(m10655e())) {
            return null;
        }
        C12340o01 c12340o01 = ef1.f3258b.f49913b;
        C12340o01 c12340o012 = C12340o01.f53693g;
        C12340o01 m10655e = m10655e();
        C12340o01 m10655e2 = m10655e();
        boolean z = c12340o01.f53695f;
        m10655e2.getClass();
        C12340o01 c12340o013 = z ? c12340o012 : C12340o01.f53694h;
        int i = c12340o013.f13346b;
        int i2 = m10655e2.f13346b;
        if (i > i2 || (i >= i2 && c12340o013.f13347c > m10655e2.f13347c)) {
            m10655e2 = c12340o013;
        }
        return new C13628vu0(c12340o01, c12340o012, m10655e, m10655e2, ef1.m1845a());
    }

    /* renamed from: e */
    public final C12340o01 m10655e() {
        ((TA1) m10653c().f9336c).getClass();
        return C12340o01.f53693g;
    }

    /* renamed from: f */
    public final boolean m10656f(EF1 ef1) {
        ((TA1) m10653c().f9336c).getClass();
        ((TA1) m10653c().f9336c).getClass();
        C11573jI0 c11573jI0 = ef1.f3258b;
        return (c11573jI0.f49918g & 2) != 0 && c11573jI0.f49913b.equals(f21797d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (p000.C1953bS.f21795b.contains(r1.f49912a) != false) goto L11;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C1718Zw m10657g(p000.EF1 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Could not read data from "
            jI0 r1 = r7.f3258b
            java.lang.String[] r2 = r1.f49914c
            if (r2 != 0) goto La
            java.lang.String[] r2 = r1.f49915d
        La:
            r3 = 0
            if (r2 == 0) goto L18
            iI0 r4 = r1.f49912a
            java.util.Set r5 = p000.C1953bS.f21795b
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto L18
            goto L19
        L18:
            r2 = r3
        L19:
            if (r2 != 0) goto L1c
            goto L59
        L1c:
            o01 r4 = r1.f49913b
            java.lang.String[] r1 = r1.f49916e
            if (r1 != 0) goto L23
            goto L59
        L23:
            kotlin.Pair r0 = p000.FD0.m2250f(r2, r1)     // Catch: java.lang.Throwable -> L28 kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L2a
            goto L57
        L28:
            r0 = move-exception
            goto L41
        L2a:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L28
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L28
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r7.m1845a()     // Catch: java.lang.Throwable -> L28
            r5.append(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L28
            r2.<init>(r0, r1)     // Catch: java.lang.Throwable -> L28
            throw r2     // Catch: java.lang.Throwable -> L28
        L41:
            MR r1 = r6.m10653c()
            java.lang.Object r1 = r1.f9336c
            TA1 r1 = (p000.TA1) r1
            r1.getClass()
            o01 r1 = r6.m10655e()
            boolean r1 = r4.m32891b(r1)
            if (r1 != 0) goto L7d
            r0 = r3
        L57:
            if (r0 != 0) goto L5a
        L59:
            return r3
        L5a:
            java.lang.Object r1 = r0.f51157a
            kD0 r1 = (p000.C11726kD0) r1
            java.lang.Object r0 = r0.f51158b
            Ut1 r0 = (p000.C9773Ut1) r0
            oI0 r2 = new oI0
            r6.m10654d(r7)
            Fq1 r3 = new Fq1
            boolean r5 = r6.m10656f(r7)
            r3.<init>(r5)
            YR r5 = r6.m10652b(r7)
            r2.<init>(r7, r3, r5)
            Zw r7 = new Zw
            r7.<init>(r1, r0, r4, r2)
            return r7
        L7d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1953bS.m10657g(EF1):Zw");
    }
}
