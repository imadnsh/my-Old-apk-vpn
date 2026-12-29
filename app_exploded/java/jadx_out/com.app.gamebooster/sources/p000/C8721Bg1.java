package p000;

import java.security.MessageDigest;

/* renamed from: Bg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8721Bg1 implements KF0 {

    /* renamed from: b */
    public final C1452Vs f1209b = new C1452Vs(0);

    /* renamed from: a */
    public final Object m711a(C14075yg1 c14075yg1) {
        C1452Vs c1452Vs = this.f1209b;
        return c1452Vs.containsKey(c14075yg1) ? c1452Vs.get(c14075yg1) : c14075yg1.f61329a;
    }

    @Override // p000.KF0
    public final boolean equals(Object obj) {
        if (obj instanceof C8721Bg1) {
            return this.f1209b.equals(((C8721Bg1) obj).f1209b);
        }
        return false;
    }

    @Override // p000.KF0
    public final int hashCode() {
        return this.f1209b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f1209b + '}';
    }

    @Override // p000.KF0
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            C1452Vs c1452Vs = this.f1209b;
            if (i >= c1452Vs.f22544c) {
                return;
            }
            C14075yg1 c14075yg1 = (C14075yg1) c1452Vs.m11054f(i);
            Object m11055j = this.f1209b.m11055j(i);
            InterfaceC13913xg1 interfaceC13913xg1 = c14075yg1.f61330b;
            if (c14075yg1.f61332d == null) {
                c14075yg1.f61332d = c14075yg1.f61331c.getBytes(KF0.f7801a);
            }
            interfaceC13913xg1.mo1578a(c14075yg1.f61332d, m11055j, messageDigest);
            i++;
        }
    }
}
