package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class EnumC10464cY1 {

    /* renamed from: b */
    public static final EnumC10464cY1 f22587b;

    /* renamed from: c */
    public static final EnumC10464cY1 f22588c;

    /* renamed from: d */
    public static final EnumC10464cY1 f22589d;

    /* renamed from: e */
    public static final C10301bY1 f22590e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC10464cY1[] f22591f;

    /* renamed from: a */
    public final Object f22592a;

    static {
        EnumC10464cY1 enumC10464cY1 = new EnumC10464cY1("NULL", 0, null);
        f22587b = enumC10464cY1;
        EnumC10464cY1 enumC10464cY12 = new EnumC10464cY1("INDEX", 1, -1);
        f22588c = enumC10464cY12;
        EnumC10464cY1 enumC10464cY13 = new EnumC10464cY1("FALSE", 2, Boolean.FALSE);
        f22589d = enumC10464cY13;
        C10301bY1 c10301bY1 = new C10301bY1("MAP_GET_OR_DEFAULT", 3, null);
        f22590e = c10301bY1;
        EnumC10464cY1[] enumC10464cY1Arr = {enumC10464cY1, enumC10464cY12, enumC10464cY13, c10301bY1};
        f22591f = enumC10464cY1Arr;
        LV1.m4405s(enumC10464cY1Arr);
    }

    public EnumC10464cY1(String str, int i, Object obj) {
        this.f22592a = obj;
    }

    public static EnumC10464cY1 valueOf(String str) {
        return (EnumC10464cY1) Enum.valueOf(EnumC10464cY1.class, str);
    }

    public static EnumC10464cY1[] values() {
        return (EnumC10464cY1[]) f22591f.clone();
    }
}
