package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: nr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC12313nr1 {

    /* renamed from: a */
    public static final EnumC12313nr1 f53582a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12313nr1[] f53583b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12313nr1 EF0;

    static {
        EnumC12313nr1 enumC12313nr1 = new EnumC12313nr1("SRGB", 0);
        EnumC12313nr1 enumC12313nr12 = new EnumC12313nr1("DISPLAY_P3", 1);
        f53582a = enumC12313nr12;
        f53583b = new EnumC12313nr1[]{enumC12313nr1, enumC12313nr12};
    }

    public static EnumC12313nr1 valueOf(String str) {
        return (EnumC12313nr1) Enum.valueOf(EnumC12313nr1.class, str);
    }

    public static EnumC12313nr1[] values() {
        return (EnumC12313nr1[]) f53583b.clone();
    }
}
