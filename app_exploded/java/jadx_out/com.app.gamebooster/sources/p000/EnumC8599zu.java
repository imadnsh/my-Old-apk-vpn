package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: zu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC8599zu {

    /* renamed from: a */
    public static final EnumC8599zu f62099a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC8599zu[] f62100b;

    static {
        EnumC8599zu enumC8599zu = new EnumC8599zu("FOR_SUBTYPING", 0);
        f62099a = enumC8599zu;
        EnumC8599zu[] enumC8599zuArr = {enumC8599zu, new EnumC8599zu("FOR_INCORPORATION", 1), new EnumC8599zu("FROM_EXPRESSION", 2)};
        f62100b = enumC8599zuArr;
        LV1.m4405s(enumC8599zuArr);
    }

    public static EnumC8599zu valueOf(String str) {
        return (EnumC8599zu) Enum.valueOf(EnumC8599zu.class, str);
    }

    public static EnumC8599zu[] values() {
        return (EnumC8599zu[]) f62100b.clone();
    }
}
