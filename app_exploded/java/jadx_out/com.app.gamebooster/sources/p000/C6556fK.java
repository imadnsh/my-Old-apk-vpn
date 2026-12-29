package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: fK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6556fK implements InterfaceC13999y90 {

    /* renamed from: a */
    public final /* synthetic */ int f44892a;

    /* renamed from: b */
    public final Object f44893b;

    public /* synthetic */ C6556fK(Object obj, int i) {
        this.f44892a = i;
        this.f44893b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Type inference failed for: r7v8, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.InterfaceC13999y90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(p000.A90 r7, p000.InterfaceC8489yF r8) {
        /*
            r6 = this;
            int r0 = r6.f44892a
            switch(r0) {
                case 0: goto L94;
                case 1: goto L86;
                case 2: goto L22;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f44893b
            y90[] r0 = (p000.InterfaceC13999y90[]) r0
            Hu2 r1 = new Hu2
            r2 = 0
            r1.<init>(r0, r2)
            Jg0 r2 = new Jg0
            r3 = 0
            r4 = 3
            r2.<init>(r4, r3)
            java.lang.Object r7 = p000.AbstractC1609YI.m8523e(r8, r7, r1, r2, r0)
            TG r8 = p000.EnumC1281TG.f14601a
            if (r7 != r8) goto L1f
            goto L21
        L1f:
            Ti2 r7 = p000.Ti2.f14964a
        L21:
            return r7
        L22:
            boolean r0 = r8 instanceof p000.C0001A0
            if (r0 == 0) goto L35
            r0 = r8
            A0 r0 = (p000.C0001A0) r0
            int r1 = r0.f5i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L35
            int r1 = r1 - r2
            r0.f5i = r1
            goto L3a
        L35:
            A0 r0 = new A0
            r0.<init>(r6, r8)
        L3a:
            java.lang.Object r8 = r0.f3g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f5i
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            if (r2 == 0) goto L57
            if (r2 != r4) goto L4f
            XK1 r7 = r0.f2f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L4d
            goto L77
        L4d:
            r8 = move-exception
            goto L82
        L4f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L57:
            p000.AbstractC13426uh0.m34954S(r8)
            XK1 r8 = new XK1
            HG r2 = r0.getContext()
            r8.<init>(r7, r2)
            r0.f2f = r8     // Catch: java.lang.Throwable -> L80
            r0.f5i = r4     // Catch: java.lang.Throwable -> L80
            java.lang.Object r7 = r6.f44893b     // Catch: java.lang.Throwable -> L80
            P32 r7 = (p000.P32) r7     // Catch: java.lang.Throwable -> L80
            java.lang.Object r7 = r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L80
            if (r7 != r1) goto L72
            goto L73
        L72:
            r7 = r3
        L73:
            if (r7 != r1) goto L76
            goto L7b
        L76:
            r7 = r8
        L77:
            r7.releaseIntercepted()
            r1 = r3
        L7b:
            return r1
        L7c:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L82
        L80:
            r7 = move-exception
            goto L7c
        L82:
            r7.releaseIntercepted()
            throw r8
        L86:
            java.lang.Object r0 = r6.f44893b
            java.lang.Object r7 = r7.emit(r0, r8)
            TG r8 = p000.EnumC1281TG.f14601a
            if (r7 != r8) goto L91
            goto L93
        L91:
            Ti2 r7 = p000.Ti2.f14964a
        L93:
            return r7
        L94:
            java.lang.Object r0 = r6.f44893b
            J90 r0 = (p000.J90) r0
            eK r1 = new eK
            r2 = 0
            r1.<init>(r7, r2)
            java.lang.Object r7 = r0.collect(r1, r8)
            TG r8 = p000.EnumC1281TG.f14601a
            if (r7 != r8) goto La7
            goto La9
        La7:
            Ti2 r7 = p000.Ti2.f14964a
        La9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6556fK.collect(A90, yF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6556fK(Function2 function2) {
        this.f44892a = 2;
        this.f44893b = (P32) function2;
    }
}
