package p000;

/* renamed from: Fu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8964Fu0 extends Og2 {

    /* renamed from: b */
    public final Eg2[] f4617b;

    /* renamed from: c */
    public final Ig2[] f4618c;

    /* renamed from: d */
    public final boolean f4619d;

    public C8964Fu0(Eg2[] eg2Arr, Ig2[] ig2Arr, boolean z) {
        AbstractC10379bz0.m10865q(eg2Arr, "parameters");
        AbstractC10379bz0.m10865q(ig2Arr, "arguments");
        this.f4617b = eg2Arr;
        this.f4618c = ig2Arr;
        this.f4619d = z;
    }

    @Override // p000.Og2
    /* renamed from: b */
    public final boolean mo2024b() {
        return this.f4619d;
    }

    @Override // p000.Og2
    /* renamed from: d */
    public final Ig2 mo2026d(AbstractC13206tI0 abstractC13206tI0) {
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        Eg2 eg2 = mo1043c instanceof Eg2 ? (Eg2) mo1043c : null;
        if (eg2 != null) {
            int index = eg2.getIndex();
            Eg2[] eg2Arr = this.f4617b;
            if (index < eg2Arr.length && AbstractC10379bz0.m10859k(eg2Arr[index].mo2811o(), eg2.mo2811o())) {
                return this.f4618c[index];
            }
        }
        return null;
    }

    @Override // p000.Og2
    /* renamed from: e */
    public final boolean mo2027e() {
        return this.f4618c.length == 0;
    }
}
