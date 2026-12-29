package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PM1 {

    /* renamed from: a */
    public static final PM1 f11523a;

    /* renamed from: b */
    public static final PM1 f11524b;

    /* renamed from: c */
    public static final PM1 f11525c;

    /* renamed from: d */
    public static final PM1 f11526d;

    /* renamed from: e */
    public static final /* synthetic */ PM1[] f11527e;

    static {
        PM1 pm1 = new PM1("DID_APPEAR", 0);
        f11523a = pm1;
        PM1 pm12 = new PM1("WILL_APPEAR", 1);
        f11524b = pm12;
        PM1 pm13 = new PM1("DID_DISAPPEAR", 2);
        f11525c = pm13;
        PM1 pm14 = new PM1("WILL_DISAPPEAR", 3);
        f11526d = pm14;
        PM1[] pm1Arr = {pm1, pm12, pm13, pm14};
        f11527e = pm1Arr;
        LV1.m4405s(pm1Arr);
    }

    public static PM1 valueOf(String str) {
        return (PM1) Enum.valueOf(PM1.class, str);
    }

    public static PM1[] values() {
        return (PM1[]) f11527e.clone();
    }
}
