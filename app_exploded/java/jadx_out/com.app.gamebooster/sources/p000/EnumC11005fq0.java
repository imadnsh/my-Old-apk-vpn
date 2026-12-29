package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC11005fq0 {

    /* renamed from: c */
    public static final /* synthetic */ EnumC11005fq0[] f45225c;

    /* renamed from: d */
    public static final /* synthetic */ C13486v10 f45226d;

    /* renamed from: a */
    public final byte f45227a;

    /* renamed from: b */
    public final String f45228b;

    static {
        EnumC11005fq0[] enumC11005fq0Arr = {new EnumC11005fq0("NO_ROUTE_TO_DESTINATION", 0, (byte) 0, "No route to destination"), new EnumC11005fq0("COMMUNICATION_PROHIBITED", 1, (byte) 1, "Administratively prohibited"), new EnumC11005fq0("BEYOND_ADDRESS_SCOPE", 2, (byte) 2, "Beyond scope of source address"), new EnumC11005fq0("ADDRESS_UNREACHABLE", 3, (byte) 3, "Address unreachable"), new EnumC11005fq0("PORT_UNREACHABLE", 4, (byte) 4, "Port unreachable"), new EnumC11005fq0("SOURCE_ADDRESS_FAILED_INGRESS_POLICY", 5, (byte) 5, "Source address failed ingress policy"), new EnumC11005fq0("ROUTE_TO_DESTINATION_REJECTED", 6, (byte) 6, "Route to destination rejected"), new EnumC11005fq0("SOURCE_ROUTING_HEADER_ERROR", 7, (byte) 7, "Routing header error")};
        f45225c = enumC11005fq0Arr;
        f45226d = LV1.m4405s(enumC11005fq0Arr);
    }

    public EnumC11005fq0(String str, int i, byte b, String str2) {
        this.f45227a = b;
        this.f45228b = str2;
    }

    public static EnumC11005fq0 valueOf(String str) {
        return (EnumC11005fq0) Enum.valueOf(EnumC11005fq0.class, str);
    }

    public static EnumC11005fq0[] values() {
        return (EnumC11005fq0[]) f45225c.clone();
    }
}
