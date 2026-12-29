package p000;

/* renamed from: cu2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10530cu2 {

    /* renamed from: a */
    public static final C12515p31 f42883a;

    /* renamed from: b */
    public static final InterfaceC10203au2[] f42884b;

    static {
        C12515p31 c12515p31 = new C12515p31(8);
        InterfaceC10203au2.f21572a.getClass();
        C10366bu2 c10366bu2 = Zt2.f19676g;
        c12515p31.m33137i(1, c10366bu2);
        C10366bu2 c10366bu22 = Zt2.f19675f;
        c12515p31.m33137i(2, c10366bu22);
        C10366bu2 c10366bu23 = Zt2.f19671b;
        c12515p31.m33137i(4, c10366bu23);
        C10366bu2 c10366bu24 = Zt2.f19673d;
        c12515p31.m33137i(8, c10366bu24);
        C10366bu2 c10366bu25 = Zt2.f19677h;
        c12515p31.m33137i(16, c10366bu25);
        C10366bu2 c10366bu26 = Zt2.f19674e;
        c12515p31.m33137i(32, c10366bu26);
        C10366bu2 c10366bu27 = Zt2.f19678i;
        c12515p31.m33137i(64, c10366bu27);
        C10366bu2 c10366bu28 = Zt2.f19672c;
        c12515p31.m33137i(128, c10366bu28);
        f42883a = c12515p31;
        f42884b = new InterfaceC10203au2[]{c10366bu2, c10366bu22, c10366bu23, c10366bu27, c10366bu25, c10366bu26, c10366bu24, Zt2.f19679j, c10366bu28};
    }

    /* renamed from: a */
    public static final void m28621a(VT0 vt0, C8860Dw0 c8860Dw0, long j, int i, int i2) {
        if (R81.m6246w(j, -1L)) {
            return;
        }
        vt0.m7626a(c8860Dw0.m1674b(), (int) ((j >>> 48) & 65535));
        vt0.m7626a(c8860Dw0.m1676d(), (int) ((j >>> 32) & 65535));
        vt0.m7626a(c8860Dw0.m1675c(), i - ((int) ((j >>> 16) & 65535)));
        vt0.m7626a(c8860Dw0.m1673a(), i2 - ((int) (j & 65535)));
    }
}
