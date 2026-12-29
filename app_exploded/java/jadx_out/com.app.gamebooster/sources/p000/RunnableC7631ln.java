package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.C2608i5;
import com.applovin.impl.C2852x4;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.sdk.C2782l;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.app.gamebooster.turbomodule.eventdispatch.NativeEventDispatchModule;
import com.facebook.react.bridge.Promise;
import com.ironsource.InterfaceC3488L3;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.C5175o;
import com.ironsource.mediationsdk.ISBannerSize;
import java.util.List;

/* renamed from: ln */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7631ln implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f51822a;

    /* renamed from: b */
    public final /* synthetic */ Object f51823b;

    /* renamed from: c */
    public final /* synthetic */ Object f51824c;

    /* renamed from: d */
    public final /* synthetic */ Object f51825d;

    /* renamed from: e */
    public final /* synthetic */ Object f51826e;

    /* renamed from: f */
    public final /* synthetic */ Object f51827f;

    /* renamed from: g */
    public final /* synthetic */ Object f51828g;

    public /* synthetic */ RunnableC7631ln(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.f51822a = i;
        this.f51823b = obj;
        this.f51824c = obj2;
        this.f51825d = obj3;
        this.f51826e = obj4;
        this.f51827f = obj5;
        this.f51828g = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T31 mo3865C;
        switch (this.f51822a) {
            case 0:
                F92 f92 = (F92) this.f51823b;
                EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) this.f51824c;
                List list = (List) this.f51825d;
                C8380wd c8380wd = (C8380wd) this.f51826e;
                InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) this.f51827f;
                InterfaceC9033Hb0 interfaceC9033Hb0 = (InterfaceC9033Hb0) this.f51828g;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    OW1 m7650j = VW1.m7650j();
                    T31 t31 = m7650j instanceof T31 ? (T31) m7650j : null;
                    if (t31 == null || (mo3865C = t31.mo3865C(null, null)) == null) {
                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                    }
                    try {
                        OW1 m5222j = mo3865C.m5222j();
                        try {
                            F92 m29885S = AbstractC11188gw2.m29885S(f92, enumC10270bJ0);
                            if (list == null) {
                                list = C12994s00.f56619a;
                            }
                            new C8097sN(c8380wd, m29885S, list, interfaceC2015cR, interfaceC9033Hb0).mo30076b();
                            OW1.m5213q(m5222j);
                            mo3865C.mo3871w().mo3144k();
                            return;
                        } catch (Throwable th) {
                            OW1.m5213q(m5222j);
                            throw th;
                        }
                    } finally {
                    }
                } finally {
                    Trace.endSection();
                }
            case 1:
                ((MaxFullscreenAdImpl) this.f51823b).m13178a((String) this.f51824c, (String) this.f51825d, (Activity) this.f51826e, (ViewGroup) this.f51827f, (HN0) this.f51828g);
                return;
            case 2:
                ((MediationServiceImpl) this.f51823b).m13084a((C2852x4) this.f51824c, (C2683h) this.f51825d, (MaxAdapterParametersImpl) this.f51826e, (C2608i5) this.f51827f, (Activity) this.f51828g);
                return;
            case 3:
                NativeEventDispatchModule.sendEventBatch$lambda$4((NativeEventDispatchModule) this.f51823b, (String) this.f51824c, (String) this.f51825d, (String) this.f51826e, (String) this.f51827f, (Promise) this.f51828g);
                return;
            case 4:
                AbstractC2671a.m13252a((String) this.f51823b, (String) this.f51824c, (MaxAdFormat) this.f51825d, (String) this.f51826e, (C2782l) this.f51827f, (String) this.f51828g);
                return;
            case 5:
                ((C2683h) this.f51823b).m13388a((MaxSignalProvider) this.f51824c, (MaxAdapterSignalCollectionParameters) this.f51825d, (Activity) this.f51826e, (C2608i5) this.f51827f, (C2852x4) this.f51828g);
                return;
            default:
                C5166j.m22790a((C5175o) this.f51823b, (View) this.f51824c, (ISBannerSize) this.f51825d, (Context) this.f51826e, (FrameLayout.LayoutParams) this.f51827f, (InterfaceC3488L3) this.f51828g);
                return;
        }
    }
}
