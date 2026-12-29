package p000;

/* renamed from: Zk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10025Zk1 {

    /* renamed from: a */
    public static final float f19555a = 56;

    /* renamed from: b */
    public static final C9971Yk1 f19556b;

    /* renamed from: c */
    public static final C9215Kk1 f19557c;

    static {
        C9971Yk1 c9971Yk1 = new C9971Yk1(0);
        f19556b = c9971Yk1;
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        f19557c = new C9215Kk1(0, 0, 0, 0, 0, 0, C6505eZ.f44225i, new JK0(2), AbstractC1676ZI.m8923b(C12505p00.f54523a), c9971Yk1, AbstractC8158tE.m34612b(0, 0, 15));
    }

    /* renamed from: a */
    public static final long m9044a(C9215Kk1 c9215Kk1, int i) {
        int i2 = c9215Kk1.f8160c;
        long j = i * (c9215Kk1.f8159b + i2);
        int i3 = -c9215Kk1.f8163f;
        long j2 = ((j + i3) + c9215Kk1.f8161d) - i2;
        int m4172e = (int) (c9215Kk1.f8162e == EnumC8937Fg1.f4455b ? c9215Kk1.m4172e() >> 32 : c9215Kk1.m4172e() & 4294967295L);
        long m29587r = j2 - (m4172e - C10987fk0.m29587r(c9215Kk1.f8171n.mo4738h(m4172e, c9215Kk1.f8159b, i3, r1), 0, m4172e));
        if (m29587r < 0) {
            return 0L;
        }
        return m29587r;
    }
}
