package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ノ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4691 {

    /* renamed from: ﺙ */
    public static final EnumSet f33782 = EnumSet.of(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, ISAdQualityInitError.AD_NETWORK_VERSION_NOT_SUPPORTED_YET, ISAdQualityInitError.AD_NETWORK_SDK_REQUIRES_NEWER_AD_QUALITY_SDK, ISAdQualityInitError.NO_NETWORK_CONNECTION, ISAdQualityInitError.CONFIG_LOAD_TIMEOUT, ISAdQualityInitError.EXCEPTION_ON_INIT);

    /* renamed from: ﾇ */
    public final C4225 f33787;

    /* renamed from: ﾒ */
    public final CopyOnWriteArraySet f33788 = new CopyOnWriteArraySet();

    /* renamed from: ｋ */
    public long f33786 = 0;

    /* renamed from: ﻛ */
    public final AtomicBoolean f33785 = new AtomicBoolean(false);

    /* renamed from: ﻐ */
    public volatile boolean f33784 = false;

    /* renamed from: ﻏ */
    public volatile boolean f33783 = false;

    public C4691(C4225 c4225) {
        this.f33787 = c4225;
    }

    /* renamed from: ﾒ */
    public final void m20975(Set set, ISAdQualityInitError iSAdQualityInitError, String str) {
        long j;
        if (set == null) {
            return;
        }
        if (set == this.f33788 && this.f33784 && f33782.contains(iSAdQualityInitError)) {
            String decrypt = StringFog.decrypt("4pfYbH3GpXbclchaePevY++fy1J3ww==\n", "g/OpMxSozAI=\n");
            String name = iSAdQualityInitError.name();
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            try {
                jsonObjectInit.put(StringFog.decrypt("uLJVN8w=\n", "3cA4RKuT/og=\n"), name);
                String decrypt2 = StringFog.decrypt("rFAZ\n", "xTRt5T49J5M=\n");
                synchronized (this) {
                    j = this.f33786;
                }
                if (j > 0) {
                    String str2 = AbstractC3929.f31263;
                    jsonObjectInit.put(decrypt2, SystemClock.elapsedRealtime() - j);
                }
            } catch (JSONException unused) {
            }
            if (this.f33785.compareAndSet(false, true)) {
                AbstractC3865n.m20536(new C4705(this, decrypt, jsonObjectInit));
            }
        }
        AbstractC3865n.m20532(new C4706(set, iSAdQualityInitError, str));
    }
}
