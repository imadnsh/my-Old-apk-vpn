package p000;

import kotlin.jvm.functions.Function2;
import okhttp3.Response;

/* renamed from: y61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13991y61 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Response f60905f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13991y61(Response response, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f60905f = response;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13991y61(this.f60905f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13991y61 c13991y61 = (C13991y61) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13991y61.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f60905f.close();
        return Ti2.f14964a;
    }
}
