package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: k81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11712k81 extends P32 implements Function2 {

    /* renamed from: f */
    public C8301vQ f50624f;

    /* renamed from: g */
    public InterfaceC8235uQ f50625g;

    /* renamed from: h */
    public C11060g81 f50626h;

    /* renamed from: i */
    public C11060g81 f50627i;

    /* renamed from: j */
    public int f50628j;

    /* renamed from: k */
    public /* synthetic */ Object f50629k;

    /* renamed from: l */
    public final /* synthetic */ String f50630l;

    /* renamed from: m */
    public final /* synthetic */ T41 f50631m;

    /* renamed from: n */
    public final /* synthetic */ boolean f50632n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11712k81(InterfaceC8489yF interfaceC8489yF, T41 t41, String str, boolean z) {
        super(2, interfaceC8489yF);
        this.f50630l = str;
        this.f50631m = t41;
        this.f50632n = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11712k81 c11712k81 = new C11712k81(interfaceC8489yF, this.f50631m, this.f50630l, this.f50632n);
        c11712k81.f50629k = obj;
        return c11712k81;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11712k81) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.f50629k
            SG r0 = (p000.InterfaceC1218SG) r0
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r12.f50628j
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L35
            if (r2 == r5) goto L2d
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            g81 r0 = r12.f50627i
            g81 r1 = r12.f50626h
            p000.AbstractC13426uh0.m34954S(r13)
            goto L9e
        L1d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L25:
            g81 r0 = r12.f50626h
            uQ r2 = r12.f50625g
            p000.AbstractC13426uh0.m34954S(r13)
            goto L84
        L2d:
            uQ r0 = r12.f50625g
            vQ r2 = r12.f50624f
            p000.AbstractC13426uh0.m34954S(r13)
            goto L6d
        L35:
            p000.AbstractC13426uh0.m34954S(r13)
            j81 r13 = new j81
            T41 r2 = r12.f50631m
            boolean r7 = r12.f50632n
            r13.<init>(r2, r7, r6)
            vQ r13 = p000.AbstractC13263th0.m34710c(r0, r13)
            h81 r8 = new h81
            r8.<init>(r2, r7, r6)
            vQ r8 = p000.AbstractC13263th0.m34710c(r0, r8)
            java.lang.String r9 = r12.f50630l
            if (r9 == 0) goto L5c
            i81 r10 = new i81
            r10.<init>(r6, r2, r9, r7)
            vQ r0 = p000.AbstractC13263th0.m34710c(r0, r10)
            goto L5d
        L5c:
            r0 = r6
        L5d:
            r12.f50629k = r6
            r12.f50624f = r8
            r12.f50625g = r0
            r12.f50628j = r5
            java.lang.Object r13 = r13.m32633s(r12)
            if (r13 != r1) goto L6c
            goto L9a
        L6c:
            r2 = r8
        L6d:
            g81 r13 = (p000.C11060g81) r13
            r12.f50629k = r6
            r12.f50624f = r6
            r12.f50625g = r0
            r12.f50626h = r13
            r12.f50628j = r4
            java.lang.Object r2 = r2.mo5929G(r12)
            if (r2 != r1) goto L80
            goto L9a
        L80:
            r11 = r0
            r0 = r13
            r13 = r2
            r2 = r11
        L84:
            g81 r13 = (p000.C11060g81) r13
            if (r2 == 0) goto La3
            r12.f50629k = r6
            r12.f50624f = r6
            r12.f50625g = r6
            r12.f50626h = r0
            r12.f50627i = r13
            r12.f50628j = r3
            java.lang.Object r2 = r2.mo5929G(r12)
            if (r2 != r1) goto L9b
        L9a:
            return r1
        L9b:
            r1 = r0
            r0 = r13
            r13 = r2
        L9e:
            r6 = r13
            g81 r6 = (p000.C11060g81) r6
            r13 = r0
            r0 = r1
        La3:
            f81 r1 = new f81
            r1.<init>(r0, r13, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11712k81.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
