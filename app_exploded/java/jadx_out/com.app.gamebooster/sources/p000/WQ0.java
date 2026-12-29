package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WQ0 extends P32 implements Function2 {

    /* renamed from: f */
    public TE1 f16937f;

    /* renamed from: g */
    public int f16938g;

    /* renamed from: h */
    public final /* synthetic */ ZQ0 f16939h;

    /* renamed from: i */
    public final /* synthetic */ TE1 f16940i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WQ0(ZQ0 zq0, TE1 te1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16939h = zq0;
        this.f16940i = te1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WQ0(this.f16939h, this.f16940i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WQ0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (p000.ZQ0.m8961d(r2, r17) == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0140, code lost:
    
        if (r2 == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017d, code lost:
    
        if (r2 == r1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0193, code lost:
    
        if (p000.ZQ0.m8961d(r2, r17) == r1) goto L77;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.WQ0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
