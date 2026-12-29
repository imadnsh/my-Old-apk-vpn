package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Xy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC9945Xy1 {

    /* renamed from: b */
    public static final EnumC9945Xy1 f18155b;

    /* renamed from: c */
    public static final EnumC9945Xy1 f18156c;

    /* renamed from: d */
    public static final EnumC9945Xy1 f18157d;

    /* renamed from: e */
    public static final EnumC9945Xy1 f18158e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC9945Xy1[] f18159f;

    /* renamed from: g */
    public static final /* synthetic */ C13486v10 f18160g;

    /* renamed from: a */
    public final int f18161a;

    static {
        EnumC9945Xy1 enumC9945Xy1 = new EnumC9945Xy1("PERF_MARKERS", 0, 0);
        EnumC9945Xy1 enumC9945Xy12 = new EnumC9945Xy1("DISPATCH_UI", 1, 1);
        f18155b = enumC9945Xy12;
        EnumC9945Xy1 enumC9945Xy13 = new EnumC9945Xy1("NATIVE_ANIMATED_MODULE", 2, 2);
        f18156c = enumC9945Xy13;
        EnumC9945Xy1 enumC9945Xy14 = new EnumC9945Xy1("TIMERS_EVENTS", 3, 3);
        f18157d = enumC9945Xy14;
        EnumC9945Xy1 enumC9945Xy15 = new EnumC9945Xy1("IDLE_EVENT", 4, 4);
        f18158e = enumC9945Xy15;
        EnumC9945Xy1[] enumC9945Xy1Arr = {enumC9945Xy1, enumC9945Xy12, enumC9945Xy13, enumC9945Xy14, enumC9945Xy15};
        f18159f = enumC9945Xy1Arr;
        f18160g = LV1.m4405s(enumC9945Xy1Arr);
    }

    public EnumC9945Xy1(String str, int i, int i2) {
        this.f18161a = i2;
    }

    public static EnumC9945Xy1 valueOf(String str) {
        return (EnumC9945Xy1) Enum.valueOf(EnumC9945Xy1.class, str);
    }

    public static EnumC9945Xy1[] values() {
        return (EnumC9945Xy1[]) f18159f.clone();
    }
}
