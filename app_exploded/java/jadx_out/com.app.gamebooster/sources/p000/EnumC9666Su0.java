package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Su0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC9666Su0 {

    /* renamed from: a */
    public static final EnumC9666Su0 f14221a;

    /* renamed from: b */
    public static final EnumC9666Su0 f14222b;

    /* renamed from: c */
    public static final EnumC9666Su0 f14223c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC9666Su0[] f14224d;

    static {
        EnumC9666Su0 enumC9666Su0 = new EnumC9666Su0("Yes", 0);
        f14221a = enumC9666Su0;
        EnumC9666Su0 enumC9666Su02 = new EnumC9666Su0("No", 1);
        f14222b = enumC9666Su02;
        EnumC9666Su0 enumC9666Su03 = new EnumC9666Su0("NotInitialized", 2);
        f14223c = enumC9666Su03;
        EnumC9666Su0[] enumC9666Su0Arr = {enumC9666Su0, enumC9666Su02, enumC9666Su03};
        f14224d = enumC9666Su0Arr;
        LV1.m4405s(enumC9666Su0Arr);
    }

    public static EnumC9666Su0 valueOf(String str) {
        return (EnumC9666Su0) Enum.valueOf(EnumC9666Su0.class, str);
    }

    public static EnumC9666Su0[] values() {
        return (EnumC9666Su0[]) f14224d.clone();
    }
}
