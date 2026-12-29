package p000;

import expo.modules.fetch.NativeResponse;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C61 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ NativeResponse f1593f;

    /* renamed from: g */
    public final /* synthetic */ EnumC10922fI1 f1594g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61(NativeResponse nativeResponse, EnumC10922fI1 enumC10922fI1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1593f = nativeResponse;
        this.f1594g = enumC10922fI1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C61(this.f1593f, this.f1594g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C61 c61 = (C61) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c61.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        AbstractC8539yz.m36248A0(this.f1593f.f44507f, new C11599jV0(this.f1594g, 7));
        return Ti2.f14964a;
    }
}
