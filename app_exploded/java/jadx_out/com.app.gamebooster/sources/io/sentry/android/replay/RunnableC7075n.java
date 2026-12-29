package io.sentry.android.replay;

import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.InterfaceC7060k;
import io.sentry.protocol.C7307w;
import java.util.Date;
import p000.YE1;

/* renamed from: io.sentry.android.replay.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC7075n implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ReplayIntegration f48444a;

    /* renamed from: b */
    public final /* synthetic */ long f48445b;

    /* renamed from: c */
    public final /* synthetic */ C7307w f48446c;

    /* renamed from: d */
    public final /* synthetic */ YE1 f48447d;

    /* renamed from: e */
    public final /* synthetic */ Date f48448e;

    public RunnableC7075n(ReplayIntegration replayIntegration, long j, C7307w c7307w, YE1 ye1, Date date) {
        this.f48444a = replayIntegration;
        this.f48445b = j;
        this.f48446c = c7307w;
        this.f48447d = ye1;
        this.f48448e = date;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7074m c7074m = (C7074m) this.f48444a.f48342o.get();
        if (c7074m.m30941c(this.f48445b, this.f48446c)) {
            InterfaceC7060k interfaceC7060k = c7074m.f48443d;
            YE1 ye1 = this.f48447d;
            Object obj = ye1.f18428a;
            if (interfaceC7060k == obj) {
                AbstractC7052c abstractC7052c = (AbstractC7052c) ((InterfaceC7060k) obj);
                abstractC7052c.m30920k(abstractC7052c.m30918i() + 1);
                ((AbstractC7052c) ((InterfaceC7060k) ye1.f18428a)).m30922m(this.f48448e);
                AbstractC7052c abstractC7052c2 = (AbstractC7052c) ((InterfaceC7060k) ye1.f18428a);
                abstractC7052c2.f48383p.setValue(abstractC7052c2, AbstractC7052c.f48367u[6], Boolean.TRUE);
            }
        }
    }
}
