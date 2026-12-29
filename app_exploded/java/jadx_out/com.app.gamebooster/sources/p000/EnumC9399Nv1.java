package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Nv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC9399Nv1 {

    /* renamed from: a */
    public static final EnumC9399Nv1 f10538a;

    /* renamed from: b */
    public static final EnumC9399Nv1 f10539b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC9399Nv1[] f10540c;

    static {
        EnumC9399Nv1 enumC9399Nv1 = new EnumC9399Nv1("MAIN", 0);
        f10538a = enumC9399Nv1;
        EnumC9399Nv1 enumC9399Nv12 = new EnumC9399Nv1("DEFAULT", 1);
        f10539b = enumC9399Nv12;
        EnumC9399Nv1[] enumC9399Nv1Arr = {enumC9399Nv1, enumC9399Nv12};
        f10540c = enumC9399Nv1Arr;
        LV1.m4405s(enumC9399Nv1Arr);
    }

    public static EnumC9399Nv1 valueOf(String str) {
        return (EnumC9399Nv1) Enum.valueOf(EnumC9399Nv1.class, str);
    }

    public static EnumC9399Nv1[] values() {
        return (EnumC9399Nv1[]) f10540c.clone();
    }
}
