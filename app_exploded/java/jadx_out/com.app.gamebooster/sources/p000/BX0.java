package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BX0 {

    /* renamed from: a */
    public static final BX0 f1126a;

    /* renamed from: b */
    public static final BX0 f1127b;

    /* renamed from: c */
    public static final /* synthetic */ BX0[] f1128c;

    static {
        BX0 bx0 = new BX0("Min", 0);
        f1126a = bx0;
        BX0 bx02 = new BX0("Max", 1);
        f1127b = bx02;
        BX0[] bx0Arr = {bx0, bx02};
        f1128c = bx0Arr;
        LV1.m4405s(bx0Arr);
    }

    public static BX0 valueOf(String str) {
        return (BX0) Enum.valueOf(BX0.class, str);
    }

    public static BX0[] values() {
        return (BX0[]) f1128c.clone();
    }
}
