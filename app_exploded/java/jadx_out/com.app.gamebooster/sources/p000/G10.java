package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class G10 {

    /* renamed from: a */
    public static final /* synthetic */ G10[] f4731a;

    static {
        G10[] g10Arr = {new G10("ERROR_CLASS", 0), new G10("ERROR_FUNCTION", 1), new G10("ERROR_SCOPE", 2), new G10("ERROR_MODULE", 3), new G10("ERROR_PROPERTY", 4), new G10("ERROR_TYPE", 5), new G10("PARENT_OF_ERROR_SCOPE", 6)};
        f4731a = g10Arr;
        LV1.m4405s(g10Arr);
    }

    public static G10 valueOf(String str) {
        return (G10) Enum.valueOf(G10.class, str);
    }

    public static G10[] values() {
        return (G10[]) f4731a.clone();
    }
}
