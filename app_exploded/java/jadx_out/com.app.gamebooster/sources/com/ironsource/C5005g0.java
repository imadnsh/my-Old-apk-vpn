package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.EnumC12072mN0;
import p000.Uv2;

/* renamed from: com.ironsource.g0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5005g0 {

    /* renamed from: a */
    private final IronSource.EnumC5137a f35074a;

    /* renamed from: b */
    private final UUID f35075b;

    /* renamed from: c */
    private final String f35076c;

    /* renamed from: d */
    private C3336Cd f35077d;

    /* renamed from: e */
    private final C5097kg f35078e;

    /* renamed from: f */
    private final Double f35079f;

    /* renamed from: com.ironsource.g0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35080a;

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
            f35080a = iArr;
        }
    }

    public C5005g0(IronSource.EnumC5137a enumC5137a, UUID uuid, String str, C3336Cd c3336Cd, C5097kg c5097kg, Double d) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(uuid, "adId");
        AbstractC10379bz0.m10865q(str, "adUnitId");
        this.f35074a = enumC5137a;
        this.f35075b = uuid;
        this.f35076c = str;
        this.f35077d = c3336Cd;
        this.f35078e = c5097kg;
        this.f35079f = d;
    }

    /* renamed from: a */
    public final IronSource.EnumC5137a m21756a() {
        return this.f35074a;
    }

    /* renamed from: b */
    public final UUID m21758b() {
        return this.f35075b;
    }

    /* renamed from: c */
    public final String m21759c() {
        return this.f35076c;
    }

    /* renamed from: d */
    public final Double m21760d() {
        return this.f35079f;
    }

    /* renamed from: e */
    public final EnumC12072mN0 m21761e() {
        int i = a.f35080a[this.f35074a.ordinal()];
        if (i == 1) {
            return EnumC12072mN0.f52442d;
        }
        if (i == 2) {
            return EnumC12072mN0.f52441c;
        }
        if (i == 3) {
            return EnumC12072mN0.f52440b;
        }
        if (i == 4) {
            return EnumC12072mN0.f52443e;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: f */
    public final C3336Cd m21762f() {
        return this.f35077d;
    }

    /* renamed from: g */
    public final C5097kg m21763g() {
        return this.f35078e;
    }

    /* renamed from: h */
    public final boolean m21764h() {
        return Uv2.m7484S(IronSource.EnumC5137a.REWARDED_VIDEO, IronSource.EnumC5137a.INTERSTITIAL).contains(this.f35074a);
    }

    /* renamed from: a */
    public final void m21757a(C3336Cd c3336Cd) {
        this.f35077d = c3336Cd;
    }

    public /* synthetic */ C5005g0(IronSource.EnumC5137a enumC5137a, UUID uuid, String str, C3336Cd c3336Cd, C5097kg c5097kg, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC5137a, uuid, str, (i & 8) != 0 ? null : c3336Cd, (i & 16) != 0 ? null : c5097kg, (i & 32) != 0 ? null : d);
    }
}
