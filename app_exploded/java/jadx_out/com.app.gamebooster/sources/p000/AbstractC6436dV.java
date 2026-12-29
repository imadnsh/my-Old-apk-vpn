package p000;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: dV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6436dV {

    /* renamed from: a */
    public static final Pattern f43397a = Pattern.compile("^(?:0|[1-9]\\d{0,2})(?:\\.(?:0|[1-9]\\d{0,2})){3}$");

    /* renamed from: b */
    public static final Pattern f43398b = Pattern.compile("^[0-9a-fA-F:]+$");

    /* renamed from: a */
    public static String m28822a(String str) {
        if (str != null && !str.isEmpty() && str.equals(str.trim()) && !str.contains("%")) {
            try {
                if (f43397a.matcher(str).matches()) {
                    for (String str2 : str.split("\\.", -1)) {
                        if (Integer.parseInt(str2) > 255) {
                            return null;
                        }
                    }
                    return str;
                }
                if (str.contains(":") && f43398b.matcher(str).matches()) {
                    InetAddress byName = InetAddress.getByName(str);
                    if (byName instanceof Inet6Address) {
                        return byName.getHostAddress().toLowerCase(Locale.ROOT);
                    }
                    return null;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
