package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WJ1 implements InterfaceC8258um, InterfaceC0278EE {

    /* renamed from: a */
    public final IU0 f16846a;

    /* renamed from: b */
    public final AbstractC8458xm f16847b;

    /* renamed from: c */
    public HS1 f16848c;

    public WJ1(IU0 iu0, AbstractC8526ym abstractC8526ym, VJ1 vj1) {
        this.f16846a = iu0;
        AbstractC8458xm mo5012l0 = vj1.f16201a.mo5012l0();
        this.f16847b = mo5012l0;
        abstractC8526ym.m36208f(mo5012l0);
        mo5012l0.m35837a(this);
    }

    /* renamed from: c */
    public static int m7903c(int i, int i2) {
        int i3 = i / i2;
        if ((i ^ i2) < 0 && i3 * i2 != i) {
            i3--;
        }
        return i - (i3 * i2);
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f16846a.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
    }
}
