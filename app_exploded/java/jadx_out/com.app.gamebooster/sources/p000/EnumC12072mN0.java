package p000;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mN0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC12072mN0 {

    /* renamed from: b */
    public static final EnumC12072mN0 f52440b;

    /* renamed from: c */
    public static final EnumC12072mN0 f52441c;

    /* renamed from: d */
    public static final EnumC12072mN0 f52442d;

    /* renamed from: e */
    public static final EnumC12072mN0 f52443e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC12072mN0[] f52444f;

    /* renamed from: a */
    public final String f52445a;

    static {
        EnumC12072mN0 enumC12072mN0 = new EnumC12072mN0("BANNER", 0, "banner");
        f52440b = enumC12072mN0;
        EnumC12072mN0 enumC12072mN02 = new EnumC12072mN0("INTERSTITIAL", 1, "interstitial");
        f52441c = enumC12072mN02;
        EnumC12072mN0 enumC12072mN03 = new EnumC12072mN0(BrandSafetyUtils.f38777k, 2, "rewarded");
        f52442d = enumC12072mN03;
        EnumC12072mN0 enumC12072mN04 = new EnumC12072mN0("NATIVE_AD", 3, "nativeAd");
        f52443e = enumC12072mN04;
        EnumC12072mN0[] enumC12072mN0Arr = {enumC12072mN0, enumC12072mN02, enumC12072mN03, enumC12072mN04};
        f52444f = enumC12072mN0Arr;
        LV1.m4405s(enumC12072mN0Arr);
    }

    public EnumC12072mN0(String str, int i, String str2) {
        this.f52445a = str2;
    }

    public static EnumC12072mN0 valueOf(String str) {
        return (EnumC12072mN0) Enum.valueOf(EnumC12072mN0.class, str);
    }

    public static EnumC12072mN0[] values() {
        return (EnumC12072mN0[]) f52444f.clone();
    }
}
