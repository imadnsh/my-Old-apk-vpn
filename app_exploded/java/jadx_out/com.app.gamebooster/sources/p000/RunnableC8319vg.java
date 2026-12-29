package p000;

import android.app.Activity;
import android.graphics.Point;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.media3.common.util.ConditionVariable;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2574f1;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2639l6;
import com.applovin.impl.C2739r2;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.reactnative.AppLovinMAXModuleImpl;
import com.applovin.sdk.AppLovinAd;
import com.google.common.util.concurrent.ListenableFuture;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.AbstractC6295u;
import com.vungle.ads.internal.load.InterfaceC5983a;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.p022ui.view.InterfaceC6334n;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.protocol.C7280J;
import io.sentry.protocol.C7281K;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: vg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC8319vg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59241a;

    /* renamed from: b */
    public final /* synthetic */ Object f59242b;

    /* renamed from: c */
    public final /* synthetic */ Object f59243c;

    /* renamed from: d */
    public final /* synthetic */ Object f59244d;

    /* renamed from: e */
    public final /* synthetic */ Object f59245e;

    /* renamed from: f */
    public final /* synthetic */ Object f59246f;

    public /* synthetic */ RunnableC8319vg(C2639l6 c2639l6, String str, AbstractC2546c3 abstractC2546c3, Activity activity, MaxAdFormat maxAdFormat) {
        this.f59241a = 9;
        this.f59242b = c2639l6;
        this.f59244d = str;
        this.f59245e = abstractC2546c3;
        this.f59246f = activity;
        this.f59243c = maxAdFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T31 mo3865C;
        switch (this.f59241a) {
            case 0:
                ((AppLovinMAXModuleImpl) this.f59242b).lambda$setAdViewExtraParameters$13((MaxAdFormat) this.f59243c, (String) this.f59244d, (String) this.f59245e, (String) this.f59246f);
                return;
            case 1:
                ((AppLovinMAXModuleImpl) this.f59242b).lambda$updateAdViewPosition$8((MaxAdFormat) this.f59243c, (String) this.f59244d, (String) this.f59245e, (Point) this.f59246f);
                return;
            case 2:
                ((AppLovinMAXModuleImpl) this.f59242b).lambda$setAdViewLocalExtraParameters$14((MaxAdFormat) this.f59243c, (String) this.f59244d, this.f59246f, (String) this.f59245e);
                return;
            case 3:
                F92 f92 = (F92) this.f59242b;
                EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) this.f59243c;
                String str = (String) this.f59244d;
                InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) this.f59245e;
                InterfaceC9033Hb0 interfaceC9033Hb0 = (InterfaceC9033Hb0) this.f59246f;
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
                            C12994s00 c12994s00 = C12994s00.f56619a;
                            new C6703ha(str, m29885S, c12994s00, c12994s00, interfaceC9033Hb0, interfaceC2015cR).mo30076b();
                            mo3865C.mo3871w().mo3144k();
                            return;
                        } finally {
                            OW1.m5213q(m5222j);
                        }
                    } finally {
                    }
                } finally {
                    Trace.endSection();
                }
            case 4:
                AudioTrack audioTrack = (AudioTrack) this.f59242b;
                K71 k71 = (K71) this.f59243c;
                Handler handler = (Handler) this.f59244d;
                C1507Wj c1507Wj = (C1507Wj) this.f59245e;
                ConditionVariable conditionVariable = (ConditionVariable) this.f59246f;
                int i = 28;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (k71 != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new RunnableC7579l(i, k71, c1507Wj));
                    }
                    conditionVariable.open();
                    synchronized (C7671mN.f52373m0) {
                        try {
                            int i2 = C7671mN.f52375o0 - 1;
                            C7671mN.f52375o0 = i2;
                            if (i2 == 0) {
                                C7671mN.f52374n0.shutdown();
                                C7671mN.f52374n0 = null;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (k71 != null && handler.getLooper().getThread().isAlive()) {
                        handler.post(new RunnableC7579l(i, k71, c1507Wj));
                    }
                    conditionVariable.open();
                    synchronized (C7671mN.f52373m0) {
                        try {
                            int i3 = C7671mN.f52375o0 - 1;
                            C7671mN.f52375o0 = i3;
                            if (i3 == 0) {
                                C7671mN.f52374n0.shutdown();
                                C7671mN.f52374n0 = null;
                            }
                            throw th;
                        } finally {
                        }
                    }
                }
            case 5:
                Ye2 ye2 = (Ye2) this.f59242b;
                C12083mS1 c12083mS1 = (C12083mS1) this.f59243c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f59244d;
                ListenableFuture listenableFuture2 = (ListenableFuture) this.f59245e;
                R20 r20 = (R20) this.f59246f;
                if (ye2.isDone()) {
                    c12083mS1.setFuture(listenableFuture);
                    return;
                } else {
                    if (listenableFuture2.isCancelled()) {
                        int i4 = R20.f12865e;
                        if (r20.compareAndSet(Q20.f12160a, Q20.f12161b)) {
                            ye2.cancel(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 6:
                ((MediationServiceImpl) this.f59242b).m13076a((C2586g3) this.f59243c, (Map) this.f59244d, (Map) this.f59245e, (Activity) this.f59246f);
                return;
            case 7:
                ((C2574f1) this.f59242b).m12195a((View) this.f59243c, (FrameLayout) this.f59244d, (ViewTreeObserver) this.f59245e, (Yy2) this.f59246f);
                return;
            case 8:
                AtomicReference atomicReference = (AtomicReference) this.f59242b;
                View view = (View) this.f59243c;
                List list = (List) this.f59244d;
                CountDownLatch countDownLatch = (CountDownLatch) this.f59245e;
                ILogger iLogger = (ILogger) this.f59246f;
                try {
                    ArrayList arrayList = new ArrayList(1);
                    C7280J c7280j = new C7280J("android_view_system", arrayList);
                    C7281K m30787d = ViewHierarchyEventProcessor.m30787d(view);
                    arrayList.add(m30787d);
                    ViewHierarchyEventProcessor.m30785a(view, m30787d, list);
                    atomicReference.set(c7280j);
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th2) {
                    iLogger.mo30504f(EnumC7361t2.ERROR, "Failed to process view hierarchy.", th2);
                    return;
                }
            case 9:
                ((C2639l6) this.f59242b).m12900a((String) this.f59244d, (AbstractC2546c3) this.f59245e, (Activity) this.f59246f, (MaxAdFormat) this.f59243c);
                return;
            case 10:
                ((C2739r2) this.f59242b).m13941a((HN0) this.f59243c, (AppLovinAd) this.f59244d, (ViewGroup) this.f59245e, (Activity) this.f59246f);
                return;
            case 11:
                AbstractC6295u.m28389a((AbstractC6295u) this.f59242b, (InterfaceC5983a) this.f59243c, (String) this.f59244d, (String) this.f59245e, (VungleCSBData) this.f59246f);
                return;
            default:
                C6337x.m28469a((InterfaceC6334n) this.f59242b, (String) this.f59244d, (C6337x) this.f59243c, (WebView) this.f59245e, (Uri) this.f59246f);
                return;
        }
    }

    public /* synthetic */ RunnableC8319vg(AppLovinMAXModuleImpl appLovinMAXModuleImpl, MaxAdFormat maxAdFormat, String str, Object obj, String str2) {
        this.f59241a = 2;
        this.f59242b = appLovinMAXModuleImpl;
        this.f59243c = maxAdFormat;
        this.f59244d = str;
        this.f59246f = obj;
        this.f59245e = str2;
    }

    public /* synthetic */ RunnableC8319vg(InterfaceC6334n interfaceC6334n, String str, C6337x c6337x, WebView webView, Uri uri) {
        this.f59241a = 12;
        this.f59242b = interfaceC6334n;
        this.f59244d = str;
        this.f59243c = c6337x;
        this.f59245e = webView;
        this.f59246f = uri;
    }

    public /* synthetic */ RunnableC8319vg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f59241a = i;
        this.f59242b = obj;
        this.f59243c = obj2;
        this.f59244d = obj3;
        this.f59245e = obj4;
        this.f59246f = obj5;
    }
}
