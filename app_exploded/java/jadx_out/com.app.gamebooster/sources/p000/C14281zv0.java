package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14281zv0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f62119f;

    /* renamed from: g */
    public final /* synthetic */ C9128Iv0 f62120g;

    /* renamed from: h */
    public final /* synthetic */ int f62121h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14281zv0(C9128Iv0 c9128Iv0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f62120g = c9128Iv0;
        this.f62121h = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14281zv0(this.f62120g, this.f62121h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14281zv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f62119f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f62119f = 1;
            if (C9128Iv0.m3697b(this.f62120g, this.f62121h, this) == enumC1281TG) {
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
