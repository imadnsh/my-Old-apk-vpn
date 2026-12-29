package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: lx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7644lx {

    /* renamed from: b */
    public static final EnumC7644lx f51970b;

    /* renamed from: c */
    public static final EnumC7644lx f51971c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC7644lx[] f51972d;

    /* renamed from: e */
    public static final /* synthetic */ C13486v10 f51973e;

    /* renamed from: a */
    public final C8343w2 f51974a;

    static {
        EnumC7644lx enumC7644lx = new EnumC7644lx("CLASS", 0, 0);
        EnumC7644lx enumC7644lx2 = new EnumC7644lx("INTERFACE", 1, 1);
        EnumC7644lx enumC7644lx3 = new EnumC7644lx("ENUM_CLASS", 2, 2);
        EnumC7644lx enumC7644lx4 = new EnumC7644lx("ENUM_ENTRY", 3, 3);
        EnumC7644lx enumC7644lx5 = new EnumC7644lx("ANNOTATION_CLASS", 4, 4);
        EnumC7644lx enumC7644lx6 = new EnumC7644lx("OBJECT", 5, 5);
        f51970b = enumC7644lx6;
        EnumC7644lx enumC7644lx7 = new EnumC7644lx("COMPANION_OBJECT", 6, 6);
        f51971c = enumC7644lx7;
        EnumC7644lx[] enumC7644lxArr = {enumC7644lx, enumC7644lx2, enumC7644lx3, enumC7644lx4, enumC7644lx5, enumC7644lx6, enumC7644lx7};
        f51972d = enumC7644lxArr;
        f51973e = LV1.m4405s(enumC7644lxArr);
    }

    public EnumC7644lx(String str, int i, int i2) {
        R80 r80 = T80.f14470f;
        AbstractC10379bz0.m10864p(r80, "CLASS_KIND");
        this.f51974a = new C8343w2(r80, i2);
    }

    public static EnumC7644lx valueOf(String str) {
        return (EnumC7644lx) Enum.valueOf(EnumC7644lx.class, str);
    }

    public static EnumC7644lx[] values() {
        return (EnumC7644lx[]) f51972d.clone();
    }
}
