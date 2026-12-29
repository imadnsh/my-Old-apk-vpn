package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PZ1 extends AbstractC9198Kc0 {

    /* renamed from: b */
    public final /* synthetic */ VO1 f11658b;

    /* renamed from: c */
    public final /* synthetic */ QZ1 f11659c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PZ1(QZ1 qz1, VO1 vo1, VO1 vo12) {
        super(vo1);
        this.f11659c = qz1;
        this.f11658b = vo12;
    }

    @Override // p000.AbstractC9198Kc0, p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        UO1 mo383d = this.f11658b.mo383d(j);
        XO1 xo1 = mo383d.f15387a;
        long j2 = xo1.f17639a;
        long j3 = xo1.f17640b;
        long j4 = this.f11659c.f12533a;
        XO1 xo12 = new XO1(j2, j3 + j4);
        XO1 xo13 = mo383d.f15388b;
        return new UO1(xo12, new XO1(xo13.f17639a, xo13.f17640b + j4));
    }
}
