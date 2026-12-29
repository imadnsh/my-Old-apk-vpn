package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: ck */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2038ck extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C6452dk f22749f;

    /* renamed from: g */
    public final /* synthetic */ ReactApplicationContext f22750g;

    /* renamed from: h */
    public final /* synthetic */ Function1 f22751h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2038ck(C6452dk c6452dk, ReactApplicationContext reactApplicationContext, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f22749f = c6452dk;
        this.f22750g = reactApplicationContext;
        this.f22751h = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C2038ck(this.f22749f, this.f22750g, this.f22751h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C2038ck) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C6452dk c6452dk = this.f22749f;
        String str = (String) c6452dk.f43565b.invoke(this.f22750g);
        if (str == null || str.length() == 0) {
            return C11432iT0.f47131a;
        }
        return new C11269hT0(((Number) this.f22751h.invoke(new C10617dT0(str, (String) c6452dk.f43566c.invoke(), (String) c6452dk.f43567d.invoke(), (String) c6452dk.f43568e.invoke(), ((Boolean) c6452dk.f43570g.invoke()).booleanValue(), (String) c6452dk.f43569f.invoke()))).intValue());
    }
}
