package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EM1 {

    /* renamed from: a */
    public static final EM1 f3313a;

    /* renamed from: b */
    public static final EM1 f3314b;

    /* renamed from: c */
    public static final /* synthetic */ EM1[] f3315c;

    static {
        EM1 em1 = new EM1("ENTER", 0);
        f3313a = em1;
        EM1 em12 = new EM1("EXIT", 1);
        f3314b = em12;
        EM1[] em1Arr = {em1, em12};
        f3315c = em1Arr;
        LV1.m4405s(em1Arr);
    }

    public static EM1 valueOf(String str) {
        return (EM1) Enum.valueOf(EM1.class, str);
    }

    public static EM1[] values() {
        return (EM1[]) f3315c.clone();
    }
}
