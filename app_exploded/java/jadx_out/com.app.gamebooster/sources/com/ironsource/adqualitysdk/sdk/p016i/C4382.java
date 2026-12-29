package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4382 {

    /* renamed from: ﾇ */
    public final InterfaceC4216 f32677;

    /* renamed from: ﾒ */
    public boolean f32678 = false;

    /* renamed from: ｋ */
    public final Handler f32676 = new Handler(Looper.getMainLooper());

    /* renamed from: ﻛ */
    public C4438 f32675 = new C4438(this);

    public C4382(InterfaceC4216 interfaceC4216) {
        this.f32677 = interfaceC4216;
        AbstractC4768 m21015 = AbstractC4768.m21015();
        C4438 c4438 = this.f32675;
        synchronized (m21015) {
            m21015.f34179.add(c4438);
        }
    }

    /* renamed from: ﾒ */
    public final void m20757() {
        this.f32676.removeCallbacksAndMessages(null);
        if (this.f32675 != null) {
            AbstractC4768 m21015 = AbstractC4768.m21015();
            C4438 c4438 = this.f32675;
            synchronized (m21015) {
                m21015.f34179.remove(c4438);
            }
            this.f32675 = null;
        }
    }
}
