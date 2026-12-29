package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Pp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC9495Pp1 {

    /* renamed from: a */
    public static final EnumC9495Pp1 f11903a;

    /* renamed from: b */
    public static final EnumC9495Pp1 f11904b;

    /* renamed from: c */
    public static final EnumC9495Pp1 f11905c;

    /* renamed from: d */
    public static final EnumC9495Pp1 f11906d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC9495Pp1[] f11907e;

    static {
        EnumC9495Pp1 enumC9495Pp1 = new EnumC9495Pp1("NONE", 0);
        f11903a = enumC9495Pp1;
        EnumC9495Pp1 enumC9495Pp12 = new EnumC9495Pp1("BOX_NONE", 1);
        f11904b = enumC9495Pp12;
        EnumC9495Pp1 enumC9495Pp13 = new EnumC9495Pp1("BOX_ONLY", 2);
        f11905c = enumC9495Pp13;
        EnumC9495Pp1 enumC9495Pp14 = new EnumC9495Pp1("AUTO", 3);
        f11906d = enumC9495Pp14;
        EnumC9495Pp1[] enumC9495Pp1Arr = {enumC9495Pp1, enumC9495Pp12, enumC9495Pp13, enumC9495Pp14};
        f11907e = enumC9495Pp1Arr;
        LV1.m4405s(enumC9495Pp1Arr);
    }

    public static EnumC9495Pp1 valueOf(String str) {
        return (EnumC9495Pp1) Enum.valueOf(EnumC9495Pp1.class, str);
    }

    public static EnumC9495Pp1[] values() {
        return (EnumC9495Pp1[]) f11907e.clone();
    }
}
