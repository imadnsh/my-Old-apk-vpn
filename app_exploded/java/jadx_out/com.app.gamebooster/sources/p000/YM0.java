package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YM0 {

    /* renamed from: a */
    public static final /* synthetic */ YM0[] f18507a;

    static {
        YM0[] ym0Arr = {new YM0("WARNING", 0), new YM0("ERROR", 1)};
        f18507a = ym0Arr;
        LV1.m4405s(ym0Arr);
    }

    public static YM0 valueOf(String str) {
        return (YM0) Enum.valueOf(YM0.class, str);
    }

    public static YM0[] values() {
        return (YM0[]) f18507a.clone();
    }
}
