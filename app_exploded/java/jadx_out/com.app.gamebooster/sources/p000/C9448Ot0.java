package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Ot0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9448Ot0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f11190f;

    /* renamed from: g */
    public final /* synthetic */ C9502Pt0 f11191g;

    /* renamed from: h */
    public final /* synthetic */ String f11192h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9448Ot0(C9502Pt0 c9502Pt0, String str, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f11191g = c9502Pt0;
        this.f11192h = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9448Ot0(this.f11191g, this.f11192h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9448Ot0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        if (p000.C9502Pt0.m5728w(r2, r8, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r8 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r8 == r0) goto L22;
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
            int r1 = r7.f11190f
            Pt0 r2 = r7.f11191g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            p000.AbstractC13426uh0.m34954S(r8)
            goto L56
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L49
        L21:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L3c
        L25:
            p000.AbstractC13426uh0.m34954S(r8)
            cm0 r8 = r2.f11982s
            sp0 r1 = new sp0
            java.lang.String r6 = r7.f11192h
            r1.<init>(r6)
            r7.f11190f = r5
            GD r8 = (p000.C0406GD) r8
            java.lang.Object r8 = r8.m2516b(r1, r7)
            if (r8 != r0) goto L3c
            goto L55
        L3c:
            PA r8 = (p000.InterfaceC1012PA) r8
            r7.f11190f = r4
            QA r8 = (p000.C1079QA) r8
            java.lang.Object r8 = r8.m32633s(r7)
            if (r8 != r0) goto L49
            goto L55
        L49:
            uK1 r8 = (p000.C13374uK1) r8
            if (r8 == 0) goto L56
            r7.f11190f = r3
            java.lang.Object r8 = p000.C9502Pt0.m5728w(r2, r8, r7)
            if (r8 != r0) goto L56
        L55:
            return r0
        L56:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9448Ot0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
