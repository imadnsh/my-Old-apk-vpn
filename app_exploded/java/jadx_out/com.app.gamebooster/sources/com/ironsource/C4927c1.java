package com.ironsource;

import com.ironsource.C4933c7;
import com.ironsource.mediationsdk.IronSource;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.c1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4927c1 {

    /* renamed from: a */
    public static final C4927c1 f34574a = new C4927c1();

    /* renamed from: com.ironsource.c1$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f34575a;

        static {
            int[] iArr = new int[IronSource.EnumC5137a.values().length];
            try {
                iArr[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IronSource.EnumC5137a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IronSource.EnumC5137a.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f34575a = iArr;
        }
    }

    private C4927c1() {
    }

    /* renamed from: a */
    public static final C4933c7.a m21266a(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, "adUnit");
        int i = a.f34575a[enumC5137a.ordinal()];
        if (i == 1) {
            return C4933c7.a.REWARDED_VIDEO;
        }
        if (i == 2) {
            return C4933c7.a.INTERSTITIAL;
        }
        if (i == 3) {
            return C4933c7.a.BANNER;
        }
        if (i == 4) {
            return C4933c7.a.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }
}
