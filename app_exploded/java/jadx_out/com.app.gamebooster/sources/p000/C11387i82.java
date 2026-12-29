package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: i82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11387i82 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46931f;

    /* renamed from: g */
    public final /* synthetic */ C12694q82 f46932g;

    /* renamed from: h */
    public final /* synthetic */ boolean f46933h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11387i82(C12694q82 c12694q82, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46932g = c12694q82;
        this.f46933h = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11387i82(this.f46932g, this.f46933h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11387i82) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C8380wd c8380wd;
        InterfaceC1921ay interfaceC1921ay;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46931f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C12694q82 c12694q82 = this.f46932g;
        if (C13512v92.m35088c(c12694q82.m33491n().f883b) || (c12694q82.f55340f instanceof C11483im1)) {
            c8380wd = null;
        } else {
            c8380wd = AbstractC13019s81.m34071N(c12694q82.m33491n());
            if (this.f46933h) {
                int m35090e = C13512v92.m35090e(c12694q82.m33491n().f883b);
                c12694q82.f55337c.invoke(C12694q82.m33481e(c12694q82.m33491n().f882a, AbstractC10369bv2.m10785g(m35090e, m35090e)));
                c12694q82.m33494q(EnumC12453oj0.f54236a);
            }
        }
        if (c8380wd != null && (interfaceC1921ay = c12694q82.f55342h) != null) {
            C1653Yx m2922W = H02.m2922W(c8380wd);
            this.f46931f = 1;
            ((C6608g8) interfaceC1921ay).m29735a(m2922W);
            if (ti2 == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return ti2;
    }
}
