package p000;

import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: hF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC6681hF {

    /* renamed from: b */
    public static final EnumC6681hF f46190b;

    /* renamed from: c */
    public static final EnumC6681hF f46191c;

    /* renamed from: d */
    public static final EnumC6681hF f46192d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC6681hF[] f46193e;

    /* renamed from: a */
    public final String f46194a;

    static {
        EnumC6681hF enumC6681hF = new EnumC6681hF("PLAIN_TEXT", 0, "plain-text");
        f46190b = enumC6681hF;
        EnumC6681hF enumC6681hF2 = new EnumC6681hF("HTML", 1, CreativeInfo.f40166al);
        f46191c = enumC6681hF2;
        EnumC6681hF enumC6681hF3 = new EnumC6681hF("IMAGE", 2, "image");
        f46192d = enumC6681hF3;
        EnumC6681hF[] enumC6681hFArr = {enumC6681hF, enumC6681hF2, enumC6681hF3};
        f46193e = enumC6681hFArr;
        LV1.m4405s(enumC6681hFArr);
    }

    public EnumC6681hF(String str, int i, String str2) {
        this.f46194a = str2;
    }

    public static EnumC6681hF valueOf(String str) {
        return (EnumC6681hF) Enum.valueOf(EnumC6681hF.class, str);
    }

    public static EnumC6681hF[] values() {
        return (EnumC6681hF[]) f46193e.clone();
    }
}
