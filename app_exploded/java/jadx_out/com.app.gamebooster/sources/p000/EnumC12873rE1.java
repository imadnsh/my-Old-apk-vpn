package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC12873rE1 {

    /* renamed from: a */
    public static final EnumC12873rE1 f56023a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12873rE1[] f56024b;

    static {
        EnumC12873rE1 enumC12873rE1 = new EnumC12873rE1("ALLOW", 0);
        f56023a = enumC12873rE1;
        f56024b = new EnumC12873rE1[]{enumC12873rE1, new EnumC12873rE1("PREVENT_WHEN_EMPTY", 1), new EnumC12873rE1("PREVENT", 2)};
    }

    public static EnumC12873rE1 valueOf(String str) {
        return (EnumC12873rE1) Enum.valueOf(EnumC12873rE1.class, str);
    }

    public static EnumC12873rE1[] values() {
        return (EnumC12873rE1[]) f56024b.clone();
    }
}
