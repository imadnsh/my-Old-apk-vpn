package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fl2 implements InterfaceC11994lt2 {

    /* renamed from: a */
    public final String f4508a;

    /* renamed from: b */
    public final C9433Ol1 f4509b;

    public Fl2(C10210ax0 c10210ax0, String str) {
        this.f4508a = str;
        this.f4509b = AbstractC11621je0.m31648I(c10210ax0);
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: a */
    public final int mo2375a(InterfaceC2015cR interfaceC2015cR) {
        return m2379e().f21584b;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: b */
    public final int mo2376b(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0) {
        return m2379e().f21585c;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: c */
    public final int mo2377c(InterfaceC2015cR interfaceC2015cR) {
        return m2379e().f21586d;
    }

    @Override // p000.InterfaceC11994lt2
    /* renamed from: d */
    public final int mo2378d(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0) {
        return m2379e().f21583a;
    }

    /* renamed from: e */
    public final C10210ax0 m2379e() {
        return (C10210ax0) this.f4509b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Fl2) {
            return AbstractC10379bz0.m10859k(m2379e(), ((Fl2) obj).m2379e());
        }
        return false;
    }

    /* renamed from: f */
    public final void m2380f(C10210ax0 c10210ax0) {
        this.f4509b.setValue(c10210ax0);
    }

    public final int hashCode() {
        return this.f4508a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4508a);
        sb.append("(left=");
        sb.append(m2379e().f21583a);
        sb.append(", top=");
        sb.append(m2379e().f21584b);
        sb.append(", right=");
        sb.append(m2379e().f21585c);
        sb.append(", bottom=");
        return AbstractC8323vk.m35204o(sb, m2379e().f21586d, ')');
    }
}
