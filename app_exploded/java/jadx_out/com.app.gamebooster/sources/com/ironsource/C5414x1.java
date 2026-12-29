package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.x1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5414x1 implements InterfaceC5432y1 {

    /* renamed from: a */
    private final IronSource.EnumC5137a f38194a;

    /* renamed from: com.ironsource.x1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38195a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            try {
                iArr[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.EnumC5137a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38195a = iArr;
        }
    }

    public C5414x1(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        this.f38194a = enumC5137a;
    }

    @Override // com.ironsource.InterfaceC5432y1
    /* renamed from: a */
    public InterfaceC5450z1 mo24641a(InterfaceC5357u1 interfaceC5357u1) {
        AbstractC10379bz0.m10865q(interfaceC5357u1, "eventBaseData");
        int i = a.f38195a[this.f38194a.ordinal()];
        if (i == 1) {
            return new C3691W9(interfaceC5357u1);
        }
        if (i == 2) {
            return new C5427xe(interfaceC5357u1);
        }
        if (i == 3) {
            return new C5046i3(interfaceC5357u1);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + this.f38194a);
    }
}
