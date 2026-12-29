package com.applovin.adview;

import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2739r2;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.EN0;
import p000.HN0;
import p000.InterfaceC10807ee1;
import p000.WN0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AppLovinFullscreenAdViewObserver implements WN0 {

    /* renamed from: a */
    private final HN0 f23097a;

    /* renamed from: b */
    private C2739r2 f23098b;

    /* renamed from: c */
    private final AtomicBoolean f23099c = new AtomicBoolean(true);

    /* renamed from: d */
    private AbstractC2858y1 f23100d;

    public AppLovinFullscreenAdViewObserver(HN0 hn0, C2739r2 c2739r2) {
        this.f23097a = hn0;
        this.f23098b = c2739r2;
        hn0.mo3078a(this);
    }

    @InterfaceC10807ee1(EN0.ON_DESTROY)
    public void onDestroy() {
        this.f23097a.mo3079b(this);
        C2739r2 c2739r2 = this.f23098b;
        if (c2739r2 != null) {
            c2739r2.m13968a();
            this.f23098b = null;
        }
        AbstractC2858y1 abstractC2858y1 = this.f23100d;
        if (abstractC2858y1 != null) {
            abstractC2858y1.mo11828a("lifecycle_on_destroy");
            this.f23100d.mo12090r();
            this.f23100d = null;
        }
    }

    @InterfaceC10807ee1(EN0.ON_PAUSE)
    public void onPause() {
        AbstractC2858y1 abstractC2858y1 = this.f23100d;
        if (abstractC2858y1 != null) {
            abstractC2858y1.mo11831s();
            this.f23100d.mo11833v();
        }
    }

    @InterfaceC10807ee1(EN0.ON_RESUME)
    public void onResume() {
        AbstractC2858y1 abstractC2858y1;
        if (this.f23099c.getAndSet(false) || (abstractC2858y1 = this.f23100d) == null) {
            return;
        }
        abstractC2858y1.mo11832t();
        this.f23100d.mo12086b(0L);
    }

    @InterfaceC10807ee1(EN0.ON_STOP)
    public void onStop() {
        AbstractC2858y1 abstractC2858y1 = this.f23100d;
        if (abstractC2858y1 != null) {
            abstractC2858y1.m15765u();
        }
    }

    public void setPresenter(AbstractC2858y1 abstractC2858y1) {
        this.f23100d = abstractC2858y1;
    }
}
