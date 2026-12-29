package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.S3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3613S3 {

    /* renamed from: com.ironsource.S3$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f29772a;

        static {
            int[] iArr = new int[EnumC3703X3.values().length];
            try {
                iArr[EnumC3703X3.f30169a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3703X3.f30170b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3703X3.f30171c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29772a = iArr;
        }
    }

    /* renamed from: a */
    public final int m19560a(EnumC3703X3 enumC3703X3) {
        AbstractC10379bz0.m10865q(enumC3703X3, "cappingType");
        int i = a.f29772a[enumC3703X3.ordinal()];
        if (i == 1 || i == 2) {
            return 3000;
        }
        if (i == 3) {
            return 3001;
        }
        throw new NoWhenBranchMatchedException();
    }
}
