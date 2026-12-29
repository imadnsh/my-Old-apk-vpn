package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: f22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10880f22 implements A90 {

    /* renamed from: a */
    public final A90 f44601a;

    /* renamed from: b */
    public final P32 f44602b;

    /* JADX WARN: Multi-variable type inference failed */
    public C10880f22(A90 a90, Function2 function2) {
        this.f44601a = a90;
        this.f44602b = (P32) function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [AF] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v4, types: [P32, kotlin.jvm.functions.Function2] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m29282a(p000.AbstractC0017AF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p000.C10717e22
            if (r0 == 0) goto L13
            r0 = r8
            e22 r0 = (p000.C10717e22) r0
            int r1 = r0.f43775j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43775j = r1
            goto L18
        L13:
            e22 r0 = new e22
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f43773h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f43775j
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p000.AbstractC13426uh0.m34954S(r8)
            return r3
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            XK1 r2 = r0.f43772g
            f22 r5 = r0.f43771f
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L3c
            goto L5c
        L3c:
            r8 = move-exception
            goto L76
        L3e:
            p000.AbstractC13426uh0.m34954S(r8)
            XK1 r2 = new XK1
            A90 r8 = r7.f44601a
            HG r6 = r0.getContext()
            r2.<init>(r8, r6)
            P32 r8 = r7.f44602b     // Catch: java.lang.Throwable -> L3c
            r0.f43771f = r7     // Catch: java.lang.Throwable -> L3c
            r0.f43772g = r2     // Catch: java.lang.Throwable -> L3c
            r0.f43775j = r5     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r8 = r8.invoke(r2, r0)     // Catch: java.lang.Throwable -> L3c
            if (r8 != r1) goto L5b
            goto L74
        L5b:
            r5 = r7
        L5c:
            r2.releaseIntercepted()
            A90 r8 = r5.f44601a
            boolean r2 = r8 instanceof p000.C10880f22
            if (r2 == 0) goto L75
            f22 r8 = (p000.C10880f22) r8
            r2 = 0
            r0.f43771f = r2
            r0.f43772g = r2
            r0.f43775j = r4
            java.lang.Object r8 = r8.m29282a(r0)
            if (r8 != r1) goto L75
        L74:
            return r1
        L75:
            return r3
        L76:
            r2.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10880f22.m29282a(AF):java.lang.Object");
    }

    @Override // p000.A90
    public final Object emit(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return this.f44601a.emit(obj, interfaceC8489yF);
    }
}
