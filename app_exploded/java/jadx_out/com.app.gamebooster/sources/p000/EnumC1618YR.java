package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: YR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1618YR {

    /* renamed from: a */
    public static final EnumC1618YR f18569a;

    /* renamed from: b */
    public static final EnumC1618YR f18570b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC1618YR[] f18571c;

    static {
        EnumC1618YR enumC1618YR = new EnumC1618YR("STABLE", 0);
        f18569a = enumC1618YR;
        EnumC1618YR enumC1618YR2 = new EnumC1618YR("UNSTABLE", 1);
        f18570b = enumC1618YR2;
        EnumC1618YR[] enumC1618YRArr = {enumC1618YR, enumC1618YR2};
        f18571c = enumC1618YRArr;
        LV1.m4405s(enumC1618YRArr);
    }

    public static EnumC1618YR valueOf(String str) {
        return (EnumC1618YR) Enum.valueOf(EnumC1618YR.class, str);
    }

    public static EnumC1618YR[] values() {
        return (EnumC1618YR[]) f18571c.clone();
    }
}
