package p000;

import org.apache.commons.p027io.FilenameUtils;

/* renamed from: t10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13160t10 extends C9009Gp1 {

    /* renamed from: l */
    public final FQ1 f57501l;

    /* renamed from: m */
    public final C13497v42 f57502m;

    public C13160t10(final String str, final int i) {
        super(str, null, i);
        this.f57501l = FQ1.f4233g;
        this.f57502m = AbstractC13019s81.m34078U(new InterfaceC13254te0() { // from class: s10
            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int i2 = i;
                AQ1[] aq1Arr = new AQ1[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    aq1Arr[i3] = AbstractC9028Gz0.m2847E(str + FilenameUtils.EXTENSION_SEPARATOR + this.f5288e[i3], H12.f5434i, new AQ1[0]);
                }
                return aq1Arr;
            }
        });
    }

    @Override // p000.C9009Gp1, p000.AQ1
    /* renamed from: b */
    public final QF0 mo106b() {
        return this.f57501l;
    }

    @Override // p000.C9009Gp1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AQ1)) {
            return false;
        }
        AQ1 aq1 = (AQ1) obj;
        return aq1.mo106b() == FQ1.f4233g && this.f5284a.equals(aq1.mo113i()) && AbstractC10379bz0.m10859k(Uv2.m7520o(this), Uv2.m7520o(aq1));
    }

    @Override // p000.C9009Gp1, p000.AQ1
    /* renamed from: h */
    public final AQ1 mo112h(int i) {
        return ((AQ1[]) this.f57502m.getValue())[i];
    }

    @Override // p000.C9009Gp1
    public final int hashCode() {
        int hashCode = this.f5284a.hashCode();
        C6732i1 c6732i1 = new C6732i1(this);
        int i = 1;
        while (c6732i1.hasNext()) {
            int i2 = i * 31;
            String str = (String) c6732i1.next();
            i = i2 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i;
    }

    @Override // p000.C9009Gp1
    public final String toString() {
        return AbstractC8207tz.m34802X0(new C7755ni(this, 4), ", ", this.f5284a.concat("("), ")", null, 56);
    }
}
