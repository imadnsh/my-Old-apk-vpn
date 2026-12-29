package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OC0 {

    /* renamed from: a */
    public static final /* synthetic */ OC0[] f10725a;

    static {
        OC0[] oc0Arr = {new OC0("FROM_DEPENDENCIES", 0), new OC0("FROM_CLASS_LOADER", 1), new OC0("FALLBACK", 2)};
        f10725a = oc0Arr;
        LV1.m4405s(oc0Arr);
    }

    public static OC0 valueOf(String str) {
        return (OC0) Enum.valueOf(OC0.class, str);
    }

    public static OC0[] values() {
        return (OC0[]) f10725a.clone();
    }
}
