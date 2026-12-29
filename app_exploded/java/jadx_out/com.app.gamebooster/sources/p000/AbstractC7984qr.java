package p000;

import android.os.Build;
import androidx.media3.common.PlaybackException;
import java.util.Locale;

/* renamed from: qr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7984qr {

    /* renamed from: a */
    public static final /* synthetic */ int f55797a = 0;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            AbstractC1331U2.m7216c(30);
        }
        if (i >= 30) {
            AbstractC1331U2.m7216c(31);
        }
        if (i >= 30) {
            AbstractC1331U2.m7216c(33);
        }
        if (i >= 30) {
            AbstractC1331U2.m7216c(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        }
    }

    /* renamed from: a */
    public static final boolean m33693a(String str) {
        String str2 = Build.VERSION.CODENAME;
        AbstractC10379bz0.m10865q(str2, "buildCodename");
        if (!"REL".equals(str2)) {
            Locale locale = Locale.ROOT;
            String upperCase = str2.toUpperCase(locale);
            AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
            Integer num = upperCase.equals("BAKLAVA") ? r2 : null;
            String upperCase2 = str.toUpperCase(locale);
            AbstractC10379bz0.m10864p(upperCase2, "toUpperCase(...)");
            r2 = upperCase2.equals("BAKLAVA") ? 0 : null;
            if (num == null || r2 == null) {
                if (num == null && r2 == null) {
                    String upperCase3 = str2.toUpperCase(locale);
                    AbstractC10379bz0.m10864p(upperCase3, "toUpperCase(...)");
                    String upperCase4 = str.toUpperCase(locale);
                    AbstractC10379bz0.m10864p(upperCase4, "toUpperCase(...)");
                    if (upperCase3.compareTo(upperCase4) >= 0) {
                        return true;
                    }
                } else if (num != null) {
                    return true;
                }
            } else if (num.intValue() >= r2.intValue()) {
                return true;
            }
        }
        return false;
    }
}
