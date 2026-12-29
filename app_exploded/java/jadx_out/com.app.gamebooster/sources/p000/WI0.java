package p000;

import java.util.Map;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WI0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f16835f;

    /* renamed from: g */
    public final /* synthetic */ XI0 f16836g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WI0(XI0 xi0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16836g = xi0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        WI0 wi0 = new WI0(this.f16836g, interfaceC8489yF);
        wi0.f16835f = obj;
        return wi0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WI0) create((NJ0) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        NJ0 nj0 = (NJ0) this.f16835f;
        AbstractC8988Gf0 abstractC8988Gf0 = (AbstractC8988Gf0) nj0.mo4926b(5);
        if (!abstractC8988Gf0.f5167a.equals(nj0)) {
            abstractC8988Gf0.m2763c();
            AbstractC8988Gf0.m2760d(abstractC8988Gf0.f5168b, nj0);
        }
        MJ0 mj0 = (MJ0) abstractC8988Gf0;
        int m4928p = ((NJ0) mj0.f5168b).m4928p();
        mj0.m2763c();
        NJ0.m4923m((NJ0) mj0.f5168b, m4928p);
        mj0.m2763c();
        NJ0.m4922l((NJ0) mj0.f5168b);
        XI0 xi0 = this.f16836g;
        for (Map.Entry entry : xi0.f17560b.entrySet()) {
            RJ0 rj0 = (RJ0) entry.getKey();
            int intValue = ((Number) entry.getValue()).intValue();
            if (xi0.f17563e.contains(new Integer(intValue))) {
                OJ0 m5594o = PJ0.m5594o();
                m5594o.m2763c();
                PJ0.m5592k((PJ0) m5594o.f5168b, rj0);
                m5594o.m2763c();
                PJ0.m5593l((PJ0) m5594o.f5168b, intValue);
                mj0.m2763c();
                NJ0.m4921k((NJ0) mj0.f5168b, (PJ0) m5594o.m2761a());
            }
        }
        return mj0.m2761a();
    }
}
