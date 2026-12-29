package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: k82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11713k82 extends P32 implements Function2 {

    /* renamed from: f */
    public int f50633f;

    /* renamed from: g */
    public final /* synthetic */ C12694q82 f50634g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11713k82(C12694q82 c12694q82, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50634g = c12694q82;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11713k82(this.f50634g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11713k82) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C8380wd c8380wd;
        InterfaceC1921ay interfaceC1921ay;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f50633f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C12694q82 c12694q82 = this.f50634g;
        if (C13512v92.m35088c(c12694q82.m33491n().f883b) || !c12694q82.m33487j() || (c12694q82.f55340f instanceof C11483im1)) {
            c8380wd = null;
        } else {
            c8380wd = AbstractC13019s81.m34071N(c12694q82.m33491n());
            C8380wd m34074Q = AbstractC13019s81.m34074Q(c12694q82.m33491n(), c12694q82.m33491n().f882a.f59823b.length());
            C8380wd m34073P = AbstractC13019s81.m34073P(c12694q82.m33491n(), c12694q82.m33491n().f882a.f59823b.length());
            C8248ud c8248ud = new C8248ud(m34074Q);
            c8248ud.m34930a(m34073P);
            C8380wd m34934e = c8248ud.m34934e();
            int m35091f = C13512v92.m35091f(c12694q82.m33491n().f883b);
            c12694q82.f55337c.invoke(C12694q82.m33481e(m34934e, AbstractC10369bv2.m10785g(m35091f, m35091f)));
            c12694q82.m33494q(EnumC12453oj0.f54236a);
            c12694q82.f55335a.f10399e = true;
        }
        if (c8380wd != null && (interfaceC1921ay = c12694q82.f55342h) != null) {
            C1653Yx m2922W = H02.m2922W(c8380wd);
            this.f50633f = 1;
            ((C6608g8) interfaceC1921ay).m29735a(m2922W);
            if (ti2 == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return ti2;
    }
}
