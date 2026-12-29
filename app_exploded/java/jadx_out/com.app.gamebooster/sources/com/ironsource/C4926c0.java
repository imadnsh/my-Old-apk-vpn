package com.ironsource;

import android.app.Activity;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.c0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4926c0 implements InterfaceC4907b0 {

    /* renamed from: a */
    private final InterfaceC3676Vc f34573a;

    public C4926c0(InterfaceC3676Vc interfaceC3676Vc) {
        AbstractC10379bz0.m10865q(interfaceC3676Vc, "networkShowApi");
        this.f34573a = interfaceC3676Vc;
    }

    @Override // com.ironsource.InterfaceC4907b0
    /* renamed from: a */
    public void mo21160a(Activity activity, C4955da c4955da) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        IronLog.ADAPTER_API.verbose("Show: networkInstanceId=" + c4955da.m21451g() + " adInstanceId=" + c4955da.m21449e());
        this.f34573a.mo19977a(activity, c4955da, new HashMap());
    }

    @Override // com.ironsource.InterfaceC4907b0
    /* renamed from: a */
    public boolean mo21161a(C4955da c4955da) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        return this.f34573a.mo19978a(c4955da);
    }
}
