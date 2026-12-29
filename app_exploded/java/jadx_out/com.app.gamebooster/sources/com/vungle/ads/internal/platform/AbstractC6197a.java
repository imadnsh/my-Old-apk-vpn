package com.vungle.ads.internal.platform;

import android.content.Context;
import android.telephony.TelephonyManager;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.platform.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC6197a {
    /* renamed from: a */
    public static String m28195a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        Object systemService = context.getSystemService("phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        return networkOperatorName == null ? "" : networkOperatorName;
    }
}
