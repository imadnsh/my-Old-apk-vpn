package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3754a0 implements InterfaceC3735Z {

    /* renamed from: a */
    private final InterfaceC3569Pc f30372a;

    /* renamed from: com.ironsource.a0$a */
    public static final class a {

        /* renamed from: a */
        public static final a f30373a = new a();

        /* renamed from: b */
        public static final int f30374b = 1000;

        private a() {
        }
    }

    public C3754a0(InterfaceC3569Pc interfaceC3569Pc) {
        AbstractC10379bz0.m10865q(interfaceC3569Pc, "networkLoadApi");
        this.f30372a = interfaceC3569Pc;
    }

    @Override // com.ironsource.InterfaceC3735Z
    /* renamed from: a */
    public String mo20320a() {
        return this.f30372a.mo19357a();
    }

    @Override // com.ironsource.InterfaceC3735Z
    /* renamed from: a */
    public void mo20321a(C4955da c4955da, Map<String, String> map) {
        AbstractC10379bz0.m10865q(c4955da, C5126m4.i.f35990s0);
        AbstractC10379bz0.m10865q(map, "loadParams");
        try {
            this.f30372a.mo19358a(c4955da, new C3604Rc(null, false, 3, null));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.ADAPTER_API.verbose("load ad with identifier: " + c4955da.m21449e() + " failed. error: " + e.getMessage());
            String m35202m = AbstractC8323vk.m35202m("1000: loadAd failed: ", e.getMessage());
            InterfaceC4958dd m21446b = c4955da.m21446b();
            if (m21446b instanceof C5251q6) {
                InterfaceC4958dd m21446b2 = c4955da.m21446b();
                AbstractC10379bz0.m10863o(m21446b2, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.FullScreenAdInstanceListenerWrapper");
                ((C5251q6) m21446b2).onInterstitialLoadFailed(m35202m);
            } else if (m21446b instanceof C4999fd) {
                InterfaceC4958dd m21446b3 = c4955da.m21446b();
                AbstractC10379bz0.m10863o(m21446b3, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.OnBannerListenerWrapper");
                ((C4999fd) m21446b3).onBannerLoadFail(m35202m);
            }
        }
    }
}
