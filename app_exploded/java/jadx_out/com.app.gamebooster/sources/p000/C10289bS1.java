package p000;

/* renamed from: bS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10289bS1 implements InterfaceC6572fZ {

    /* renamed from: a */
    public final int f21801a;

    /* renamed from: b */
    public final int f21802b;

    public C10289bS1(int i, int i2) {
        this.f21801a = i;
        this.f21802b = i2;
    }

    @Override // p000.InterfaceC6572fZ
    /* renamed from: a */
    public final void mo458a(C1970bj c1970bj) {
        boolean z = c1970bj.f21965d != -1;
        C1774aj c1774aj = (C1774aj) c1970bj.f21967f;
        if (z) {
            c1970bj.f21965d = -1;
            c1970bj.f21966e = -1;
        }
        int m29587r = C10987fk0.m29587r(this.f21801a, 0, c1774aj.m9337n());
        int m29587r2 = C10987fk0.m29587r(this.f21802b, 0, c1774aj.m9337n());
        if (m29587r != m29587r2) {
            if (m29587r < m29587r2) {
                c1970bj.m10706e(m29587r, m29587r2);
            } else {
                c1970bj.m10706e(m29587r2, m29587r);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10289bS1)) {
            return false;
        }
        C10289bS1 c10289bS1 = (C10289bS1) obj;
        return this.f21801a == c10289bS1.f21801a && this.f21802b == c10289bS1.f21802b;
    }

    public final int hashCode() {
        return (this.f21801a * 31) + this.f21802b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.f21801a);
        sb.append(", end=");
        return AbstractC8323vk.m35204o(sb, this.f21802b, ')');
    }
}
