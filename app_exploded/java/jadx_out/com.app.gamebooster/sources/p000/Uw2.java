package p000;

import com.ironsource.mediationsdk.IronSource;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Uw2 {
    /* renamed from: a */
    public static final IronSource.EnumC5137a m7538a(EnumC12072mN0 enumC12072mN0) {
        AbstractC10379bz0.m10865q(enumC12072mN0, "<this>");
        int i = AbstractC14286zw2.f62136a[enumC12072mN0.ordinal()];
        if (i == 1) {
            return IronSource.EnumC5137a.BANNER;
        }
        if (i == 2) {
            return IronSource.EnumC5137a.INTERSTITIAL;
        }
        if (i == 3) {
            return IronSource.EnumC5137a.REWARDED_VIDEO;
        }
        if (i == 4) {
            return IronSource.EnumC5137a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
