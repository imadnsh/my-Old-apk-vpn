package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: e82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10735e82 {

    /* renamed from: g */
    public static final PH1 f43846g = AbstractC13263th0.m34688H(new NQ1(1), new T72(3));

    /* renamed from: a */
    public final C9217Kl1 f43847a;

    /* renamed from: b */
    public final C9217Kl1 f43848b = new C9217Kl1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: c */
    public final C9271Ll1 f43849c = new C9271Ll1(0);

    /* renamed from: d */
    public C11403iE1 f43850d = C11403iE1.f47004e;

    /* renamed from: e */
    public long f43851e = C13512v92.f58875b;

    /* renamed from: f */
    public final C9433Ol1 f43852f;

    public C10735e82(EnumC8937Fg1 enumC8937Fg1, float f) {
        this.f43847a = new C9217Kl1(f);
        this.f43852f = new C9433Ol1(enumC8937Fg1, U81.f15242l);
    }

    /* renamed from: a */
    public final void m29002a(EnumC8937Fg1 enumC8937Fg1, C11403iE1 c11403iE1, int i, int i2) {
        float f = i2 - i;
        this.f43848b.m4182i(f);
        float f2 = c11403iE1.f47005a;
        float f3 = c11403iE1.f47006b;
        C11403iE1 c11403iE12 = this.f43850d;
        float f4 = c11403iE12.f47005a;
        C9217Kl1 c9217Kl1 = this.f43847a;
        if (f2 != f4 || f3 != c11403iE12.f47006b) {
            boolean z = enumC8937Fg1 == EnumC8937Fg1.f4454a;
            if (z) {
                f2 = f3;
            }
            float f5 = z ? c11403iE1.f47008d : c11403iE1.f47007c;
            float m4181h = c9217Kl1.m4181h();
            float f6 = i;
            float f7 = m4181h + f6;
            c9217Kl1.m4182i(c9217Kl1.m4181h() + ((f5 <= f7 && (f2 >= m4181h || f5 - f2 <= f6)) ? (f2 >= m4181h || f5 - f2 > f6) ? 0.0f : f2 - m4181h : f5 - f7));
            this.f43850d = c11403iE1;
        }
        c9217Kl1.m4182i(C10987fk0.m29585q(c9217Kl1.m4181h(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f));
        this.f43849c.m4511i(i);
    }
}
