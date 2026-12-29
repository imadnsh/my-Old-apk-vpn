package p000;

import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC9931Xr1 {

    /* renamed from: e */
    public static final Set f18024e;

    /* renamed from: f */
    public static final EnumC9931Xr1 f18025f;

    /* renamed from: g */
    public static final EnumC9931Xr1 f18026g;

    /* renamed from: h */
    public static final EnumC9931Xr1 f18027h;

    /* renamed from: i */
    public static final EnumC9931Xr1 f18028i;

    /* renamed from: j */
    public static final EnumC9931Xr1 f18029j;

    /* renamed from: k */
    public static final EnumC9931Xr1 f18030k;

    /* renamed from: l */
    public static final EnumC9931Xr1 f18031l;

    /* renamed from: m */
    public static final EnumC9931Xr1 f18032m;

    /* renamed from: n */
    public static final /* synthetic */ EnumC9931Xr1[] f18033n;

    /* renamed from: a */
    public final C12352o41 f18034a;

    /* renamed from: b */
    public final C12352o41 f18035b;

    /* renamed from: c */
    public final Object f18036c;

    /* renamed from: d */
    public final Object f18037d;

    static {
        EnumC9931Xr1 enumC9931Xr1 = new EnumC9931Xr1("BOOLEAN", 0, "Boolean");
        f18025f = enumC9931Xr1;
        EnumC9931Xr1 enumC9931Xr12 = new EnumC9931Xr1("CHAR", 1, "Char");
        f18026g = enumC9931Xr12;
        EnumC9931Xr1 enumC9931Xr13 = new EnumC9931Xr1("BYTE", 2, "Byte");
        f18027h = enumC9931Xr13;
        EnumC9931Xr1 enumC9931Xr14 = new EnumC9931Xr1("SHORT", 3, "Short");
        f18028i = enumC9931Xr14;
        EnumC9931Xr1 enumC9931Xr15 = new EnumC9931Xr1("INT", 4, "Int");
        f18029j = enumC9931Xr15;
        EnumC9931Xr1 enumC9931Xr16 = new EnumC9931Xr1("FLOAT", 5, "Float");
        f18030k = enumC9931Xr16;
        EnumC9931Xr1 enumC9931Xr17 = new EnumC9931Xr1("LONG", 6, "Long");
        f18031l = enumC9931Xr17;
        EnumC9931Xr1 enumC9931Xr18 = new EnumC9931Xr1("DOUBLE", 7, "Double");
        f18032m = enumC9931Xr18;
        EnumC9931Xr1[] enumC9931Xr1Arr = {enumC9931Xr1, enumC9931Xr12, enumC9931Xr13, enumC9931Xr14, enumC9931Xr15, enumC9931Xr16, enumC9931Xr17, enumC9931Xr18};
        f18033n = enumC9931Xr1Arr;
        LV1.m4405s(enumC9931Xr1Arr);
        f18024e = AbstractC7626li.m32280R0(new EnumC9931Xr1[]{enumC9931Xr12, enumC9931Xr13, enumC9931Xr14, enumC9931Xr15, enumC9931Xr16, enumC9931Xr17, enumC9931Xr18});
    }

    public EnumC9931Xr1(String str, int i, String str2) {
        this.f18034a = C12352o41.m32908e(str2);
        this.f18035b = C12352o41.m32908e(str2.concat("Array"));
        OM0 om0 = OM0.f10862b;
        this.f18036c = AbstractC13019s81.m34079V(om0, new C9877Wr1(this, 0));
        this.f18037d = AbstractC13019s81.m34079V(om0, new C9877Wr1(this, 1));
    }

    public static EnumC9931Xr1 valueOf(String str) {
        return (EnumC9931Xr1) Enum.valueOf(EnumC9931Xr1.class, str);
    }

    public static EnumC9931Xr1[] values() {
        return (EnumC9931Xr1[]) f18033n.clone();
    }
}
