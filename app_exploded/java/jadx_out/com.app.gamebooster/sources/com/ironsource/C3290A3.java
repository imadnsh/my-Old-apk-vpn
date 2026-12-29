package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.A3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3290A3 implements InterfaceC5123m1 {

    /* renamed from: a */
    private final C4949d4 f27971a;

    /* renamed from: b */
    private final C4959de f27972b;

    /* renamed from: c */
    private final IronSource.EnumC5137a f27973c;

    /* renamed from: com.ironsource.A3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27974a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            try {
                iArr[IronSource.EnumC5137a.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27974a = iArr;
        }
    }

    public C3290A3(C4949d4 c4949d4, C4959de c4959de, IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(c4949d4, "adFormatConfigurations");
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        this.f27971a = c4949d4;
        this.f27972b = c4959de;
        this.f27973c = enumC5137a;
    }

    @Override // com.ironsource.InterfaceC5123m1
    /* renamed from: a */
    public InterfaceC3422H9 mo17583a(InterfaceC3749Zd interfaceC3749Zd) {
        NetworkSettings m21543b;
        C5445ye m21366f;
        AbstractC10379bz0.m10865q(interfaceC3749Zd, "providerName");
        C4959de c4959de = this.f27972b;
        if (c4959de == null || (m21543b = c4959de.m21543b(interfaceC3749Zd.value())) == null) {
            return null;
        }
        int i = a.f27974a[this.f27973c.ordinal()];
        if (i == 1) {
            C5103l3 m21363c = this.f27971a.m21363c();
            if (m21363c != null) {
                return new C5248q3(new C5082k1(m21543b, m21543b.getBannerSettings(), this.f27973c), m21363c);
            }
            return null;
        }
        if (i != 2) {
            if (i == 3 && (m21366f = this.f27971a.m21366f()) != null) {
                return new C5240pe(new C5082k1(m21543b, m21543b.getRewardedVideoSettings(), this.f27973c), m21366f);
            }
            return null;
        }
        C3709X9 m21364d = this.f27971a.m21364d();
        if (m21364d != null) {
            return new C3764aa(new C5082k1(m21543b, m21543b.getInterstitialSettings(), this.f27973c), m21364d);
        }
        return null;
    }
}
