package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: oR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7805oR {

    /* renamed from: a */
    public static final EnumC7805oR f53990a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC7805oR[] f53991b;

    static {
        EnumC7805oR enumC7805oR = new EnumC7805oR("WARNING", 0);
        EnumC7805oR enumC7805oR2 = new EnumC7805oR("ERROR", 1);
        f53990a = enumC7805oR2;
        EnumC7805oR[] enumC7805oRArr = {enumC7805oR, enumC7805oR2, new EnumC7805oR("HIDDEN", 2)};
        f53991b = enumC7805oRArr;
        LV1.m4405s(enumC7805oRArr);
    }

    public static EnumC7805oR valueOf(String str) {
        return (EnumC7805oR) Enum.valueOf(EnumC7805oR.class, str);
    }

    public static EnumC7805oR[] values() {
        return (EnumC7805oR[]) f53991b.clone();
    }
}
