package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Px */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1065Px {

    /* renamed from: a */
    public static final EnumC1065Px f12060a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC1065Px[] f12061b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC1065Px EF0;

    static {
        EnumC1065Px enumC1065Px = new EnumC1065Px("UNKNOWN", 0);
        EnumC1065Px enumC1065Px2 = new EnumC1065Px("ANDROID_FIREBASE", 1);
        f12060a = enumC1065Px2;
        f12061b = new EnumC1065Px[]{enumC1065Px, enumC1065Px2};
    }

    public static EnumC1065Px valueOf(String str) {
        return (EnumC1065Px) Enum.valueOf(EnumC1065Px.class, str);
    }

    public static EnumC1065Px[] values() {
        return (EnumC1065Px[]) f12061b.clone();
    }
}
