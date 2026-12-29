package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Xb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1563Xb extends P32 implements Function2 {

    /* renamed from: f */
    public C6523er f17775f;

    /* renamed from: g */
    public int f17776g;

    /* renamed from: h */
    public /* synthetic */ Object f17777h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC8203tv f17778i;

    /* renamed from: j */
    public final /* synthetic */ C0844Mb f17779j;

    /* renamed from: k */
    public final /* synthetic */ V31 f17780k;

    /* renamed from: l */
    public final /* synthetic */ V31 f17781l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1563Xb(InterfaceC8203tv interfaceC8203tv, C0844Mb c0844Mb, V31 v31, V31 v312, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17778i = interfaceC8203tv;
        this.f17779j = c0844Mb;
        this.f17780k = v31;
        this.f17781l = v312;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1563Xb c1563Xb = new C1563Xb(this.f17778i, this.f17779j, this.f17780k, this.f17781l, interfaceC8489yF);
        c1563Xb.f17777h = obj;
        return c1563Xb;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1563Xb) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:5:0x0036). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.f17776g
            tv r2 = r12.f17778i
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            er r1 = r12.f17775f
            java.lang.Object r4 = r12.f17777h
            SG r4 = (p000.InterfaceC1218SG) r4
            p000.AbstractC13426uh0.m34954S(r13)
            goto L36
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1d:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.f17777h
            SG r13 = (p000.InterfaceC1218SG) r13
            er r1 = r2.iterator()
            r4 = r13
        L29:
            r12.f17777h = r4
            r12.f17775f = r1
            r12.f17776g = r3
            java.lang.Object r13 = r1.m29205a(r12)
            if (r13 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L61
            java.lang.Object r13 = r1.m29206c()
            java.lang.Object r5 = r2.mo131n()
            java.lang.Object r5 = p000.C0930Nv.m5061b(r5)
            if (r5 != 0) goto L4e
            r7 = r13
            goto L4f
        L4e:
            r7 = r5
        L4f:
            Wb r6 = new Wb
            V31 r10 = r12.f17781l
            r11 = 0
            Mb r8 = r12.f17779j
            V31 r9 = r12.f17780k
            r6.<init>(r7, r8, r9, r10, r11)
            r13 = 3
            r5 = 0
            p000.AbstractC13263th0.m34687G(r4, r5, r5, r6, r13)
            goto L29
        L61:
            Ti2 r13 = p000.Ti2.f14964a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1563Xb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
