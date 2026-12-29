package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ni */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC0916Ni {

    /* renamed from: a */
    public static final EnumC0916Ni f10390a;

    /* renamed from: b */
    public static final EnumC0916Ni f10391b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC0916Ni[] f10392c;

    static {
        EnumC0916Ni enumC0916Ni = new EnumC0916Ni("AUTOMATIC", 0);
        f10390a = enumC0916Ni;
        EnumC0916Ni enumC0916Ni2 = new EnumC0916Ni("ENABLED", 1);
        f10391b = enumC0916Ni2;
        f10392c = new EnumC0916Ni[]{enumC0916Ni, enumC0916Ni2, new EnumC0916Ni("DISABLED", 2)};
    }

    public static EnumC0916Ni valueOf(String str) {
        return (EnumC0916Ni) Enum.valueOf(EnumC0916Ni.class, str);
    }

    public static EnumC0916Ni[] values() {
        return (EnumC0916Ni[]) f10392c.clone();
    }
}
