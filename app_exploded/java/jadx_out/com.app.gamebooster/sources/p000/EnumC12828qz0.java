package p000;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC12828qz0 {

    /* renamed from: a */
    public static final EnumC12828qz0 f55878a;

    /* renamed from: b */
    public static final EnumC12828qz0 f55879b;

    /* renamed from: c */
    public static final EnumC12828qz0 f55880c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC12828qz0[] f55881d;

    static {
        EnumC12828qz0 enumC12828qz0 = new EnumC12828qz0("BANNER", 0);
        f55878a = enumC12828qz0;
        EnumC12828qz0 enumC12828qz02 = new EnumC12828qz0("INTERSTITIAL", 1);
        f55879b = enumC12828qz02;
        EnumC12828qz0 enumC12828qz03 = new EnumC12828qz0(BrandSafetyUtils.f38777k, 2);
        f55880c = enumC12828qz03;
        EnumC12828qz0[] enumC12828qz0Arr = {enumC12828qz0, enumC12828qz02, enumC12828qz03};
        f55881d = enumC12828qz0Arr;
        LV1.m4405s(enumC12828qz0Arr);
    }

    public static EnumC12828qz0 valueOf(String str) {
        return (EnumC12828qz0) Enum.valueOf(EnumC12828qz0.class, str);
    }

    public static EnumC12828qz0[] values() {
        return (EnumC12828qz0[]) f55881d.clone();
    }
}
