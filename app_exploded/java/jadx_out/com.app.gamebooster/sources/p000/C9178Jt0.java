package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Jt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9178Jt0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f7491f;

    /* renamed from: g */
    public final /* synthetic */ C9502Pt0 f7492g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9178Jt0(C9502Pt0 c9502Pt0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f7492g = c9502Pt0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9178Jt0(this.f7492g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9178Jt0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0073, code lost:
    
        if (p000.C9502Pt0.m5728w(r5, r8, r7) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        if (r8 == r0) goto L26;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f7491f
            r2 = 3
            r3 = 2
            r4 = 1
            Pt0 r5 = r7.f7492g
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            p000.AbstractC13426uh0.m34954S(r8)
            goto L76
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L69
        L21:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L5c
        L25:
            p000.AbstractC13426uh0.m34954S(r8)
            op0 r8 = r5.f11968e
            Ok2 r8 = (p000.Ok2) r8
            jm0 r1 = p000.C11645jm0.f50358a
            Kq0 r6 = r8.m5363d()
            java.lang.String r6 = r6.getOnesignalId()
            r1.getClass()
            boolean r1 = p000.C11645jm0.m31772b(r6)
            if (r1 == 0) goto L42
            java.lang.String r8 = ""
            goto L4a
        L42:
            Kq0 r8 = r8.m5363d()
            java.lang.String r8 = r8.getOnesignalId()
        L4a:
            cm0 r1 = r5.f11982s
            sp0 r6 = new sp0
            r6.<init>(r8)
            r7.f7491f = r4
            GD r1 = (p000.C0406GD) r1
            java.lang.Object r8 = r1.m2516b(r6, r7)
            if (r8 != r0) goto L5c
            goto L75
        L5c:
            PA r8 = (p000.InterfaceC1012PA) r8
            r7.f7491f = r3
            QA r8 = (p000.C1079QA) r8
            java.lang.Object r8 = r8.m32633s(r7)
            if (r8 != r0) goto L69
            goto L75
        L69:
            uK1 r8 = (p000.C13374uK1) r8
            if (r8 == 0) goto L76
            r7.f7491f = r2
            java.lang.Object r8 = p000.C9502Pt0.m5728w(r5, r8, r7)
            if (r8 != r0) goto L76
        L75:
            return r0
        L76:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9178Jt0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
