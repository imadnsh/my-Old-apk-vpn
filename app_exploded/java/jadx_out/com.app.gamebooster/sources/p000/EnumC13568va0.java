package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: va0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC13568va0 {

    /* renamed from: a */
    public static final EnumC13568va0 f59154a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC13568va0[] f59155b;

    static {
        EnumC13568va0 enumC13568va0 = new EnumC13568va0("Visible", 0);
        EnumC13568va0 enumC13568va02 = new EnumC13568va0("Clip", 1);
        f59154a = enumC13568va02;
        EnumC13568va0[] enumC13568va0Arr = {enumC13568va0, enumC13568va02, new EnumC13568va0("ExpandIndicator", 2), new EnumC13568va0("ExpandOrCollapseIndicator", 3)};
        f59155b = enumC13568va0Arr;
        LV1.m4405s(enumC13568va0Arr);
    }

    public static EnumC13568va0 valueOf(String str) {
        return (EnumC13568va0) Enum.valueOf(EnumC13568va0.class, str);
    }

    public static EnumC13568va0[] values() {
        return (EnumC13568va0[]) f59155b.clone();
    }
}
