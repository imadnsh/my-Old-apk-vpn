package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: nl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12294nl0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f53434f;

    /* renamed from: g */
    public final /* synthetic */ C12623pl0 f53435g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12294nl0(C12623pl0 c12623pl0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53435g = c12623pl0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12294nl0(this.f53435g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12294nl0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53434f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f53434f = 1;
            if (C12623pl0.m33401r0(this.f53435g, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
