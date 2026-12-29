package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class KO1 {

    /* renamed from: a */
    public static final KO1 f7891a;

    /* renamed from: b */
    public static final KO1 f7892b;

    /* renamed from: c */
    public static final /* synthetic */ KO1[] f7893c;

    static {
        KO1 ko1 = new KO1("Inherit", 0);
        f7891a = ko1;
        KO1 ko12 = new KO1("SecureOn", 1);
        f7892b = ko12;
        KO1[] ko1Arr = {ko1, ko12, new KO1("SecureOff", 2)};
        f7893c = ko1Arr;
        LV1.m4405s(ko1Arr);
    }

    public static KO1 valueOf(String str) {
        return (KO1) Enum.valueOf(KO1.class, str);
    }

    public static KO1[] values() {
        return (KO1[]) f7893c.clone();
    }
}
