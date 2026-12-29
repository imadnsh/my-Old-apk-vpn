package com.applovin.mediation.adapters;

import com.applovin.mediation.adapters.GoogleAdManagerMediationAdapter;
import com.applovin.mediation.adapters.GoogleMediationAdapter;
import com.google.android.gms.ads.nativead.MediaView;

/* renamed from: com.applovin.mediation.adapters.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC2897a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f26449a;

    /* renamed from: b */
    public final /* synthetic */ MediaView f26450b;

    public /* synthetic */ RunnableC2897a(MediaView mediaView, int i) {
        this.f26449a = i;
        this.f26450b = mediaView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26449a) {
            case 0:
                ((GoogleAdManagerMediationAdapter.AutoMeasuringMediaView) this.f26450b).lambda$requestLayout$0();
                break;
            default:
                ((GoogleMediationAdapter.AutoMeasuringMediaView) this.f26450b).lambda$requestLayout$0();
                break;
        }
    }
}
