package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: an */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1778an extends P32 implements Function1 {

    /* renamed from: f */
    public int f20330f;

    /* renamed from: g */
    public final /* synthetic */ C1974bn f20331g;

    /* renamed from: h */
    public final /* synthetic */ C1707Zm f20332h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1778an(C1974bn c1974bn, C1707Zm c1707Zm, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f20331g = c1974bn;
        this.f20332h = c1707Zm;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C1778an(this.f20331g, this.f20332h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1778an) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C1707Zm c1707Zm = this.f20332h;
        C9433Ol1 c9433Ol1 = this.f20331g.f22034c;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f20330f;
        Ti2 ti2 = Ti2.f14964a;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                c9433Ol1.setValue(c1707Zm);
                this.f20330f = 1;
                Object mo129d = c1707Zm.f19576b.mo129d(this);
                if (mo129d != enumC1281TG) {
                    mo129d = ti2;
                }
                if (mo129d == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return ti2;
        } finally {
            c9433Ol1.setValue(null);
        }
    }
}
