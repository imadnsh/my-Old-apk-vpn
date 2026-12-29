package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Fg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC8937Fg1 {

    /* renamed from: a */
    public static final EnumC8937Fg1 f4454a;

    /* renamed from: b */
    public static final EnumC8937Fg1 f4455b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC8937Fg1[] f4456c;

    static {
        EnumC8937Fg1 enumC8937Fg1 = new EnumC8937Fg1("Vertical", 0);
        f4454a = enumC8937Fg1;
        EnumC8937Fg1 enumC8937Fg12 = new EnumC8937Fg1("Horizontal", 1);
        f4455b = enumC8937Fg12;
        EnumC8937Fg1[] enumC8937Fg1Arr = {enumC8937Fg1, enumC8937Fg12};
        f4456c = enumC8937Fg1Arr;
        LV1.m4405s(enumC8937Fg1Arr);
    }

    public static EnumC8937Fg1 valueOf(String str) {
        return (EnumC8937Fg1) Enum.valueOf(EnumC8937Fg1.class, str);
    }

    public static EnumC8937Fg1[] values() {
        return (EnumC8937Fg1[]) f4456c.clone();
    }
}
