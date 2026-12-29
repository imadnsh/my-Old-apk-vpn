package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC14123yw1 {

    /* renamed from: a */
    public static final EnumC14123yw1 f61508a;

    /* renamed from: b */
    public static final EnumC14123yw1 f61509b;

    /* renamed from: c */
    public static final EnumC14123yw1 f61510c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC14123yw1[] f61511d;

    static {
        EnumC14123yw1 enumC14123yw1 = new EnumC14123yw1("UNDECIDED", 0);
        f61508a = enumC14123yw1;
        EnumC14123yw1 enumC14123yw12 = new EnumC14123yw1("SHOULD_OVERRIDE", 1);
        f61509b = enumC14123yw12;
        EnumC14123yw1 enumC14123yw13 = new EnumC14123yw1("DO_NOT_OVERRIDE", 2);
        f61510c = enumC14123yw13;
        f61511d = new EnumC14123yw1[]{enumC14123yw1, enumC14123yw12, enumC14123yw13};
    }

    public static EnumC14123yw1 valueOf(String str) {
        return (EnumC14123yw1) Enum.valueOf(EnumC14123yw1.class, str);
    }

    public static EnumC14123yw1[] values() {
        return (EnumC14123yw1[]) f61511d.clone();
    }
}
