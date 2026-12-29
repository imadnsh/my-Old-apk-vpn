package p000;

import java.util.Collection;

/* renamed from: kK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11740kK0 implements InterfaceC13701wL0 {

    /* renamed from: a */
    public final HK0 f50763a;

    public C11740kK0(HK0 hk0) {
        this.f50763a = hk0;
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: a */
    public final int mo30045a() {
        return this.f50763a.m3057g().f59661p;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC13701wL0
    /* renamed from: b */
    public final int mo30046b() {
        int i;
        boolean z;
        long j;
        HK0 hk0 = this.f50763a;
        int i2 = 0;
        if (hk0.m3057g().f59658m.isEmpty()) {
            return 0;
        }
        C13699wK0 m3057g = hk0.m3057g();
        EnumC8937Fg1 enumC8937Fg1 = m3057g.f59662q;
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
        int m35350e = (int) (enumC8937Fg1 == enumC8937Fg12 ? m3057g.m35350e() & 4294967295L : m3057g.m35350e() >> 32);
        C13699wK0 m3057g2 = hk0.m3057g();
        boolean z2 = m3057g2.f59662q == enumC8937Fg12;
        ?? r5 = m3057g2.f59658m;
        if (!r5.isEmpty()) {
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < r5.size()) {
                int m33272O = AbstractC12586pY0.m33272O(z2, m3057g2, i3);
                if (m33272O == -1) {
                    i3++;
                } else {
                    int i6 = i2;
                    while (i3 < r5.size() && AbstractC12586pY0.m33272O(z2, m3057g2, i3) == m33272O) {
                        if (z2) {
                            z = z2;
                            j = ((C13862xK0) r5.get(i3)).f60292n & 4294967295L;
                        } else {
                            z = z2;
                            j = ((C13862xK0) r5.get(i3)).f60292n >> 32;
                        }
                        i6 = Math.max(i6, (int) j);
                        i3++;
                        z2 = z;
                    }
                    i4 += i6;
                    i5++;
                    z2 = z2;
                    i2 = 0;
                }
            }
            i2 = (i4 / i5) + m3057g2.f59664s;
        }
        if (i2 != 0 && (i = m35350e / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: c */
    public final boolean mo30047c() {
        return !((Collection) this.f50763a.m3057g().f59658m).isEmpty();
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: d */
    public final int mo30048d() {
        return this.f50763a.f5634d.f61775b.m4510h();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC13701wL0
    /* renamed from: e */
    public final int mo30049e() {
        return ((C13862xK0) AbstractC8207tz.m34804Z0(this.f50763a.m3057g().f59658m)).f60279a;
    }
}
