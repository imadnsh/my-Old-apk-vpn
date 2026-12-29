package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: lq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11983lq0 {

    /* renamed from: c */
    public static final /* synthetic */ EnumC11983lq0[] f51865c;

    /* renamed from: d */
    public static final /* synthetic */ C13486v10 f51866d;

    /* renamed from: a */
    public final byte f51867a;

    /* renamed from: b */
    public final String f51868b;

    static {
        EnumC11983lq0[] enumC11983lq0Arr = {new EnumC11983lq0("HOP_LIMIT_EXCEEDED_IN_TRANSIT", 0, (byte) 0, "Time exceeded: Hop limit"), new EnumC11983lq0("FRAGMENT_REASSEMBLY_TIME_EXCEEDED", 1, (byte) 1, "Time exceeded: Defragmentation failure")};
        f51865c = enumC11983lq0Arr;
        f51866d = LV1.m4405s(enumC11983lq0Arr);
    }

    public EnumC11983lq0(String str, int i, byte b, String str2) {
        this.f51867a = b;
        this.f51868b = str2;
    }

    public static EnumC11983lq0 valueOf(String str) {
        return (EnumC11983lq0) Enum.valueOf(EnumC11983lq0.class, str);
    }

    public static EnumC11983lq0[] values() {
        return (EnumC11983lq0[]) f51865c.clone();
    }
}
