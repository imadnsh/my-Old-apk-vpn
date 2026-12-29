package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC1955bU {

    /* renamed from: a */
    public static final EnumC1955bU f21808a;

    /* renamed from: b */
    public static final EnumC1955bU f21809b;

    /* renamed from: c */
    public static final EnumC1955bU f21810c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC1955bU[] f21811d;

    static {
        EnumC1955bU enumC1955bU = new EnumC1955bU("Vertical", 0);
        f21808a = enumC1955bU;
        EnumC1955bU enumC1955bU2 = new EnumC1955bU("Horizontal", 1);
        f21809b = enumC1955bU2;
        EnumC1955bU enumC1955bU3 = new EnumC1955bU("Both", 2);
        f21810c = enumC1955bU3;
        EnumC1955bU[] enumC1955bUArr = {enumC1955bU, enumC1955bU2, enumC1955bU3};
        f21811d = enumC1955bUArr;
        LV1.m4405s(enumC1955bUArr);
    }

    public static EnumC1955bU valueOf(String str) {
        return (EnumC1955bU) Enum.valueOf(EnumC1955bU.class, str);
    }

    public static EnumC1955bU[] values() {
        return (EnumC1955bU[]) f21811d.clone();
    }
}
