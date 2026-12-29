package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒻ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4384 {

    /* renamed from: ﾇ */
    public final Object f32686 = new Object();

    /* renamed from: ﾒ */
    public volatile C3898y f32687;

    /* renamed from: ｋ */
    public static final String f32685 = StringFog.decrypt("iPPAtA6XB8KL9JKzC8oGlommxuNbxFfCiPbAv1/CUJKOpcbjCcQGlYv0krFbkVXO2/LAtwjDWpWN\npcbkCsoHlo6jwOQOxFTPjqXK5VvKVZWMocvnW8tSloj/xucCwQDOiaGX5AzEB8KNppWyDpEGk470\nluNYywCT3vTG5wiTWsSB8Q==\n", "uMfzhjryYvc=\n");

    /* renamed from: ﻛ */
    public static final C4384 f32684 = new C4384();

    /* renamed from: ﾒ */
    public final void m20759(Context context, String str) {
        synchronized (this.f32686) {
            try {
                if (this.f32687 != null) {
                    return;
                }
                C3898y c3898y = new C3898y(new C4425(IronSourceAdQuality.getSDKVersion(), AbstractC4334.m20736(str)));
                c3898y.f30978.f33482.put(1, C4595.m20888(f32685));
                c3898y.m20580(context);
                this.f32687 = c3898y;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m20758() {
        synchronized (this.f32686) {
            this.f32687 = null;
            C4253.f32240.m20715();
        }
    }
}
