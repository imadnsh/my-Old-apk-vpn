package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: jO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11586jO1 extends P32 implements Function2 {

    /* renamed from: f */
    public long f49981f;

    /* renamed from: g */
    public int f49982g;

    /* renamed from: h */
    public /* synthetic */ long f49983h;

    /* renamed from: i */
    public final /* synthetic */ C11912lO1 f49984i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11586jO1(C11912lO1 c11912lO1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f49984i = c11912lO1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11586jO1 c11586jO1 = new C11586jO1(this.f49984i, interfaceC8489yF);
        c11586jO1.f49983h = ((C13280tm2) obj).f57996a;
        return c11586jO1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = ((C13280tm2) obj).f57996a;
        C11586jO1 c11586jO1 = new C11586jO1(this.f49984i, (InterfaceC8489yF) obj2);
        c11586jO1.f49983h = j;
        return c11586jO1.invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        if (r15 == r0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r14.f49982g
            r2 = 3
            r3 = 2
            r4 = 1
            lO1 r5 = r14.f49984i
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            long r0 = r14.f49981f
            long r2 = r14.f49983h
            p000.AbstractC13426uh0.m34954S(r15)
            goto L71
        L19:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L21:
            long r3 = r14.f49981f
            long r6 = r14.f49983h
            p000.AbstractC13426uh0.m34954S(r15)
            goto L57
        L29:
            long r6 = r14.f49983h
            p000.AbstractC13426uh0.m34954S(r15)
            goto L41
        L2f:
            p000.AbstractC13426uh0.m34954S(r15)
            long r6 = r14.f49983h
            v71 r15 = r5.f51542f
            r14.f49983h = r6
            r14.f49982g = r4
            java.lang.Object r15 = r15.m35081b(r6, r14)
            if (r15 != r0) goto L41
            goto L6e
        L41:
            tm2 r15 = (p000.C13280tm2) r15
            long r8 = r15.f57996a
            long r8 = p000.C13280tm2.m34750d(r6, r8)
            r14.f49983h = r6
            r14.f49981f = r8
            r14.f49982g = r3
            java.lang.Object r15 = r5.m32202a(r8, r14)
            if (r15 != r0) goto L56
            goto L6e
        L56:
            r3 = r8
        L57:
            tm2 r15 = (p000.C13280tm2) r15
            long r11 = r15.f57996a
            v71 r8 = r5.f51542f
            long r9 = p000.C13280tm2.m34750d(r3, r11)
            r14.f49983h = r6
            r14.f49981f = r11
            r14.f49982g = r2
            r13 = r14
            java.lang.Object r15 = r8.m35080a(r9, r11, r13)
            if (r15 != r0) goto L6f
        L6e:
            return r0
        L6f:
            r2 = r6
            r0 = r11
        L71:
            tm2 r15 = (p000.C13280tm2) r15
            long r4 = r15.f57996a
            long r0 = p000.C13280tm2.m34750d(r0, r4)
            long r0 = p000.C13280tm2.m34750d(r2, r0)
            tm2 r15 = new tm2
            r15.<init>(r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11586jO1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
