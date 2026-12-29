package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import java.util.HashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.з */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4092 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4058 f31765;

    public C4092(C4058 c4058) {
        this.f31765 = c4058;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4730 c4730 = this.f31765.f31612;
        if (c4730 != null) {
            Handler handler = c4730.f34031;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            c4730.f34031 = null;
            this.f31765.f31612 = null;
        }
        this.f31765.getClass();
        HashMap hashMap = this.f31765.f31613;
        if (hashMap != null) {
            hashMap.clear();
        }
    }
}
