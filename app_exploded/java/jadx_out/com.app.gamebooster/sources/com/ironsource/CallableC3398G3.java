package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;

/* renamed from: com.ironsource.G3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class CallableC3398G3 implements Callable<C3470K3> {

    /* renamed from: a */
    private final int f28467a;

    /* renamed from: b */
    private final String f28468b;

    /* renamed from: c */
    private final AdData f28469c;

    /* renamed from: d */
    private final InterfaceC3434I3 f28470d;

    /* renamed from: e */
    private final InterfaceC3416H3 f28471e;

    /* renamed from: f */
    private final NetworkSettings f28472f;

    /* renamed from: com.ironsource.G3$a */
    public class a implements BiddingDataCallback {

        /* renamed from: a */
        final /* synthetic */ C5399w5 f28473a;

        /* renamed from: b */
        final /* synthetic */ BlockingQueue f28474b;

        public a(C5399w5 c5399w5, BlockingQueue blockingQueue) {
            this.f28473a = c5399w5;
            this.f28474b = blockingQueue;
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onFailure(String str) {
            this.f28474b.add(new C3470K3(CallableC3398G3.this.m18416d(), CallableC3398G3.this.m18415c(), null, C5399w5.m24564a(this.f28473a), str));
        }

        @Override // com.ironsource.mediationsdk.bidding.BiddingDataCallback
        public void onSuccess(Map<String, Object> map) {
            this.f28474b.add(new C3470K3(CallableC3398G3.this.m18416d(), CallableC3398G3.this.m18415c(), map, C5399w5.m24564a(this.f28473a), null));
        }
    }

    public CallableC3398G3(int i, String str, AdData adData, InterfaceC3434I3 interfaceC3434I3, InterfaceC3416H3 interfaceC3416H3, NetworkSettings networkSettings) {
        this.f28467a = i;
        this.f28468b = str;
        this.f28469c = adData;
        this.f28470d = interfaceC3434I3;
        this.f28471e = interfaceC3416H3;
        this.f28472f = networkSettings;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3470K3 call() throws Exception {
        C5399w5 c5399w5 = new C5399w5();
        IronLog.INTERNAL.verbose(m18415c() + " fetching bidding data");
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
        try {
            m18414b().collectBiddingData(this.f28469c, ContextProvider.getInstance().getActiveContext(), new a(c5399w5, arrayBlockingQueue));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            String str = "Exception while calling collectBiddingData - " + e.getMessage();
            IronLog.INTERNAL.error(str);
            InterfaceC3416H3 interfaceC3416H3 = this.f28471e;
            if (interfaceC3416H3 != null) {
                interfaceC3416H3.mo18521a(str);
            }
        } catch (NoClassDefFoundError e2) {
            C3327C4.m17884d().m17887a(e2);
            String str2 = "Error while calling collectBiddingData - " + e2.getMessage();
            IronLog.INTERNAL.error(str2);
            InterfaceC3416H3 interfaceC3416H32 = this.f28471e;
            if (interfaceC3416H32 != null) {
                interfaceC3416H32.mo18521a(str2);
            }
        }
        InterfaceC3416H3 interfaceC3416H33 = this.f28471e;
        if (interfaceC3416H33 != null) {
            interfaceC3416H33.mo18520a(this.f28472f);
        }
        return (C3470K3) arrayBlockingQueue.take();
    }

    /* renamed from: b */
    public InterfaceC3434I3 m18414b() {
        return this.f28470d;
    }

    /* renamed from: c */
    public String m18415c() {
        return this.f28468b;
    }

    /* renamed from: d */
    public int m18416d() {
        return this.f28467a;
    }
}
