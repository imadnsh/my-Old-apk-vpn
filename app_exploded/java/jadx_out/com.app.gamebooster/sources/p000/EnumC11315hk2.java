package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: hk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11315hk2 {

    /* renamed from: d */
    public static final /* synthetic */ EnumC11315hk2[] f46555d;

    /* renamed from: a */
    public final C7576kx f46556a;

    /* renamed from: b */
    public final C12352o41 f46557b;

    /* renamed from: c */
    public final C7576kx f46558c;

    static {
        EnumC11315hk2[] enumC11315hk2Arr = {new EnumC11315hk2("UBYTE", 0, C10987fk0.m29537J("kotlin/UByte", false)), new EnumC11315hk2("USHORT", 1, C10987fk0.m29537J("kotlin/UShort", false)), new EnumC11315hk2("UINT", 2, C10987fk0.m29537J("kotlin/UInt", false)), new EnumC11315hk2("ULONG", 3, C10987fk0.m29537J("kotlin/ULong", false))};
        f46555d = enumC11315hk2Arr;
        LV1.m4405s(enumC11315hk2Arr);
    }

    public EnumC11315hk2(String str, int i, C7576kx c7576kx) {
        this.f46556a = c7576kx;
        C12352o41 m32099f = c7576kx.m32099f();
        this.f46557b = m32099f;
        this.f46558c = new C7576kx(c7576kx.f51275a, C12352o41.m32908e(m32099f.m32911b() + "Array"));
    }

    public static EnumC11315hk2 valueOf(String str) {
        return (EnumC11315hk2) Enum.valueOf(EnumC11315hk2.class, str);
    }

    public static EnumC11315hk2[] values() {
        return (EnumC11315hk2[]) f46555d.clone();
    }
}
