package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class B20 {

    /* renamed from: b */
    public static final B20 f771b;

    /* renamed from: c */
    public static final B20 f772c;

    /* renamed from: d */
    public static final /* synthetic */ B20[] f773d;

    /* renamed from: e */
    public static final /* synthetic */ C13486v10 f774e;

    /* renamed from: a */
    public final String f775a;

    static {
        B20 b20 = new B20("StartObserving", 0, "startObserving");
        f771b = b20;
        B20 b202 = new B20("StopObserving", 1, "stopObserving");
        f772c = b202;
        B20[] b20Arr = {b20, b202};
        f773d = b20Arr;
        f774e = LV1.m4405s(b20Arr);
    }

    public B20(String str, int i, String str2) {
        this.f775a = str2;
    }

    public static B20 valueOf(String str) {
        return (B20) Enum.valueOf(B20.class, str);
    }

    public static B20[] values() {
        return (B20[]) f773d.clone();
    }
}
