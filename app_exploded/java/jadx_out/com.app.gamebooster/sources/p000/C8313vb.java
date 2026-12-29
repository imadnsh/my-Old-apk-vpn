package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: vb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8313vb extends P32 implements Function2 {

    /* renamed from: f */
    public int f59174f;

    /* renamed from: g */
    public final /* synthetic */ boolean f59175g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC8515yb f59176h;

    /* renamed from: i */
    public final /* synthetic */ long f59177i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8313vb(boolean z, AbstractC8515yb abstractC8515yb, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59175g = z;
        this.f59176h = abstractC8515yb;
        this.f59177i = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8313vb(this.f59175g, this.f59176h, this.f59177i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8313vb) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r11 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r11 == r0) goto L18;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f59174f
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r11)
            goto L4d
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L18:
            p000.AbstractC13426uh0.m34954S(r11)
            r6 = r10
            goto L37
        L1d:
            p000.AbstractC13426uh0.m34954S(r11)
            boolean r11 = r10.f59175g
            yb r1 = r10.f59176h
            if (r11 != 0) goto L3d
            v71 r4 = r1.f61259a
            r10.f59174f = r3
            r5 = 0
            long r7 = r10.f59177i
            r9 = r10
            java.lang.Object r11 = r4.m35080a(r5, r7, r9)
            r6 = r9
            if (r11 != r0) goto L37
            goto L4c
        L37:
            tm2 r11 = (p000.C13280tm2) r11
            r11.getClass()
            goto L52
        L3d:
            r6 = r10
            v71 r1 = r1.f61259a
            r6.f59174f = r2
            long r2 = r6.f59177i
            r4 = 0
            java.lang.Object r11 = r1.m35080a(r2, r4, r6)
            if (r11 != r0) goto L4d
        L4c:
            return r0
        L4d:
            tm2 r11 = (p000.C13280tm2) r11
            r11.getClass()
        L52:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8313vb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
