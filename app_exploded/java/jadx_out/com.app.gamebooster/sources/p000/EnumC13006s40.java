package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: s40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC13006s40 {

    /* renamed from: a */
    public static final EnumC13006s40 f56687a;

    /* renamed from: b */
    public static final EnumC13006s40 f56688b;

    /* renamed from: c */
    public static final EnumC13006s40 f56689c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC13006s40[] f56690d;

    static {
        EnumC13006s40 enumC13006s40 = new EnumC13006s40("GAME", 0);
        f56687a = enumC13006s40;
        EnumC13006s40 enumC13006s402 = new EnumC13006s40("NOTIFICATION", 1);
        f56688b = enumC13006s402;
        EnumC13006s40 enumC13006s403 = new EnumC13006s40("CONFIG", 2);
        f56689c = enumC13006s403;
        EnumC13006s40[] enumC13006s40Arr = {enumC13006s40, enumC13006s402, enumC13006s403};
        f56690d = enumC13006s40Arr;
        LV1.m4405s(enumC13006s40Arr);
    }

    public static EnumC13006s40 valueOf(String str) {
        return (EnumC13006s40) Enum.valueOf(EnumC13006s40.class, str);
    }

    public static EnumC13006s40[] values() {
        return (EnumC13006s40[]) f56690d.clone();
    }
}
