package p000;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VH1 {

    /* renamed from: a */
    public static final VH1 f16183a = new VH1();

    /* renamed from: b */
    public static final LinkedHashMap f16184b = new LinkedHashMap();

    /* renamed from: a */
    public final int m7619a(Context context, String str, String str2) {
        if (str.length() == 0) {
            return -1;
        }
        Locale locale = Locale.ROOT;
        String m1732s0 = E12.m1732s0(AbstractC8432xM.m35723i(locale, "ROOT", str, locale, "toLowerCase(...)"), "-", "_");
        String m35212w = AbstractC8323vk.m35212w(str2, "/", m1732s0);
        synchronized (this) {
            LinkedHashMap linkedHashMap = f16184b;
            Integer num = (Integer) linkedHashMap.get(m35212w);
            if (num != null) {
                return num.intValue();
            }
            int identifier = context.getResources().getIdentifier(m1732s0, str2, context.getPackageName());
            linkedHashMap.put(m35212w, Integer.valueOf(identifier));
            return identifier;
        }
    }
}
