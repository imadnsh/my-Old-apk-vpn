package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import android.view.ViewGroup;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ṿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnLayoutChangeListenerC4602 implements View.OnLayoutChangeListener {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4533 f33530;

    /* renamed from: ﾒ */
    public final /* synthetic */ ViewGroup f33531;

    public ViewOnLayoutChangeListenerC4602(C4533 c4533, ViewGroup viewGroup) {
        this.f33530 = c4533;
        this.f33531 = viewGroup;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        C4869 m21078 = C4869.m21078();
        synchronized (m21078) {
            z = m21078.f34412;
        }
        if (z) {
            return;
        }
        try {
            C4533.m20875(this.f33530, this.f33531, this);
        } catch (Throwable th) {
            AbstractC4831.m21035(StringFog.decrypt("QBwYtUeFxpRyEx+bT5rmnmkVBYRDm+SSZBU=\n", "B3B31ybpkvs=\n"), StringFog.decrypt("CwGseKcHDrVuHLBbtF4Irjowtna7QAI=\n", "TnPeF9UnZ9s=\n"), th, false);
        }
    }
}
