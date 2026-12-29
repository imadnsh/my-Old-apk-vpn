package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮃ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC4757 implements Runnable {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4730 f34102;

    /* renamed from: ﻛ */
    public final /* synthetic */ int f34103;

    /* renamed from: ｋ */
    public final /* synthetic */ long f34104;

    /* renamed from: ﾇ */
    public final /* synthetic */ boolean f34105;

    /* renamed from: ﾒ */
    public final /* synthetic */ JSONObject f34106;

    public RunnableC4757(C4730 c4730, JSONObject jSONObject, boolean z, long j, int i) {
        this.f34102 = c4730;
        this.f34106 = jSONObject;
        this.f34105 = z;
        this.f34104 = j;
        this.f34103 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C4730 c4730 = this.f34102;
        JSONObject jSONObject = this.f34106;
        boolean z2 = this.f34105;
        long j = this.f34104;
        int i = this.f34103;
        c4730.getClass();
        C4869 m21078 = C4869.m21078();
        synchronized (m21078) {
            z = m21078.f34412;
        }
        if (z) {
            return;
        }
        try {
            if (c4730.f34027 > 0 && j > 0) {
                jSONObject.put(StringFog.decrypt("xnJP\n", "rxY7HKEQmfM=\n"), j - c4730.f34027);
            }
            if (c4730.f34026 > 0 && i > 0) {
                jSONObject.put(StringFog.decrypt("EXxYaw==\n", "eBE1Dx7P/4w=\n"), i - c4730.f34026);
            }
            jSONObject.put(StringFog.decrypt("0/4N0n4=\n", "tZF/sRuV4eQ=\n"), z2);
        } catch (Exception e) {
            String str = C4730.f34020;
            AbstractC4050.m20627(str, str, StringFog.decrypt("0Vn93MYjlQT9R+va2mTXBeR05t3dd6gS+0b/39F3klHkSvbf22KT\n", "lCuPs7QD93E=\n"), e, null, false);
        }
        c4730.f34033.f31728.f31611.f31813.f31591.f34403.m20858(StringFog.decrypt("HgAjXmxoa+EJHxFHbmRr2w==\n", "anB8NwIBH74=\n"), jSONObject);
    }
}
