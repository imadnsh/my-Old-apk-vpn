package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.לּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4730 {

    /* renamed from: ﭖ */
    public static final String f34020 = StringFog.decrypt("vrQTdRukoD6bvw5kDLmsLZy/CA==\n", "99p6AVjLzU4=\n");

    /* renamed from: ﭴ */
    public boolean f34021;

    /* renamed from: ﭸ */
    public int f34022;

    /* renamed from: ﮉ */
    public boolean f34023;

    /* renamed from: ﮌ */
    public int f34024;

    /* renamed from: ﮐ */
    public long f34025;

    /* renamed from: ﱟ */
    public volatile int f34026;

    /* renamed from: ﱡ */
    public volatile long f34027;

    /* renamed from: ﺙ */
    public boolean f34028;

    /* renamed from: ﻏ */
    public boolean f34029;

    /* renamed from: ﻐ */
    public boolean f34030;

    /* renamed from: ﻛ */
    public Handler f34031 = new Handler(Looper.getMainLooper());

    /* renamed from: ｋ */
    public final C4060 f34032;

    /* renamed from: ﾇ */
    public final C4071 f34033;

    /* renamed from: ﾒ */
    public final C4090 f34034;

    public C4730(C4090 c4090, C4071 c4071, C4060 c4060) {
        this.f34034 = c4090;
        this.f34033 = c4071;
        this.f34032 = c4060;
    }

    /* renamed from: ﾒ */
    public final void m21001(boolean z) {
        boolean z2;
        if (this.f34029 || this.f34031 == null) {
            return;
        }
        C4869 m21078 = C4869.m21078();
        synchronized (m21078) {
            z2 = m21078.f34412;
        }
        if (z2) {
            return;
        }
        this.f34029 = true;
        Handler handler = this.f34031;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        C4058 c4058 = this.f34034.f31763;
        c4058.getClass();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(StringFog.decrypt("siA/Hw==\n", "xFNRbN7Jybg=\n"), c4058.m20643());
        } catch (Exception unused) {
        }
        AbstractC3865n.m20536(new C4062(new RunnableC4757(this, jsonObjectInit, z, this.f34025, this.f34024)));
    }
}
