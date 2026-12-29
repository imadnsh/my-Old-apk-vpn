package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.sdk.IronSourceNetwork;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Wc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3694Wc implements InterfaceC3676Vc {
    @Override // com.ironsource.InterfaceC3676Vc
    /* renamed from: a */
    public void mo19977a(Activity activity, C4955da c4955da, Map<String, String> map) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(map, "showParams");
        IronSourceNetwork.showAd(activity, c4955da, map);
    }

    @Override // com.ironsource.InterfaceC3676Vc
    /* renamed from: a */
    public boolean mo19978a(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        return IronSourceNetwork.isAdAvailableForInstance(c4955da);
    }
}
