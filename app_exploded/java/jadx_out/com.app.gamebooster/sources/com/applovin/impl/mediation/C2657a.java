package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.AbstractC2532b;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2542c;
import com.applovin.impl.C2586g3;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.mediation.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2657a extends AbstractC2532b {

    /* renamed from: a */
    private final C2542c f24840a;

    /* renamed from: b */
    private final C2803p f24841b;

    /* renamed from: c */
    private final String f24842c;

    /* renamed from: d */
    private a f24843d;

    /* renamed from: e */
    private C2586g3 f24844e;

    /* renamed from: f */
    private String f24845f;

    /* renamed from: com.applovin.impl.mediation.a$a */
    public interface a {
        /* renamed from: b */
        void mo13119b(C2586g3 c2586g3);
    }

    public C2657a(C2782l c2782l) {
        this.f24841b = c2782l.m14635Q();
        this.f24840a = c2782l.m14679e();
        this.f24842c = AbstractC2817t7.m15151a(C2782l.m14609p(), "AdActivityObserver", c2782l);
    }

    /* renamed from: a */
    public void m13118a(C2586g3 c2586g3, a aVar) {
        if (C2803p.m15039a()) {
            this.f24841b.m15050a("AdActivityObserver", "Starting for ad " + c2586g3.getAdUnitId() + "...");
        }
        m13117a();
        this.f24843d = aVar;
        this.f24844e = c2586g3;
        this.f24840a.m11863a(this);
    }

    @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.f24842c) && this.f24844e.m12345C0()) {
            if (C2803p.m15039a()) {
                this.f24841b.m15050a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.f24843d != null) {
                if (C2803p.m15039a()) {
                    this.f24841b.m15050a("AdActivityObserver", "Invoking callback...");
                }
                this.f24843d.mo13119b(this.f24844e);
            }
            m13117a();
            return;
        }
        if (this.f24845f == null) {
            this.f24845f = activity.getClass().getName();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(new StringBuilder("Started tracking ad Activity: "), this.f24845f, this.f24841b, "AdActivityObserver");
            }
        }
    }

    @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity.getClass().getName().equals(this.f24845f)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34601s(new StringBuilder("Ad Activity destroyed: "), this.f24845f, this.f24841b, "AdActivityObserver");
            }
            if (this.f24843d != null) {
                if (C2803p.m15039a()) {
                    this.f24841b.m15050a("AdActivityObserver", "Invoking callback...");
                }
                this.f24843d.mo13119b(this.f24844e);
            }
            m13117a();
        }
    }

    /* renamed from: a */
    public void m13117a() {
        if (C2803p.m15039a()) {
            this.f24841b.m15050a("AdActivityObserver", "Cancelling...");
        }
        this.f24840a.m11865b(this);
        this.f24843d = null;
        this.f24844e = null;
        this.f24845f = null;
    }
}
