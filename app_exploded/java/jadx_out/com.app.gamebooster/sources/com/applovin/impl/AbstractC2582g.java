package com.applovin.impl;

import android.provider.Settings;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.C2513b;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;

/* renamed from: com.applovin.impl.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2582g {
    /* renamed from: a */
    public static void m12304a(AbstractC2770b abstractC2770b, AppLovinFullscreenActivity appLovinFullscreenActivity, C2782l c2782l) {
        String m12028b = AbstractC2552d.m12028b(appLovinFullscreenActivity);
        String m12024a = AbstractC2552d.m12024a(appLovinFullscreenActivity);
        String packageName = appLovinFullscreenActivity.getPackageName();
        boolean z = false;
        boolean z2 = StringUtils.isValidString(m12028b) && !m12028b.equals(packageName);
        if (StringUtils.isValidString(m12024a) && !m12024a.equals(packageName)) {
            z = true;
        }
        if (z2 || z) {
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) abstractC2770b);
            m12719a.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "activityTaskAffinityMismatch=" + z2 + ",baseActivityTaskAffinityMismatch=" + z);
            c2782l.m14617E().m12564a(C2595h2.f24265P0, "taskAffinityMismatch", m12719a);
        }
    }

    /* renamed from: a */
    public static void m12303a(C2513b c2513b, C2782l c2782l) {
        if (c2513b == null) {
            return;
        }
        boolean m14025a = AbstractC2746s.m14025a(c2513b);
        boolean canDrawOverlays = Settings.canDrawOverlays(c2513b.getContext());
        if (canDrawOverlays || m14025a) {
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) c2513b.getCurrentAd());
            m12719a.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "canDrawOverlays=" + canDrawOverlays + ",isViewOverlaid=" + m14025a);
            c2782l.m14617E().m12564a(C2595h2.f24265P0, "overlayViolation", m12719a);
        }
    }
}
