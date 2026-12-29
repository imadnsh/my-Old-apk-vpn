package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P82 {

    /* renamed from: a */
    public static final P82 f11362a;

    /* renamed from: b */
    public static final P82 f11363b;

    /* renamed from: c */
    public static final P82 f11364c;

    /* renamed from: d */
    public static final P82 f11365d;

    /* renamed from: e */
    public static final /* synthetic */ P82[] f11366e;

    static {
        P82 p82 = new P82("StartInput", 0);
        f11362a = p82;
        P82 p822 = new P82("StopInput", 1);
        f11363b = p822;
        P82 p823 = new P82("ShowKeyboard", 2);
        f11364c = p823;
        P82 p824 = new P82("HideKeyboard", 3);
        f11365d = p824;
        P82[] p82Arr = {p82, p822, p823, p824};
        f11366e = p82Arr;
        LV1.m4405s(p82Arr);
    }

    public static P82 valueOf(String str) {
        return (P82) Enum.valueOf(P82.class, str);
    }

    public static P82[] values() {
        return (P82[]) f11366e.clone();
    }
}
