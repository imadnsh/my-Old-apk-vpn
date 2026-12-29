package p000;

import android.os.Build;
import java.util.Locale;

/* renamed from: tr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13294tr1 {

    /* renamed from: a */
    public static final C13131sr1 f58027a;

    static {
        C13131sr1 c13131sr1;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("robolectric")) {
                c13131sr1 = new C13131sr1();
                f58027a = c13131sr1;
            }
        }
        c13131sr1 = null;
        f58027a = c13131sr1;
    }
}
