package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7503jx {

    /* renamed from: a */
    public static final EnumC7503jx f50496a;

    /* renamed from: b */
    public static final EnumC7503jx f50497b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC7503jx[] f50498c;

    static {
        EnumC7503jx enumC7503jx = new EnumC7503jx("NONE", 0);
        f50496a = enumC7503jx;
        EnumC7503jx enumC7503jx2 = new EnumC7503jx("ALL_JSON_OBJECTS", 1);
        EnumC7503jx enumC7503jx3 = new EnumC7503jx("POLYMORPHIC", 2);
        f50497b = enumC7503jx3;
        EnumC7503jx[] enumC7503jxArr = {enumC7503jx, enumC7503jx2, enumC7503jx3};
        f50498c = enumC7503jxArr;
        LV1.m4405s(enumC7503jxArr);
    }

    public static EnumC7503jx valueOf(String str) {
        return (EnumC7503jx) Enum.valueOf(EnumC7503jx.class, str);
    }

    public static EnumC7503jx[] values() {
        return (EnumC7503jx[]) f50498c.clone();
    }
}
