package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GH0 {

    /* renamed from: a */
    public static final /* synthetic */ GH0[] f4869a;

    static {
        GH0[] gh0Arr = {new GH0("AT_MOST_ONCE", 0), new GH0("EXACTLY_ONCE", 1), new GH0("AT_LEAST_ONCE", 2)};
        f4869a = gh0Arr;
        LV1.m4405s(gh0Arr);
    }

    public static GH0 valueOf(String str) {
        return (GH0) Enum.valueOf(GH0.class, str);
    }

    public static GH0[] values() {
        return (GH0[]) f4869a.clone();
    }
}
