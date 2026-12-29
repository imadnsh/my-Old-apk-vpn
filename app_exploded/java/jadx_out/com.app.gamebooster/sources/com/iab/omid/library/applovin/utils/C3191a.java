package com.iab.omid.library.applovin.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.applovin.adsession.DeviceCategory;

/* renamed from: com.iab.omid.library.applovin.utils.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3191a {

    /* renamed from: a */
    private static UiModeManager f27715a;

    /* renamed from: a */
    public static DeviceCategory m17036a() {
        UiModeManager uiModeManager = f27715a;
        if (uiModeManager == null) {
            return DeviceCategory.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    /* renamed from: a */
    public static void m17037a(Context context) {
        if (context != null) {
            f27715a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
