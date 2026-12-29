package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Nr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0926Nr extends P32 implements Function2 {

    /* renamed from: f */
    public int f10488f;

    /* renamed from: g */
    public final /* synthetic */ C0844Mb f10489g;

    /* renamed from: h */
    public final /* synthetic */ float f10490h;

    /* renamed from: i */
    public final /* synthetic */ boolean f10491i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC9618Rx0 f10492j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0926Nr(C0844Mb c0844Mb, float f, boolean z, AbstractC12586pY0 abstractC12586pY0, InterfaceC9618Rx0 interfaceC9618Rx0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10489g = c0844Mb;
        this.f10490h = f;
        this.f10491i = z;
        this.f10492j = interfaceC9618Rx0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0926Nr(this.f10489g, this.f10490h, this.f10491i, null, this.f10492j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0926Nr) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        if ((r1 instanceof p000.C9300Ma0) != false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d2 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0926Nr.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
