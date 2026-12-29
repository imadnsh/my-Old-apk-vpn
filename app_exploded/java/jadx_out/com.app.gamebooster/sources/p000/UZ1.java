package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UZ1 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public int f15571f;

    /* renamed from: g */
    public /* synthetic */ A90 f15572g;

    /* renamed from: h */
    public /* synthetic */ int f15573h;

    /* renamed from: i */
    public final /* synthetic */ WZ1 f15574i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UZ1(WZ1 wz1, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f15574i = wz1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        UZ1 uz1 = new UZ1(this.f15574i, (InterfaceC8489yF) obj3);
        uz1.f15572g = (A90) obj;
        uz1.f15573h = intValue;
        return uz1.invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x007d, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (p000.FB1.m2152Y(Long.MAX_VALUE, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0045, code lost:
    
        if (r1.emit(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (p000.FB1.m2152Y(0, r7) == r0) goto L32;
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
            int r1 = r7.f15571f
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L34
            if (r1 == r6) goto L30
            if (r1 == r5) goto L2a
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            goto L30
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            A90 r1 = r7.f15572g
            p000.AbstractC13426uh0.m34954S(r8)
            goto L72
        L24:
            A90 r1 = r7.f15572g
            p000.AbstractC13426uh0.m34954S(r8)
            goto L62
        L2a:
            A90 r1 = r7.f15572g
            p000.AbstractC13426uh0.m34954S(r8)
            goto L55
        L30:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L80
        L34:
            p000.AbstractC13426uh0.m34954S(r8)
            A90 r1 = r7.f15572g
            int r8 = r7.f15573h
            if (r8 <= 0) goto L48
            ET1 r8 = p000.ET1.f3413a
            r7.f15571f = r6
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L80
            goto L7f
        L48:
            r7.f15572g = r1
            r7.f15571f = r5
            r5 = 0
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r7)
            if (r8 != r0) goto L55
            goto L7f
        L55:
            ET1 r8 = p000.ET1.f3414b
            r7.f15572g = r1
            r7.f15571f = r4
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L62
            goto L7f
        L62:
            r7.f15572g = r1
            r7.f15571f = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r8 = p000.FB1.m2152Y(r3, r7)
            if (r8 != r0) goto L72
            goto L7f
        L72:
            ET1 r8 = p000.ET1.f3415c
            r3 = 0
            r7.f15572g = r3
            r7.f15571f = r2
            java.lang.Object r8 = r1.emit(r8, r7)
            if (r8 != r0) goto L80
        L7f:
            return r0
        L80:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.UZ1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
