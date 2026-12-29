package p000;

import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: AV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC0033AV {

    /* renamed from: a */
    public static final EnumC0033AV f234a;

    /* renamed from: b */
    public static final EnumC0033AV f235b;

    /* renamed from: c */
    public static final EnumC0033AV f236c;

    /* renamed from: d */
    public static final EnumC0033AV f237d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC0033AV[] f238e;

    static {
        EnumC0033AV enumC0033AV = new EnumC0033AV("Up", 0);
        f234a = enumC0033AV;
        EnumC0033AV enumC0033AV2 = new EnumC0033AV("Drag", 1);
        f235b = enumC0033AV2;
        EnumC0033AV enumC0033AV3 = new EnumC0033AV(AndroidInitializeBoldSDK.MSG_TIMEOUT, 2);
        f236c = enumC0033AV3;
        EnumC0033AV enumC0033AV4 = new EnumC0033AV("Cancel", 3);
        f237d = enumC0033AV4;
        EnumC0033AV[] enumC0033AVArr = {enumC0033AV, enumC0033AV2, enumC0033AV3, enumC0033AV4};
        f238e = enumC0033AVArr;
        LV1.m4405s(enumC0033AVArr);
    }

    public static EnumC0033AV valueOf(String str) {
        return (EnumC0033AV) Enum.valueOf(EnumC0033AV.class, str);
    }

    public static EnumC0033AV[] values() {
        return (EnumC0033AV[]) f238e.clone();
    }
}
