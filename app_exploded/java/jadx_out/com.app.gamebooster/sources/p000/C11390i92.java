package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: i92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11390i92 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46956f;

    /* renamed from: g */
    public final /* synthetic */ NO0 f46957g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11390i92(NO0 no0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46957g = no0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11390i92(this.f46957g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11390i92) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46956f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        this.f46956f = 1;
        NO0 no0 = this.f46957g;
        no0.getClass();
        ((C13167t31) no0.f10109a).f57524a.collect(new Q90(6, new E31(), no0), this);
        return enumC1281TG;
    }
}
