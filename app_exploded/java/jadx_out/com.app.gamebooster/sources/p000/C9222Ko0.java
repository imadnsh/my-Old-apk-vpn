package p000;

import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: Ko0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9222Ko0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ boolean f8203f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC8235uQ f8204g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9222Ko0(InterfaceC8235uQ interfaceC8235uQ, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8204g = interfaceC8235uQ;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9222Ko0 c9222Ko0 = new C9222Ko0(this.f8204g, interfaceC8489yF);
        c9222Ko0.f8203f = ((Boolean) obj).booleanValue();
        return c9222Ko0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C9222Ko0) create(bool, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z = this.f8203f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        return new Pair(this.f8204g, Boolean.valueOf(z));
    }
}
