package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11657jq0 {

    /* renamed from: c */
    public static final /* synthetic */ EnumC11657jq0[] f50388c;

    /* renamed from: d */
    public static final /* synthetic */ C13486v10 f50389d;

    /* renamed from: a */
    public final byte f50390a;

    /* renamed from: b */
    public final String f50391b;

    static {
        EnumC11657jq0[] enumC11657jq0Arr = {new EnumC11657jq0("ERRONEOUS_HEADER_FIELD", 0, (byte) 0, "Wrong header field"), new EnumC11657jq0("UNRECOGNIZED_NEXT_HEADER", 1, (byte) 1, "Unknown header"), new EnumC11657jq0("UNRECOGNIZED_IPV6_OPTION", 2, (byte) 2, "Unknown option")};
        f50388c = enumC11657jq0Arr;
        f50389d = LV1.m4405s(enumC11657jq0Arr);
    }

    public EnumC11657jq0(String str, int i, byte b, String str2) {
        this.f50390a = b;
        this.f50391b = str2;
    }

    public static EnumC11657jq0 valueOf(String str) {
        return (EnumC11657jq0) Enum.valueOf(EnumC11657jq0.class, str);
    }

    public static EnumC11657jq0[] values() {
        return (EnumC11657jq0[]) f50388c.clone();
    }
}
