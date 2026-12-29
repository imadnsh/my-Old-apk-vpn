package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XN1 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f17632f;

    /* renamed from: g */
    public final /* synthetic */ long f17633g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XN1(long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17633g = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        XN1 xn1 = new XN1(this.f17633g, interfaceC8489yF);
        xn1.f17632f = obj;
        return xn1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        XN1 xn1 = (XN1) create((C11423iO1) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        xn1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C11912lO1 c11912lO1 = ((C11423iO1) this.f17632f).f47097a;
        c11912lO1.m32204c(c11912lO1.f51547k, this.f17633g, 1);
        return Ti2.f14964a;
    }
}
