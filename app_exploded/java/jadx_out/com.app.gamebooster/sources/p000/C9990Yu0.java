package p000;

import java.util.ArrayList;

/* renamed from: Yu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9990Yu0 {

    /* renamed from: a */
    public final AbstractC7743nW f18897a;

    /* renamed from: b */
    public C9720Tu0 f18898b;

    /* renamed from: c */
    public C9882Wu0 f18899c;

    /* renamed from: d */
    public C9828Vu0 f18900d;

    /* renamed from: e */
    public C9774Uu0 f18901e;

    /* renamed from: f */
    public AbstractC10216az0 f18902f;

    /* renamed from: g */
    public CY1 f18903g;

    /* renamed from: h */
    public long f18904h = 9205357640488583168L;

    /* renamed from: i */
    public C8069rw f18905i;

    /* renamed from: j */
    public final C10044Zu0 f18906j;

    /* renamed from: k */
    public final C10044Zu0 f18907k;

    /* renamed from: l */
    public long f18908l;

    public C9990Yu0(AbstractC7743nW abstractC7743nW) {
        this.f18897a = abstractC7743nW;
        C10044Zu0 c10044Zu0 = new C10044Zu0();
        c10044Zu0.f19682b = new ArrayList();
        this.f18906j = c10044Zu0;
        C10044Zu0 c10044Zu02 = new C10044Zu0();
        c10044Zu02.f19682b = new ArrayList();
        this.f18907k = c10044Zu02;
        this.f18908l = 0L;
    }

    /* renamed from: c */
    public static void m8721c(C9990Yu0 c9990Yu0, C9612Ru0 c9612Ru0, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        AbstractC7743nW abstractC7743nW = c9990Yu0.f18897a;
        C9828Vu0 c9828Vu0 = c9990Yu0.f18900d;
        if (c9828Vu0 == null) {
            c9828Vu0 = new C9828Vu0();
            c9828Vu0.f16566k = null;
            c9828Vu0.f16567l = Long.MAX_VALUE;
            c9828Vu0.f16568m = false;
            c9990Yu0.f18900d = c9828Vu0;
        }
        c9828Vu0.f16566k = c9612Ru0;
        c9828Vu0.f16567l = j;
        C8069rw c8069rw = c9990Yu0.f18905i;
        if (c8069rw == null) {
            c9990Yu0.f18905i = new C8069rw(abstractC7743nW.f53251c);
        } else {
            c8069rw.f56560c = abstractC7743nW.f53251c;
            c8069rw.f56559b = j2;
        }
        c9828Vu0.f16568m = false;
        c9990Yu0.f18902f = c9828Vu0;
    }

    /* renamed from: a */
    public final void m8722a() {
        C9720Tu0 c9720Tu0 = this.f18898b;
        if (c9720Tu0 == null) {
            EnumC9666Su0 enumC9666Su0 = EnumC9666Su0.f14223c;
            c9720Tu0 = new C9720Tu0();
            c9720Tu0.f15075k = enumC9666Su0;
            c9720Tu0.f15076l = false;
            this.f18898b = c9720Tu0;
        }
        c9720Tu0.f15075k = EnumC9666Su0.f14223c;
        c9720Tu0.f15076l = false;
        this.f18902f = c9720Tu0;
    }

    /* renamed from: b */
    public final void m8723b(C9612Ru0 c9612Ru0, long j, C8069rw c8069rw) {
        C9774Uu0 c9774Uu0 = this.f18901e;
        if (c9774Uu0 == null) {
            c9774Uu0 = new C9774Uu0();
            c9774Uu0.f15852k = null;
            c9774Uu0.f15853l = Long.MAX_VALUE;
            this.f18901e = c9774Uu0;
        }
        c9774Uu0.f15852k = c9612Ru0;
        c9774Uu0.f15853l = j;
        c8069rw.f56559b = 0L;
        this.f18902f = c9774Uu0;
    }

    /* renamed from: d */
    public final CY1 m8724d() {
        CY1 cy1 = this.f18903g;
        if (cy1 != null) {
            return cy1;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    /* renamed from: e */
    public final void m8725e(C9612Ru0 c9612Ru0, C9558Qu0 c9558Qu0, long j) {
        AbstractC7743nW abstractC7743nW = this.f18897a;
        long mo8549O = IK1.m3493r0(abstractC7743nW).mo8549O(0L);
        if (!C13089sd1.m34277b(this.f18904h, 9205357640488583168L) && !C13089sd1.m34277b(mo8549O, this.f18904h)) {
            this.f18908l = C13089sd1.m34282g(this.f18908l, C13089sd1.m34281f(mo8549O, this.f18904h));
        }
        this.f18904h = mo8549O;
        EnumC8937Fg1 enumC8937Fg1 = abstractC7743nW.f53251c;
        AbstractC10379bz0.m10862n(enumC8937Fg1);
        C8241uW c8241uW = AbstractC8307vW.f59088a;
        if (Math.abs(Float.intBitsToFloat((int) (enumC8937Fg1 == EnumC8937Fg1.f4454a ? j & 4294967295L : j >> 32))) > 2.0f) {
            AbstractC10379bz0.m10852e(m8724d(), c9612Ru0, abstractC7743nW.f53251c, c9558Qu0, this.f18906j, this.f18908l);
            C10044Zu0 c10044Zu0 = this.f18907k;
            ArrayList arrayList = c10044Zu0.f19682b;
            if (arrayList.size() == 3) {
                int i = c10044Zu0.f19681a;
                c10044Zu0.f19681a = i + 1;
                arrayList.set(i, new C13089sd1(j));
            } else {
                arrayList.add(new C13089sd1(j));
            }
            if (c10044Zu0.f19681a == 3) {
                c10044Zu0.f19681a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((C13089sd1) arrayList.get(i2)).f57104a >> 32))));
            }
            float m34789K0 = (float) AbstractC8207tz.m34789K0(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((C13089sd1) arrayList.get(i3)).f57104a & 4294967295L))));
            }
            abstractC7743nW.m32731C0(new C1423VV((Float.floatToRawIntBits((float) AbstractC8207tz.m34789K0(arrayList3)) & 4294967295L) | (Float.floatToRawIntBits(m34789K0) << 32), true));
        }
    }

    /* renamed from: f */
    public final void m8726f(C9612Ru0 c9612Ru0, C9612Ru0 c9612Ru02, C9558Qu0 c9558Qu0, long j) {
        if (this.f18903g == null) {
            this.f18903g = new CY1();
        }
        this.f18908l = 0L;
        CY1 m8724d = m8724d();
        AbstractC7743nW abstractC7743nW = this.f18897a;
        AbstractC10379bz0.m10852e(m8724d, c9612Ru0, abstractC7743nW.f53251c, c9558Qu0, this.f18906j, this.f18908l);
        long m34281f = C13089sd1.m34281f(AbstractC10379bz0.m10835R(c9612Ru02, abstractC7743nW.f53251c, c9558Qu0), j);
        if (((Boolean) abstractC7743nW.f53252d.invoke(new C10680dq1(1))).booleanValue()) {
            this.f18904h = IK1.m3493r0(abstractC7743nW).mo8549O(0L);
            abstractC7743nW.m32731C0(new C1492WV(m34281f));
        }
        C10044Zu0 c10044Zu0 = this.f18907k;
        c10044Zu0.f19681a = 0;
        c10044Zu0.f19682b.clear();
    }
}
