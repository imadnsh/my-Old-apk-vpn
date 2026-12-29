package p000;

import android.content.Intent;
import android.net.Uri;
import com.ironsource.C5126m4;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Ls2 {
    /* renamed from: a */
    public static C12169mx2 m4563a(String str) {
        String str2;
        if (str == null || str.length() == 0) {
            return null;
        }
        String[] split = str.split(IOUtils.LINE_SEPARATOR_UNIX);
        String[] split2 = split[0].split(" ");
        int i = 3;
        if (split2.length < 3) {
            return null;
        }
        try {
            String str3 = split2[1];
            Locale locale = Locale.US;
            int parseInt = Integer.parseInt(str3.toUpperCase(locale));
            String upperCase = split2[2].toUpperCase(locale);
            if (parseInt == 100) {
                i = 1;
            } else if (parseInt == 180) {
                i = 2;
            } else if (parseInt != 200) {
                i = 0;
            }
            if (upperCase == null || i == 0) {
                return null;
            }
            if (i == 1) {
                str2 = "TRYING";
            } else if (i == 2) {
                str2 = "RINGING";
            } else {
                if (i != 3) {
                    throw null;
                }
                str2 = "OK";
            }
            if (!upperCase.equals(str2)) {
                return null;
            }
            C12169mx2 c12169mx2 = new C12169mx2(i, 1);
            if (split.length > 1) {
                for (int i2 = 1; i2 < split.length; i2++) {
                    int indexOf = split[i2].indexOf(":");
                    if (indexOf > 0) {
                        try {
                            ((HashMap) c12169mx2.f1b).put(split[i2].substring(0, indexOf).toUpperCase(Locale.US), split[i2].substring(indexOf + 1).trim());
                        } catch (Exception e) {
                            EDebug.m27040l(e);
                        }
                    }
                }
            }
            return c12169mx2;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static KZ1 m4564b(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        return new KZ1(intent, AbstractC1609YI.m8543y((AbstractC1140R3[]) Arrays.copyOf(new AbstractC1140R3[0], 0)));
    }

    /* renamed from: c */
    public static String m4565c(String str, String str2, String str3) {
        return str + (AbstractC13814x12.m35631y0(str, "?", false) ? C5126m4.j.f36035c : "?") + "source=widget&widget_type=" + str2 + (str3 != null ? "&state=".concat(str3) : "");
    }
}
