package p000;

import android.os.Build;
import com.adjust.sdk.Constants;
import java.util.Locale;

/* renamed from: zC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14171zC1 {
    /* renamed from: a */
    public static final void m36295a(C14171zC1 c14171zC1, C13155sz1 c13155sz1) {
        c14171zC1.getClass();
        if ((c13155sz1.getStagedInputType() & 12290) == 0 || (c13155sz1.getStagedInputType() & 128) == 0) {
            return;
        }
        m36297c(c13155sz1, 128, 16);
    }

    /* renamed from: b */
    public static final boolean m36296b(C14171zC1 c14171zC1) {
        c14171zC1.getClass();
        String str = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str, "MANUFACTURER");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        return Build.VERSION.SDK_INT == 29 && AbstractC13814x12.m35631y0(lowerCase, Constants.REFERRER_API_XIAOMI, false);
    }

    /* renamed from: c */
    public static void m36297c(C13155sz1 c13155sz1, int i, int i2) {
        c13155sz1.setStagedInputType(((~i) & c13155sz1.getStagedInputType()) | i2);
    }
}
