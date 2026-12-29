package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC13922xj1 {

    /* renamed from: a */
    public static final EnumC13922xj1 f60553a;

    /* renamed from: b */
    public static final EnumC13922xj1 f60554b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC13922xj1[] f60555c;

    static {
        EnumC13922xj1 enumC13922xj1 = new EnumC13922xj1("RENDER_OVERRIDE", 0);
        f60553a = enumC13922xj1;
        EnumC13922xj1 enumC13922xj12 = new EnumC13922xj1("RENDER_OPEN", 1);
        f60554b = enumC13922xj12;
        EnumC13922xj1[] enumC13922xj1Arr = {enumC13922xj1, enumC13922xj12, new EnumC13922xj1("RENDER_OPEN_OVERRIDE", 2)};
        f60555c = enumC13922xj1Arr;
        LV1.m4405s(enumC13922xj1Arr);
    }

    public static EnumC13922xj1 valueOf(String str) {
        return (EnumC13922xj1) Enum.valueOf(EnumC13922xj1.class, str);
    }

    public static EnumC13922xj1[] values() {
        return (EnumC13922xj1[]) f60555c.clone();
    }
}
