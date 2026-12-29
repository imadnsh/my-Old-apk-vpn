package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: fv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11020fv0 extends P32 implements Function2 {

    /* renamed from: f */
    public VE1 f45297f;

    /* renamed from: g */
    public int f45298g;

    /* renamed from: h */
    public /* synthetic */ Object f45299h;

    /* renamed from: i */
    public final /* synthetic */ V31 f45300i;

    /* renamed from: j */
    public final /* synthetic */ C11183gv0 f45301j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11020fv0(V31 v31, C11183gv0 c11183gv0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45300i = v31;
        this.f45301j = c11183gv0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11020fv0 c11020fv0 = new C11020fv0(this.f45300i, this.f45301j, interfaceC8489yF);
        c11020fv0.f45299h = obj;
        return c11020fv0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C11020fv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x008b, code lost:
    
        if (p000.C90.m1052D(r12, r1, r11) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0066, code lost:
    
        if (p000.IK1.m3480e0(getContext()).mo4880i(r5, r11) == r0) goto L20;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x006e -> B:6:0x003e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x008b -> B:6:0x003e). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.f45298g
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2c
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            VE1 r1 = r11.f45297f
            java.lang.Object r4 = r11.f45299h
            SG r4 = (p000.InterfaceC1218SG) r4
            p000.AbstractC13426uh0.m34954S(r12)
            r8 = r1
            r9 = r4
            goto L3e
        L18:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L20:
            VE1 r1 = r11.f45297f
            java.lang.Object r4 = r11.f45299h
            SG r4 = (p000.InterfaceC1218SG) r4
            p000.AbstractC13426uh0.m34954S(r12)
            r8 = r1
            r9 = r4
            goto L69
        L2c:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.Object r12 = r11.f45299h
            SG r12 = (p000.InterfaceC1218SG) r12
            VE1 r1 = new VE1
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.f16160a = r4
            r9 = r12
            r8 = r1
        L3e:
            iG r5 = new iG
            r10 = 1
            V31 r6 = r11.f45300i
            gv0 r7 = r11.f45301j
            r5.<init>(r6, r7, r8, r9, r10)
            r11.f45299h = r9
            r11.f45297f = r8
            r11.f45298g = r2
            HG r12 = r11.get$context()
            V81 r1 = p000.V81.f16066g
            FG r12 = r12.get(r1)
            if (r12 != 0) goto L8e
            HG r12 = r11.get$context()
            N11 r12 = p000.IK1.m3480e0(r12)
            java.lang.Object r12 = r12.mo4880i(r5, r11)
            if (r12 != r0) goto L69
            goto L8d
        L69:
            float r12 = r8.f16160a
            r1 = 0
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 != 0) goto L3e
            fG r12 = new fG
            r1 = 8
            r12.<init>(r9, r1)
            fK r12 = p000.AbstractC11621je0.m31659T(r12)
            ev0 r1 = new ev0
            r4 = 0
            r1.<init>(r3, r4)
            r11.f45299h = r9
            r11.f45297f = r8
            r11.f45298g = r3
            java.lang.Object r12 = p000.C90.m1052D(r12, r1, r11)
            if (r12 != r0) goto L3e
        L8d:
            return r0
        L8e:
            java.lang.ClassCastException r12 = new java.lang.ClassCastException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11020fv0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
