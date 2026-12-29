package p000;

import android.content.Context;
import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RH1 {

    /* renamed from: a */
    public static final RH1 f13019a = new RH1();

    /* renamed from: b */
    public static final HashMap f13020b = new HashMap();

    /* renamed from: a */
    public static final int m6321a(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        String m1732s0 = E12.m1732s0(lowerCase, "-", "_");
        try {
            return Integer.parseInt(m1732s0);
        } catch (NumberFormatException unused) {
            synchronized (f13019a) {
                try {
                    HashMap hashMap = f13020b;
                    Integer num = (Integer) hashMap.get(m1732s0);
                    if (num != null) {
                        return num.intValue();
                    }
                    int identifier = context.getResources().getIdentifier(m1732s0, "drawable", context.getPackageName());
                    hashMap.put(m1732s0, Integer.valueOf(identifier));
                    return identifier;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: b */
    public static final Uri m6322b(Context context, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        int m6321a = m6321a(context, str);
        if (m6321a > 0) {
            Uri build = new Uri.Builder().scheme("res").path(String.valueOf(m6321a)).build();
            AbstractC10379bz0.m10862n(build);
            return build;
        }
        Uri uri = Uri.EMPTY;
        AbstractC10379bz0.m10862n(uri);
        return uri;
    }
}
