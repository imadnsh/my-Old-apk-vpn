package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z71 extends AbstractC1405VD {

    /* renamed from: b */
    public final int f19023b;

    static {
        AbstractC10379bz0.m10864p(C13996y80.m35990l("NetworkNotRoamingCtrlr"), "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z71(AbstractC7457jE abstractC7457jE) {
        super(abstractC7457jE);
        AbstractC10379bz0.m10865q(abstractC7457jE, "tracker");
        this.f19023b = 7;
    }

    @Override // p000.AbstractC1405VD
    /* renamed from: a */
    public final int mo7599a() {
        return this.f19023b;
    }

    @Override // p000.AbstractC1405VD
    /* renamed from: b */
    public final boolean mo7600b(C12655pv2 c12655pv2) {
        return c12655pv2.f55196j.f54647a == 4;
    }

    @Override // p000.AbstractC1405VD
    /* renamed from: c */
    public final boolean mo7601c(Object obj) {
        C12201n81 c12201n81 = (C12201n81) obj;
        AbstractC10379bz0.m10865q(c12201n81, "value");
        return (c12201n81.f52956a && c12201n81.f52959d) ? false : true;
    }
}
