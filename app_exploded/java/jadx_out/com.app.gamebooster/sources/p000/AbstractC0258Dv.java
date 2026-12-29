package p000;

/* renamed from: Dv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0258Dv extends AbstractC8398wv {

    /* renamed from: d */
    public final InterfaceC13999y90 f3011d;

    public AbstractC0258Dv(int i, EnumC6392cr enumC6392cr, InterfaceC0481HG interfaceC0481HG, InterfaceC13999y90 interfaceC13999y90) {
        super(interfaceC0481HG, i, enumC6392cr);
        this.f3011d = interfaceC13999y90;
    }

    @Override // p000.AbstractC8398wv, p000.InterfaceC13999y90
    public final Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        if (this.f60016b == -3) {
            InterfaceC0481HG context = interfaceC8489yF.getContext();
            Boolean bool = Boolean.FALSE;
            C0307Eg c0307Eg = new C0307Eg(29);
            InterfaceC0481HG interfaceC0481HG = this.f60015a;
            InterfaceC0481HG plus = !((Boolean) interfaceC0481HG.fold(bool, c0307Eg)).booleanValue() ? context.plus(interfaceC0481HG) : AbstractC0677K8.m4007D(context, interfaceC0481HG, false);
            if (AbstractC10379bz0.m10859k(plus, context)) {
                Object mo1672i = mo1672i(a90, interfaceC8489yF);
                if (mo1672i == EnumC1281TG.f14601a) {
                    return mo1672i;
                }
            } else {
                V81 v81 = V81.f16064e;
                if (AbstractC10379bz0.m10859k(plus.get(v81), context.get(v81))) {
                    InterfaceC0481HG context2 = interfaceC8489yF.getContext();
                    if (!(a90 instanceof C11427iQ1) && !(a90 instanceof C13511v91)) {
                        a90 = new C0714Kc(a90, context2);
                    }
                    Object m34713d0 = AbstractC13263th0.m34713d0(plus, a90, AbstractC0492HP.m3115S(plus), new C0192Cv(this, null), interfaceC8489yF);
                    if (m34713d0 == EnumC1281TG.f14601a) {
                        return m34713d0;
                    }
                }
            }
            return Ti2.f14964a;
        }
        Object collect = super.collect(a90, interfaceC8489yF);
        if (collect == EnumC1281TG.f14601a) {
            return collect;
        }
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC8398wv
    /* renamed from: e */
    public final Object mo927e(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        Object mo1672i = mo1672i(new C11427iQ1(interfaceC14273zs1), interfaceC8489yF);
        return mo1672i == EnumC1281TG.f14601a ? mo1672i : Ti2.f14964a;
    }

    /* renamed from: i */
    public abstract Object mo1672i(A90 a90, InterfaceC8489yF interfaceC8489yF);

    @Override // p000.AbstractC8398wv
    public final String toString() {
        return this.f3011d + " -> " + super.toString();
    }
}
