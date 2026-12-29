package com.adjust.sdk.sig;

import android.util.Log;
import com.adjust.sdk.AdjustConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import p000.AbstractC8323vk;

/* renamed from: com.adjust.sdk.sig.x1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2475x1 {

    /* renamed from: a */
    public final SimpleDateFormat f23060a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);

    /* renamed from: b */
    public final boolean f23061b;

    public C2475x1(Map map) {
        this.f23061b = AdjustConfig.ENVIRONMENT_SANDBOX.equals(map.get("environment"));
    }

    /* renamed from: a */
    public final void m11435a(String str) {
        if (this.f23061b) {
            StringBuilder m35205p = AbstractC8323vk.m35205p(str);
            m35205p.append(this.f23060a.format(new Date(System.currentTimeMillis())));
            Log.v("SignerInstance", m35205p.toString());
        }
    }
}
