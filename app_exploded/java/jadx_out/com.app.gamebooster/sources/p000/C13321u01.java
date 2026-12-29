package p000;

/* renamed from: u01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13321u01 {

    /* renamed from: h */
    public static C13321u01 f58137h;

    /* renamed from: a */
    public final EnumC10270bJ0 f58138a;

    /* renamed from: b */
    public final F92 f58139b;

    /* renamed from: c */
    public final C6432dR f58140c;

    /* renamed from: d */
    public final InterfaceC9033Hb0 f58141d;

    /* renamed from: e */
    public final F92 f58142e;

    /* renamed from: f */
    public float f58143f = Float.NaN;

    /* renamed from: g */
    public float f58144g = Float.NaN;

    public C13321u01(EnumC10270bJ0 enumC10270bJ0, F92 f92, C6432dR c6432dR, InterfaceC9033Hb0 interfaceC9033Hb0) {
        this.f58138a = enumC10270bJ0;
        this.f58139b = f92;
        this.f58140c = c6432dR;
        this.f58141d = interfaceC9033Hb0;
        this.f58142e = AbstractC11188gw2.m29885S(f92, enumC10270bJ0);
    }

    /* renamed from: a */
    public final long m34832a(int i, long j) {
        int m33514i;
        float f = this.f58144g;
        float f2 = this.f58143f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = AbstractC13484v01.f58775a;
            long m34612b = AbstractC8158tE.m34612b(0, 0, 15);
            F92 f92 = this.f58142e;
            C6432dR c6432dR = this.f58140c;
            float m28828b = AbstractC1676ZI.m8925d(str, f92, m34612b, c6432dR, this.f58141d, 1, 96).m28828b();
            float m28828b2 = AbstractC1676ZI.m8925d(AbstractC13484v01.f58776b, this.f58142e, AbstractC8158tE.m34612b(0, 0, 15), c6432dR, this.f58141d, 2, 96).m28828b() - m28828b;
            this.f58144g = m28828b;
            this.f58143f = m28828b2;
            f2 = m28828b2;
            f = m28828b;
        }
        if (i != 1) {
            int round = Math.round((f2 * (i - 1)) + f);
            m33514i = round >= 0 ? round : 0;
            int m33512g = C7945qE.m33512g(j);
            if (m33514i > m33512g) {
                m33514i = m33512g;
            }
        } else {
            m33514i = C7945qE.m33514i(j);
        }
        return AbstractC8158tE.m34611a(C7945qE.m33515j(j), C7945qE.m33513h(j), m33514i, C7945qE.m33512g(j));
    }
}
