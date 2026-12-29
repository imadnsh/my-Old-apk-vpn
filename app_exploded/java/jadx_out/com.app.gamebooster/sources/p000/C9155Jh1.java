package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: Jh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9155Jh1 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f7340i;

    /* renamed from: j */
    public final /* synthetic */ int f7341j;

    /* renamed from: k */
    public final /* synthetic */ AbstractC10837eo1 f7342k;

    /* renamed from: l */
    public final /* synthetic */ AbstractC10837eo1 f7343l;

    /* renamed from: m */
    public final /* synthetic */ AbstractC10837eo1 f7344m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC10837eo1 f7345n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC10837eo1 f7346o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC10837eo1 f7347p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC10837eo1 f7348q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC10837eo1 f7349r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC10837eo1 f7350s;

    /* renamed from: t */
    public final /* synthetic */ C9209Kh1 f7351t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC12584pX0 f7352u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9155Jh1(int i, int i2, AbstractC10837eo1 abstractC10837eo1, AbstractC10837eo1 abstractC10837eo12, AbstractC10837eo1 abstractC10837eo13, AbstractC10837eo1 abstractC10837eo14, AbstractC10837eo1 abstractC10837eo15, AbstractC10837eo1 abstractC10837eo16, AbstractC10837eo1 abstractC10837eo17, AbstractC10837eo1 abstractC10837eo18, AbstractC10837eo1 abstractC10837eo19, C9209Kh1 c9209Kh1, InterfaceC12584pX0 interfaceC12584pX0) {
        super(1);
        this.f7340i = i;
        this.f7341j = i2;
        this.f7342k = abstractC10837eo1;
        this.f7343l = abstractC10837eo12;
        this.f7344m = abstractC10837eo13;
        this.f7345n = abstractC10837eo14;
        this.f7346o = abstractC10837eo15;
        this.f7347p = abstractC10837eo16;
        this.f7348q = abstractC10837eo17;
        this.f7349r = abstractC10837eo18;
        this.f7350s = abstractC10837eo19;
        this.f7351t = c9209Kh1;
        this.f7352u = interfaceC12584pX0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        int i;
        AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
        C9209Kh1 c9209Kh1 = this.f7351t;
        float f2 = c9209Kh1.f8117c;
        boolean z = c9209Kh1.f8116b;
        InterfaceC12584pX0 interfaceC12584pX0 = this.f7352u;
        float density = interfaceC12584pX0.getDensity();
        EnumC10270bJ0 layoutDirection = interfaceC12584pX0.getLayoutDirection();
        InterfaceC12947rk1 interfaceC12947rk1 = c9209Kh1.f8118d;
        float f3 = AbstractC9101Ih1.f6536a;
        AbstractC10674do1.m28912o(abstractC10674do1, this.f7349r, 0L);
        float f4 = S72.f13672b;
        AbstractC10837eo1 abstractC10837eo1 = this.f7350s;
        int i2 = this.f7340i - (abstractC10837eo1 != null ? abstractC10837eo1.f44410b : 0);
        int m29576l0 = C10987fk0.m29576l0(((C13273tk1) interfaceC12947rk1).f57962b * density);
        int m29576l02 = C10987fk0.m29576l0(H02.m2938j(interfaceC12947rk1, layoutDirection) * density);
        float f5 = S72.f13673c * density;
        AbstractC10837eo1 abstractC10837eo12 = this.f7342k;
        if (abstractC10837eo12 != null) {
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo12, 0, Math.round((1 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * ((i2 - abstractC10837eo12.f44410b) / 2.0f)));
        }
        AbstractC10837eo1 abstractC10837eo13 = this.f7347p;
        if (abstractC10837eo13 != null) {
            if (z) {
                f = 2.0f;
                i = Math.round((1 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * ((i2 - abstractC10837eo13.f44410b) / 2.0f));
            } else {
                f = 2.0f;
                i = m29576l0;
            }
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo13, C10987fk0.m29576l0(abstractC10837eo12 == null ? 0.0f : (1 - f2) * (abstractC10837eo12.f44409a - f5)) + m29576l02, AbstractC6490eM.m29057b0(f2, i, -(abstractC10837eo13.f44410b / 2)));
        } else {
            f = 2.0f;
        }
        AbstractC10837eo1 abstractC10837eo14 = this.f7344m;
        if (abstractC10837eo14 != null) {
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo14, abstractC10837eo12 != null ? abstractC10837eo12.f44409a : 0, AbstractC9101Ih1.m3653e(z, i2, m29576l0, abstractC10837eo13, abstractC10837eo14));
        }
        int i3 = (abstractC10837eo12 != null ? abstractC10837eo12.f44409a : 0) + (abstractC10837eo14 != null ? abstractC10837eo14.f44409a : 0);
        AbstractC10837eo1 abstractC10837eo15 = this.f7346o;
        AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo15, i3, AbstractC9101Ih1.m3653e(z, i2, m29576l0, abstractC10837eo13, abstractC10837eo15));
        AbstractC10837eo1 abstractC10837eo16 = this.f7348q;
        if (abstractC10837eo16 != null) {
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo16, i3, AbstractC9101Ih1.m3653e(z, i2, m29576l0, abstractC10837eo13, abstractC10837eo16));
        }
        int i4 = this.f7341j;
        AbstractC10837eo1 abstractC10837eo17 = this.f7343l;
        AbstractC10837eo1 abstractC10837eo18 = this.f7345n;
        if (abstractC10837eo18 != null) {
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo18, (i4 - (abstractC10837eo17 != null ? abstractC10837eo17.f44409a : 0)) - abstractC10837eo18.f44409a, AbstractC9101Ih1.m3653e(z, i2, m29576l0, abstractC10837eo13, abstractC10837eo18));
        }
        if (abstractC10837eo17 != null) {
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo17, i4 - abstractC10837eo17.f44409a, Math.round((1 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * ((i2 - abstractC10837eo17.f44410b) / f)));
        }
        if (abstractC10837eo1 != null) {
            AbstractC10674do1.m28913q(abstractC10674do1, abstractC10837eo1, 0, i2);
        }
        return Ti2.f14964a;
    }
}
