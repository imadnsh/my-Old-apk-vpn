package p000;

import kotlin.Pair;

/* renamed from: iA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6742iA implements InterfaceC13999y90 {

    /* renamed from: a */
    public final /* synthetic */ int f46958a = 1;

    /* renamed from: b */
    public final /* synthetic */ Object f46959b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC13999y90 f46960c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC8986Ge0 f46961d;

    /* JADX WARN: Multi-variable type inference failed */
    public C6742iA(InterfaceC13999y90 interfaceC13999y90, InterfaceC13999y90 interfaceC13999y902, InterfaceC9040He0 interfaceC9040He0) {
        this.f46959b = interfaceC13999y90;
        this.f46960c = interfaceC13999y902;
        this.f46961d = (P32) interfaceC9040He0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Type inference failed for: r10v1, types: [He0, P32] */
    /* JADX WARN: Type inference failed for: r2v4, types: [He0, P32] */
    @Override // p000.InterfaceC13999y90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(p000.A90 r13, p000.InterfaceC8489yF r14) {
        /*
            r12 = this;
            int r0 = r12.f46958a
            r1 = 0
            Ge0 r2 = r12.f46961d
            r3 = 1
            r4 = 2
            Ti2 r5 = p000.Ti2.f14964a
            java.lang.Object r6 = r12.f46959b
            switch(r0) {
                case 0: goto La4;
                case 1: goto L2e;
                default: goto Le;
            }
        Le:
            y90 r6 = (p000.InterfaceC13999y90) r6
            y90 r0 = r12.f46960c
            g02 r0 = (p000.C11037g02) r0
            y90[] r4 = new p000.InterfaceC13999y90[r4]
            r7 = 0
            r4[r7] = r6
            r4[r3] = r0
            LH r0 = p000.C0757LH.f8589u
            sa0 r3 = new sa0
            P32 r2 = (p000.P32) r2
            r3.<init>(r2, r1)
            java.lang.Object r13 = p000.AbstractC1609YI.m8523e(r14, r13, r0, r3, r4)
            TG r14 = p000.EnumC1281TG.f14601a
            if (r13 != r14) goto L2d
            r5 = r13
        L2d:
            return r5
        L2e:
            boolean r0 = r14 instanceof p000.C12753qa0
            if (r0 == 0) goto L41
            r0 = r14
            qa0 r0 = (p000.C12753qa0) r0
            int r2 = r0.f55661g
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r2 & r7
            if (r8 == 0) goto L41
            int r2 = r2 - r7
            r0.f55661g = r2
            goto L46
        L41:
            qa0 r0 = new qa0
            r0.<init>(r12, r14)
        L46:
            java.lang.Object r14 = r0.f55660f
            TG r2 = p000.EnumC1281TG.f14601a
            int r7 = r0.f55661g
            if (r7 == 0) goto L68
            if (r7 == r3) goto L5e
            if (r7 != r4) goto L56
            p000.AbstractC13426uh0.m34954S(r14)
            goto La3
        L56:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L5e:
            YE1 r13 = r0.f55665k
            A90 r3 = r0.f55664j
            iA r6 = r0.f55663i
            p000.AbstractC13426uh0.m34954S(r14)
            goto L86
        L68:
            p000.AbstractC13426uh0.m34954S(r14)
            YE1 r14 = new YE1
            r14.<init>()
            kotlin.Pair r6 = (kotlin.Pair) r6
            r14.f18428a = r6
            r0.f55663i = r12
            r0.f55664j = r13
            r0.f55665k = r14
            r0.f55661g = r3
            java.lang.Object r3 = r13.emit(r6, r0)
            if (r3 != r2) goto L83
            goto La2
        L83:
            r6 = r12
            r3 = r13
            r13 = r14
        L86:
            y90 r14 = r6.f46960c
            J90 r14 = (p000.J90) r14
            Kc r7 = new Kc
            Ge0 r6 = r6.f46961d
            He0 r6 = (p000.InterfaceC9040He0) r6
            r8 = 3
            r7.<init>(r13, r6, r3, r8)
            r0.f55663i = r1
            r0.f55664j = r1
            r0.f55665k = r1
            r0.f55661g = r4
            java.lang.Object r13 = r14.collect(r7, r0)
            if (r13 != r2) goto La3
        La2:
            r5 = r2
        La3:
            return r5
        La4:
            r0 = r6
            pA r6 = new pA
            r7 = r0
            y90 r7 = (p000.InterfaceC13999y90) r7
            r10 = r2
            P32 r10 = (p000.P32) r10
            r11 = 0
            y90 r8 = r12.f46960c
            r9 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            java.lang.Object r13 = p000.AbstractC1676ZI.m8934m(r6, r14)
            TG r14 = p000.EnumC1281TG.f14601a
            if (r13 != r14) goto Lbd
            r5 = r13
        Lbd:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6742iA.collect(A90, yF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6742iA(InterfaceC13999y90 interfaceC13999y90, C11037g02 c11037g02, InterfaceC9040He0 interfaceC9040He0) {
        this.f46959b = interfaceC13999y90;
        this.f46960c = c11037g02;
        this.f46961d = (P32) interfaceC9040He0;
    }

    public C6742iA(Pair pair, J90 j90, InterfaceC9040He0 interfaceC9040He0) {
        this.f46959b = pair;
        this.f46960c = j90;
        this.f46961d = interfaceC9040He0;
    }
}
