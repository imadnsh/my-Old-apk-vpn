package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: g72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11058g72 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45382f;

    /* renamed from: g */
    public final /* synthetic */ C11221h72 f45383g;

    /* renamed from: h */
    public final /* synthetic */ long f45384h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC12199n72 f45385i;

    /* renamed from: j */
    public final /* synthetic */ C10895f72 f45386j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11058g72(C11221h72 c11221h72, long j, InterfaceC12199n72 interfaceC12199n72, C10895f72 c10895f72, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45383g = c11221h72;
        this.f45384h = j;
        this.f45385i = interfaceC12199n72;
        this.f45386j = c10895f72;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11058g72(this.f45383g, this.f45384h, this.f45385i, this.f45386j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11058g72) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (new p000.C10898f82(r6.f44669g, r5).invokeSuspend(r2) == r0) goto L17;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.f45382f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p000.AbstractC13426uh0.m34954S(r6)
            goto L44
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            p000.AbstractC13426uh0.m34954S(r6)
            goto L37
        L1e:
            p000.AbstractC13426uh0.m34954S(r6)
            h72 r6 = r5.f45383g
            f82 r6 = r6.f46119c
            if (r6 == 0) goto L37
            r5.f45382f = r4
            f82 r1 = new f82
            q82 r6 = r6.f44669g
            r1.<init>(r6, r5)
            java.lang.Object r6 = r1.invokeSuspend(r2)
            if (r6 != r0) goto L37
            goto L43
        L37:
            r5.f45382f = r3
            n72 r6 = r5.f45385i
            f72 r1 = r5.f45386j
            java.lang.Object r6 = r6.mo8640a(r1, r5)
            if (r6 != r0) goto L44
        L43:
            return r0
        L44:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11058g72.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
