package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class KL0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f7872a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC9917Xk1 f7873b;

    public /* synthetic */ KL0(AbstractC9917Xk1 abstractC9917Xk1, int i) {
        this.f7872a = i;
        this.f7873b = abstractC9917Xk1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int mo8258m;
        switch (this.f7872a) {
            case 0:
                mo8258m = this.f7873b.mo8258m();
                break;
            case 1:
                mo8258m = this.f7873b.mo8258m();
                break;
            case 2:
                AbstractC9917Xk1 abstractC9917Xk1 = this.f7873b;
                return Integer.valueOf(abstractC9917Xk1.f17959k.mo2271a() ? abstractC9917Xk1.f17968t.m4510h() : ((C9271Ll1) abstractC9917Xk1.f17952d.f49898c).m4510h());
            case 3:
                AbstractC9917Xk1 abstractC9917Xk12 = this.f7873b;
                C9271Ll1 c9271Ll1 = abstractC9917Xk12.f17967s;
                boolean mo2271a = abstractC9917Xk12.f17959k.mo2271a();
                C11569jG0 c11569jG0 = abstractC9917Xk12.f17952d;
                mo8258m = abstractC9917Xk12.m8256k(!mo2271a ? ((C9271Ll1) c11569jG0.f49898c).m4510h() : c9271Ll1.m4510h() != -1 ? c9271Ll1.m4510h() : Math.abs(((C9217Kl1) c11569jG0.f49899d).m4181h()) >= Math.abs(Math.min(abstractC9917Xk12.f17965q.mo1656f0(AbstractC10025Zk1.f19555a), ((float) abstractC9917Xk12.m8259n()) / 2.0f) / ((float) abstractC9917Xk12.m8259n())) ? ((Boolean) abstractC9917Xk12.f17947G.getValue()).booleanValue() ? abstractC9917Xk12.f17953e + 1 : abstractC9917Xk12.f17953e : ((C9271Ll1) c11569jG0.f49898c).m4510h());
                break;
            default:
                mo8258m = this.f7873b.mo8258m();
                break;
        }
        return Integer.valueOf(mo8258m);
    }
}
