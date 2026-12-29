package p000;

import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: K9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0678K9 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f7698a;

    /* renamed from: b */
    public final /* synthetic */ Object f7699b;

    /* renamed from: c */
    public final /* synthetic */ Object f7700c;

    /* renamed from: d */
    public final /* synthetic */ Object f7701d;

    /* renamed from: e */
    public final /* synthetic */ Object f7702e;

    /* renamed from: f */
    public final /* synthetic */ Object f7703f;

    public /* synthetic */ C0678K9(C6423dI c6423dI, InterfaceC13578vd1 interfaceC13578vd1, B82 b82, C10768eN0 c10768eN0, AX1 ax1) {
        this.f7698a = 2;
        this.f7700c = c6423dI;
        this.f7701d = interfaceC13578vd1;
        this.f7699b = b82;
        this.f7702e = c10768eN0;
        this.f7703f = ax1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f7698a;
        Ti2 ti2 = Ti2.f14964a;
        Object obj2 = this.f7703f;
        Object obj3 = this.f7702e;
        Object obj4 = this.f7699b;
        Object obj5 = this.f7701d;
        Object obj6 = this.f7700c;
        switch (i) {
            case 0:
                C10931fN0 c10931fN0 = (C10931fN0) obj;
                XM0 xm0 = ((C1078Q9) obj6).f12276a;
                c10931fN0.f44938h = (B82) obj4;
                c10931fN0.f44939i = (C10038Zr0) obj5;
                c10931fN0.f44933c = (C0567Ib) obj3;
                c10931fN0.f44934d = (Function1) obj2;
                c10931fN0.f44935e = xm0 != null ? xm0.f17626b : null;
                c10931fN0.f44936f = xm0 != null ? xm0.f17627c : null;
                c10931fN0.f44937g = xm0 != null ? (Bn2) AbstractC10379bz0.m10819B(xm0, AbstractC1277TC.f14562s) : null;
                return ti2;
            case 1:
                C2018cT c2018cT = (C2018cT) obj4;
                YE1 ye1 = (YE1) obj6;
                VE1 ve1 = (VE1) obj5;
                C11912lO1 c11912lO1 = (C11912lO1) obj3;
                TE1 te1 = (TE1) obj2;
                float floatValue = ((Float) obj).floatValue();
                C11368i21 m11042g = C2018cT.m11042g((C7496jr) c2018cT.f22512f);
                if (m11042g != null) {
                    c2018cT.m11047h(m11042g);
                    C11368i21 m30165a = ((C11368i21) ye1.f18428a).m30165a(m11042g);
                    ye1.f18428a = m30165a;
                    ve1.f16160a = c11912lO1.m32210i(c11912lO1.m32206e(m30165a.f46783a));
                    te1.f14597a = !AbstractC11205h21.m29978a(r3 - floatValue);
                }
                return Boolean.valueOf(m11042g != null);
            default:
                InterfaceC13578vd1 interfaceC13578vd1 = (InterfaceC13578vd1) obj5;
                B82 b82 = (B82) obj4;
                C10768eN0 c10768eN0 = (C10768eN0) obj3;
                AX1 ax1 = (AX1) obj2;
                C13697wJ0 c13697wJ0 = (C13697wJ0) ((InterfaceC0683KE) obj);
                c13697wJ0.m35344a();
                C8333vu c8333vu = c13697wJ0.f59631a;
                float m4181h = ((C6423dI) obj6).f43302c.m4181h();
                if (m4181h != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    long j = b82.f883b;
                    int i2 = C13512v92.f58876c;
                    int mo238N = interfaceC13578vd1.mo238N((int) (j >> 32));
                    C10901f92 m29106d = c10768eN0.m29106d();
                    C11403iE1 m29012c = m29106d != null ? m29106d.f44681a.m29012c(mo238N) : new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    float floor = (float) Math.floor(c13697wJ0.mo1656f0(H72.f5485a));
                    if (floor < 1.0f) {
                        floor = 1.0f;
                    }
                    float f = floor / 2;
                    float f2 = m29012c.f47005a + f;
                    float intBitsToFloat = Float.intBitsToFloat((int) (c8333vu.mo3592b() >> 32)) - f;
                    if (f2 > intBitsToFloat) {
                        f2 = intBitsToFloat;
                    }
                    if (f2 >= f) {
                        f = f2;
                    }
                    float floor2 = ((int) floor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
                    long floatToRawIntBits = (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(m29012c.f47006b) & 4294967295L);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(m29012c.f47008d) & 4294967295L);
                    InterfaceC8202tu interfaceC8202tu = c8333vu.f59385a.f58707c;
                    C1760aa c1760aa = c8333vu.f59388d;
                    if (c1760aa == null) {
                        c1760aa = H02.m2933e();
                        c1760aa.m9300n(1);
                        c8333vu.f59388d = c1760aa;
                    }
                    ax1.mo36417applyToPq9zytI(c8333vu.mo3592b(), c1760aa, m4181h);
                    Paint paint = (Paint) c1760aa.f20129b;
                    if (!AbstractC10379bz0.m10859k((AbstractC0262Dz) c1760aa.f20131d, null)) {
                        c1760aa.m9294h(null);
                    }
                    if (c1760aa.f20128a != 3) {
                        c1760aa.m9292f(3);
                    }
                    if (paint.getStrokeWidth() != floor) {
                        c1760aa.m9299m(floor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        ((Paint) c1760aa.f20129b).setStrokeMiter(4.0f);
                    }
                    if (c1760aa.m9289c() != 0) {
                        c1760aa.m9297k(0);
                    }
                    if (c1760aa.m9290d() != 0) {
                        c1760aa.m9298l(0);
                    }
                    if (!paint.isFilterBitmap()) {
                        c1760aa.m9295i(1);
                    }
                    interfaceC8202tu.mo28758k(floatToRawIntBits, floatToRawIntBits2, c1760aa);
                }
                return ti2;
        }
    }

    public /* synthetic */ C0678K9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f7698a = i;
        this.f7699b = obj;
        this.f7700c = obj2;
        this.f7701d = obj3;
        this.f7702e = obj4;
        this.f7703f = obj5;
    }
}
