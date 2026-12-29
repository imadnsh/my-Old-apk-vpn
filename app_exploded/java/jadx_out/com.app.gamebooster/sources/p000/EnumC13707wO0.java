package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: wO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC13707wO0 {

    /* renamed from: b */
    public static final W81 f59708b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC13707wO0[] f59709c;

    /* renamed from: a */
    public final String f59710a;

    static {
        EnumC13707wO0[] enumC13707wO0Arr = {new EnumC13707wO0("TO_TOP_RIGHT", 0, "to top right"), new EnumC13707wO0("TO_BOTTOM_RIGHT", 1, "to bottom right"), new EnumC13707wO0("TO_TOP_LEFT", 2, "to top left"), new EnumC13707wO0("TO_BOTTOM_LEFT", 3, "to bottom left")};
        f59709c = enumC13707wO0Arr;
        LV1.m4405s(enumC13707wO0Arr);
        f59708b = new W81(27);
    }

    public EnumC13707wO0(String str, int i, String str2) {
        this.f59710a = str2;
    }

    public static EnumC13707wO0 valueOf(String str) {
        return (EnumC13707wO0) Enum.valueOf(EnumC13707wO0.class, str);
    }

    public static EnumC13707wO0[] values() {
        return (EnumC13707wO0[]) f59709c.clone();
    }
}
