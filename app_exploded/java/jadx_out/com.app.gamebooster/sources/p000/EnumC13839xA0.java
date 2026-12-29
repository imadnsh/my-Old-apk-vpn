package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC13839xA0 {

    /* renamed from: b */
    public static final /* synthetic */ EnumC13839xA0[] f60197b;

    /* renamed from: a */
    public final int f60198a;

    static {
        EnumC13839xA0[] enumC13839xA0Arr = {new EnumC13839xA0("Configurable", 0, 1), new EnumC13839xA0("Enumerable", 1, 2), new EnumC13839xA0("Writable", 2, 4)};
        f60197b = enumC13839xA0Arr;
        LV1.m4405s(enumC13839xA0Arr);
    }

    public EnumC13839xA0(String str, int i, int i2) {
        this.f60198a = i2;
    }

    public static EnumC13839xA0 valueOf(String str) {
        return (EnumC13839xA0) Enum.valueOf(EnumC13839xA0.class, str);
    }

    public static EnumC13839xA0[] values() {
        return (EnumC13839xA0[]) f60197b.clone();
    }
}
