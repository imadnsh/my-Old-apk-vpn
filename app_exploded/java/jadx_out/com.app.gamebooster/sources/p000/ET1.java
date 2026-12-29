package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ET1 {

    /* renamed from: a */
    public static final ET1 f3413a;

    /* renamed from: b */
    public static final ET1 f3414b;

    /* renamed from: c */
    public static final ET1 f3415c;

    /* renamed from: d */
    public static final /* synthetic */ ET1[] f3416d;

    static {
        ET1 et1 = new ET1("START", 0);
        f3413a = et1;
        ET1 et12 = new ET1("STOP", 1);
        f3414b = et12;
        ET1 et13 = new ET1("STOP_AND_RESET_REPLAY_CACHE", 2);
        f3415c = et13;
        ET1[] et1Arr = {et1, et12, et13};
        f3416d = et1Arr;
        LV1.m4405s(et1Arr);
    }

    public static ET1 valueOf(String str) {
        return (ET1) Enum.valueOf(ET1.class, str);
    }

    public static ET1[] values() {
        return (ET1[]) f3416d.clone();
    }
}
