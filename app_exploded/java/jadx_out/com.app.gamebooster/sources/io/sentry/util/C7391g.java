package io.sentry.util;

import android.os.Handler;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.C2547c4;
import com.applovin.impl.C2648m5;
import com.applovin.impl.C2742r5;
import com.applovin.impl.C2827u7;
import com.applovin.impl.C2830v0;
import com.applovin.impl.C2842w3;
import com.applovin.impl.C2852x4;
import com.applovin.impl.C2860y3;
import com.ironsource.AbstractC3286A;
import com.ironsource.C3304B;
import com.ironsource.C3412H;
import com.ironsource.C5429xg;
import com.ironsource.C5461zc;
import com.ironsource.InterfaceC3340D;
import com.ironsource.InterfaceC5410wg;
import com.ironsource.environment.thread.ScheduledExecutorServiceC4984b;
import com.vungle.ads.internal.p022ui.view.C6333m;
import com.vungle.ads.internal.p022ui.view.InterfaceC6322b;
import io.sentry.ILogger;
import io.sentry.InterfaceC6796D1;
import io.sentry.InterfaceC7168f0;
import java.util.List;
import p000.C8500yQ;
import p000.InterfaceC13254te0;
import p000.InterfaceC9418Oe0;

/* renamed from: io.sentry.util.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7391g implements InterfaceC7389e, InterfaceC6796D1, InterfaceC6322b, C2547c4.a, InterfaceC9418Oe0, C2830v0.c, C2852x4.b, InterfaceC5410wg, C2842w3.b, InterfaceC3340D {

    /* renamed from: a */
    public final /* synthetic */ int f49420a;

    /* renamed from: b */
    public final /* synthetic */ Object f49421b;

    public /* synthetic */ C7391g(C7392h c7392h, ILogger iLogger) {
        this.f49420a = 0;
        this.f49421b = iLogger;
    }

    @Override // com.ironsource.InterfaceC3340D
    /* renamed from: a */
    public AbstractC3286A mo11146a(C3304B c3304b, C3412H c3412h) {
        AbstractC3286A m24960a;
        m24960a = C5461zc.m24960a((C5461zc) this.f49421b, c3304b, c3412h);
        return m24960a;
    }

    @Override // p000.InterfaceC9418Oe0
    public Object apply(Object obj) {
        List m15305o;
        m15305o = ((C2827u7) this.f49421b).m15305o((C2648m5) obj);
        return m15305o;
    }

    @Override // io.sentry.InterfaceC6796D1
    /* renamed from: b */
    public void mo30444b(C8500yQ c8500yQ) {
        ((InterfaceC7168f0) this.f49421b).mo30464K(new C8500yQ(6));
    }

    @Override // io.sentry.util.InterfaceC7389e
    /* renamed from: e */
    public Object mo11152e() {
        return Boolean.valueOf(C7392h.m31294b("androidx.core.app.FrameMetricsAggregator", (ILogger) this.f49421b));
    }

    public /* synthetic */ C7391g(Object obj, int i) {
        this.f49420a = i;
        this.f49421b = obj;
    }

    @Override // com.applovin.impl.C2842w3.b
    /* renamed from: a */
    public Object mo15501a(Object obj) {
        Long m15777a;
        m15777a = C2860y3.m15777a((Long) this.f49421b, (Long) obj);
        return m15777a;
    }

    @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6322b
    /* renamed from: a */
    public void mo28422a(float f, float f2) {
        C6333m.m28461a((C6333m) this.f49421b, f, f2);
    }

    @Override // com.applovin.impl.C2547c4.a
    /* renamed from: a */
    public void mo11988a(int i) {
        ((C2742r5) this.f49421b).mo13846a(i);
    }

    @Override // com.ironsource.InterfaceC5410wg
    /* renamed from: a */
    public void mo24619a(InterfaceC13254te0 interfaceC13254te0) {
        switch (this.f49420a) {
            case 8:
                C5429xg.m24695a((ScheduledExecutorServiceC4984b) this.f49421b, interfaceC13254te0);
                break;
            default:
                C5429xg.m24694a((Handler) this.f49421b, interfaceC13254te0);
                break;
        }
    }

    @Override // com.applovin.impl.C2830v0.c
    /* renamed from: a */
    public void mo14722a(C2830v0.b bVar) {
        ((C2830v0) this.f49421b).m15398a(bVar);
    }

    @Override // com.applovin.impl.C2852x4.b
    /* renamed from: a */
    public void mo5650a(boolean z, Object obj, Object obj2) {
        switch (this.f49420a) {
            case 6:
                C2852x4.m15662a((Runnable) this.f49421b, z, obj, obj2);
                break;
            case 7:
                C2852x4.m15660a((C2852x4.a) this.f49421b, z, obj, obj2);
                break;
            default:
                ((AbstractC2858y1) this.f49421b).m15712a(z, (Void) obj, (Void) obj2);
                break;
        }
    }
}
