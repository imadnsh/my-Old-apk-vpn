package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z31 {

    /* renamed from: a */
    public static final Z31 f18970a;

    /* renamed from: b */
    public static final Z31 f18971b;

    /* renamed from: c */
    public static final Z31 f18972c;

    /* renamed from: d */
    public static final /* synthetic */ Z31[] f18973d;

    static {
        Z31 z31 = new Z31("Default", 0);
        f18970a = z31;
        Z31 z312 = new Z31("UserInput", 1);
        f18971b = z312;
        Z31 z313 = new Z31("PreventUserInput", 2);
        f18972c = z313;
        Z31[] z31Arr = {z31, z312, z313};
        f18973d = z31Arr;
        LV1.m4405s(z31Arr);
    }

    public static Z31 valueOf(String str) {
        return (Z31) Enum.valueOf(Z31.class, str);
    }

    public static Z31[] values() {
        return (Z31[]) f18973d.clone();
    }
}
