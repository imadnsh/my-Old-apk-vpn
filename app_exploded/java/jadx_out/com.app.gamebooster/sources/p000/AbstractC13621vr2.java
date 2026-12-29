package p000;

import android.os.Build;
import android.webkit.WebSettings;
import io.sentry.android.core.AbstractC6925S;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* renamed from: vr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13621vr2 {
    /* renamed from: a */
    public static CY1 m35225a(WebSettings webSettings) {
        try {
            return new CY1((WebSettingsBoundaryInterface) LV1.m4389k(WebSettingsBoundaryInterface.class, ((WebkitToCompatConverterBoundaryInterface) Sr2.f14171a.f46919a).convertSettings(webSettings)));
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e;
            }
            AbstractC6925S.m30752i("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
            return new C13784wr2(null);
        }
    }
}
