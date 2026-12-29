package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: eu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10854eu0 extends P32 implements Function1 {

    /* renamed from: f */
    public C11537j41 f44462f;

    /* renamed from: g */
    public C9502Pt0 f44463g;

    /* renamed from: h */
    public int f44464h;

    /* renamed from: i */
    public final /* synthetic */ C9502Pt0 f44465i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10854eu0(C9502Pt0 c9502Pt0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f44465i = c9502Pt0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10854eu0(this.f44465i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10854eu0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
    
        if (r5.m5732C(r8) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r5.m5733D(r8) == r0) goto L23;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f44464h
            r2 = 3
            r3 = 2
            r4 = 1
            Pt0 r5 = r8.f44465i
            if (r1 == 0) goto L29
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            p000.AbstractC13426uh0.m34954S(r9)
            goto L61
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1d:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L58
        L21:
            Pt0 r1 = r8.f44463g
            j41 r4 = r8.f44462f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L3d
        L29:
            p000.AbstractC13426uh0.m34954S(r9)
            j41 r9 = r5.f11957D
            r8.f44462f = r9
            r8.f44463g = r5
            r8.f44464h = r4
            java.lang.Object r1 = r9.m31419e(r8)
            if (r1 != r0) goto L3b
            goto L60
        L3b:
            r4 = r9
            r1 = r5
        L3d:
            r9 = 0
            java.util.ArrayList r6 = r1.f11956C     // Catch: java.lang.Throwable -> L64
            du0 r7 = new du0     // Catch: java.lang.Throwable -> L64
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L64
            p000.AbstractC8539yz.m36248A0(r6, r7)     // Catch: java.lang.Throwable -> L64
            r4.m31421g(r9)
            r8.f44462f = r9
            r8.f44463g = r9
            r8.f44464h = r3
            java.lang.Object r9 = r5.m5733D(r8)
            if (r9 != r0) goto L58
            goto L60
        L58:
            r8.f44464h = r2
            java.lang.Object r9 = r5.m5732C(r8)
            if (r9 != r0) goto L61
        L60:
            return r0
        L61:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        L64:
            r0 = move-exception
            r4.m31421g(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10854eu0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
