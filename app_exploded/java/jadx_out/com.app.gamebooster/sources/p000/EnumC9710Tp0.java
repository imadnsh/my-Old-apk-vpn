package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Tp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC9710Tp0 {

    /* renamed from: c */
    public static final /* synthetic */ EnumC9710Tp0[] f14999c;

    /* renamed from: d */
    public static final /* synthetic */ C13486v10 f15000d;

    /* renamed from: a */
    public final byte f15001a;

    /* renamed from: b */
    public final String f15002b;

    static {
        EnumC9710Tp0[] enumC9710Tp0Arr = {new EnumC9710Tp0("NETWORK_UNREACHABLE", 0, (byte) 0, "Destination Net Unreachable"), new EnumC9710Tp0("HOST_UNREACHABLE", 1, (byte) 1, "Destination Host Unreachable"), new EnumC9710Tp0("PROTOCOL_UNREACHABLE", 2, (byte) 2, "Destination Protocol Unreachable"), new EnumC9710Tp0("PORT_UNREACHABLE", 3, (byte) 3, "Destination Port Unreachable"), new EnumC9710Tp0("FRAGMENTATION_NEEDED", 4, (byte) 4, "Frag needed and DF set"), new EnumC9710Tp0("DEST_NET_UNKNOWN", 5, (byte) 6, "Destination network unknown"), new EnumC9710Tp0("DEST_HOST_UNKNOWN", 6, (byte) 7, "Destination host unknown"), new EnumC9710Tp0("SOURCE_HOST_ISOLATED", 7, (byte) 8, "Source host isolated"), new EnumC9710Tp0("DEST_NETWORK_ADMIN_PROHIBITED", 8, (byte) 9, "Destination network is administratively prohibited"), new EnumC9710Tp0("DEST_HOST_ADMIN_PROHIBITED", 9, (byte) 10, "Destination host is administratively prohibited"), new EnumC9710Tp0("NETWORK_UNREACHABLE_FOR_TOS", 10, (byte) 11, "Network is unreachable for Type Of Service"), new EnumC9710Tp0("HOST_UNREACHABLE_FOR_TOS", 11, (byte) 12, "Host is unreachable for Type Of Service"), new EnumC9710Tp0("COMM_ADMIN_PROHIBITED", 12, (byte) 13, "Communication administratively prohibited (administrative filtering prevents packet from being forwarded)"), new EnumC9710Tp0("HOST_PRECEDENCE_VIOLATION", 13, (byte) 14, "Host precedence violation (indicates the requested precedence is not permitted for the combination of host or network and port)"), new EnumC9710Tp0("PRECEDENCE_CUTOFF", 14, (byte) 15, "Precedence cutoff in effect (precedence of datagram is below the level set by the network administrators)")};
        f14999c = enumC9710Tp0Arr;
        f15000d = LV1.m4405s(enumC9710Tp0Arr);
    }

    public EnumC9710Tp0(String str, int i, byte b, String str2) {
        this.f15001a = b;
        this.f15002b = str2;
    }

    public static EnumC9710Tp0 valueOf(String str) {
        return (EnumC9710Tp0) Enum.valueOf(EnumC9710Tp0.class, str);
    }

    public static EnumC9710Tp0[] values() {
        return (EnumC9710Tp0[]) f14999c.clone();
    }
}
