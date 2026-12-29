package p000;

import android.content.Intent;
import androidx.browser.customtabs.CustomTabsIntent;
import java.util.Locale;

/* renamed from: KI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0687KI {
    /* renamed from: a */
    public static Locale m4096a(Intent intent) {
        String stringExtra = intent.getStringExtra(CustomTabsIntent.EXTRA_TRANSLATE_LANGUAGE_TAG);
        if (stringExtra != null) {
            return Locale.forLanguageTag(stringExtra);
        }
        return null;
    }

    /* renamed from: b */
    public static void m4097b(Intent intent, Locale locale) {
        intent.putExtra(CustomTabsIntent.EXTRA_TRANSLATE_LANGUAGE_TAG, locale.toLanguageTag());
    }
}
