package p000;

import android.content.res.Configuration;
import android.os.LocaleList;

/* renamed from: ff */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6578ff {
    /* renamed from: a */
    public static void m29501a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    /* renamed from: b */
    public static LQ0 m29502b(Configuration configuration) {
        return LQ0.m4340a(configuration.getLocales().toLanguageTags());
    }

    /* renamed from: c */
    public static void m29503c(LQ0 lq0) {
        LocaleList.setDefault(LocaleList.forLanguageTags(lq0.f8684a.f9321a.toLanguageTags()));
    }

    /* renamed from: d */
    public static void m29504d(Configuration configuration, LQ0 lq0) {
        configuration.setLocales(LocaleList.forLanguageTags(lq0.f8684a.f9321a.toLanguageTags()));
    }
}
