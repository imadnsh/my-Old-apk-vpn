package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U10 {

    /* renamed from: b */
    public static final U10 f15142b;

    /* renamed from: c */
    public static final U10 f15143c;

    /* renamed from: d */
    public static final /* synthetic */ U10[] f15144d;

    /* renamed from: a */
    public final String f15145a;

    static {
        U10 u10 = new U10("JS", 0, "JS");
        f15142b = u10;
        U10 u102 = new U10("NATIVE", 1, "Native");
        f15143c = u102;
        U10[] u10Arr = {u10, u102};
        f15144d = u10Arr;
        LV1.m4405s(u10Arr);
    }

    public U10(String str, int i, String str2) {
        this.f15145a = str2;
    }

    public static U10 valueOf(String str) {
        return (U10) Enum.valueOf(U10.class, str);
    }

    public static U10[] values() {
        return (U10[]) f15144d.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f15145a;
    }
}
