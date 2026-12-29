package p000;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import com.adapty.p007ui.internal.cache.SingleMediaHandler;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2605i2;
import com.applovin.impl.AbstractC2627k4;
import com.applovin.impl.C2498a1;
import com.applovin.impl.C2584g1;
import com.applovin.impl.C2594h1;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2839w0;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.C2774d;
import com.applovin.impl.sdk.network.C2798b;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.sdk.AppLovinPostbackListener;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.common.LifecycleState;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.CustomSignals;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3463Je;
import com.ironsource.C3469K2;
import com.ironsource.C3612S2;
import com.ironsource.C3638Ta;
import com.ironsource.C5034ha;
import com.ironsource.C5045i2;
import com.ironsource.C5074jc;
import com.ironsource.InterfaceC3523N2;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.vungle.ads.internal.downloader.C5878i;
import com.vungle.ads.internal.downloader.C5881l;
import com.vungle.ads.internal.downloader.InterfaceC5874e;
import com.vungle.ads.internal.load.C5993k;
import com.vungle.ads.internal.load.C5994l;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.network.C6170o;
import io.sentry.android.core.C6926T;
import io.sentry.android.core.internal.util.C6981e;
import io.sentry.config.AbstractC7152a;
import io.sentry.react.C7322b;
import io.sentry.react.C7328g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;

/* renamed from: qs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC12808qs1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f55830a;

    /* renamed from: b */
    public final /* synthetic */ Object f55831b;

    /* renamed from: c */
    public final /* synthetic */ Object f55832c;

    /* renamed from: d */
    public final /* synthetic */ Object f55833d;

    public /* synthetic */ RunnableC12808qs1(ListenableFuture listenableFuture, C12083mS1 c12083mS1, InterfaceC0245Di interfaceC0245Di) {
        this.f55830a = 9;
        this.f55832c = listenableFuture;
        this.f55831b = c12083mS1;
        this.f55833d = interfaceC0245Di;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = true;
        switch (this.f55830a) {
            case 0:
                C12971rs1 c12971rs1 = (C12971rs1) this.f55831b;
                ListenableFuture listenableFuture = (ListenableFuture) this.f55832c;
                Av2 av2 = (Av2) this.f55833d;
                try {
                    z = ((Boolean) listenableFuture.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (c12971rs1.f56509k) {
                    try {
                        Tu2 m8272a = Xo2.m8272a(av2.f675d);
                        String str = m8272a.f15078a;
                        if (c12971rs1.m33983c(str) == av2) {
                            c12971rs1.m33982b(str);
                        }
                        C13996y80.m35989h().m35991e(C12971rs1.f56498l, C12971rs1.class.getSimpleName() + " " + str + " executed; reschedule = " + z);
                        Iterator it = c12971rs1.f56508j.iterator();
                        while (it.hasNext()) {
                            ((N20) it.next()).mo441a(m8272a, z);
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                C12207nA1 c12207nA1 = (C12207nA1) this.f55831b;
                InterfaceC11555jA1[] interfaceC11555jA1Arr = (InterfaceC11555jA1[]) this.f55832c;
                BridgeReactContext bridgeReactContext = (BridgeReactContext) this.f55833d;
                synchronized (c12207nA1) {
                    if (c12207nA1.f52972b == LifecycleState.f26755c) {
                        c12207nA1.m32606i(true);
                    }
                }
                for (InterfaceC11555jA1 interfaceC11555jA1 : interfaceC11555jA1Arr) {
                    if (interfaceC11555jA1 != null) {
                        interfaceC11555jA1.mo2044a(bridgeReactContext);
                    }
                }
                return;
            case 2:
                C3612S2.m19550a((C3612S2) this.f55831b, (View) this.f55832c, (FrameLayout.LayoutParams) this.f55833d);
                return;
            case 3:
                ((IUnityAdsInitializationListener) this.f55831b).onInitializationFailed((UnityAds.UnityAdsInitializationError) this.f55832c, (String) this.f55833d);
                return;
            case 4:
                SingleMediaHandler.loadMedia$lambda$3((SingleMediaHandler) this.f55831b, (Function1) this.f55832c, (Function1) this.f55833d);
                return;
            case 5:
                C3638Ta.m19734a((C12400oN0) this.f55831b, (C12235nN0) this.f55832c, (C3638Ta) this.f55833d);
                return;
            case 6:
                UnityAds.show$lambda$16$lambda$15$lambda$14((IUnityAdsShowListener) this.f55831b, (String) this.f55832c, (Throwable) this.f55833d);
                return;
            case 7:
                UnityAds.load$lambda$22$lambda$21$lambda$20((IUnityAdsLoadListener) this.f55831b, (String) this.f55832c, (Throwable) this.f55833d);
                return;
            case 8:
                HashMap hashMap = (HashMap) this.f55831b;
                FirebaseApp firebaseApp = (FirebaseApp) this.f55832c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f55833d;
                try {
                    CustomSignals.Builder builder = new CustomSignals.Builder();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            builder.put((String) entry.getKey(), (String) value);
                        } else if (value instanceof Long) {
                            builder.put((String) entry.getKey(), ((Long) value).longValue());
                        } else if (value instanceof Integer) {
                            builder.put((String) entry.getKey(), ((Integer) value).longValue());
                        } else if (value instanceof Double) {
                            builder.put((String) entry.getKey(), ((Double) value).doubleValue());
                        } else if (value == null) {
                            builder.put((String) entry.getKey(), (String) null);
                        }
                    }
                    Tasks.await(FirebaseRemoteConfig.getInstance(firebaseApp).setCustomSignals(builder.build()));
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
            case 9:
                Util.lambda$transformFutureAsync$2((ListenableFuture) this.f55832c, (C12083mS1) this.f55831b, (InterfaceC0245Di) this.f55833d);
                return;
            case 10:
                Util.lambda$postOrRunWithCompletion$0((C12083mS1) this.f55831b, (Runnable) this.f55832c, this.f55833d);
                return;
            case 11:
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) ((C11250hJ1) this.f55831b).f46216b)).onVideoInputFormatChanged((Format) this.f55832c, (C0762LM) this.f55833d);
                return;
            case 12:
                ((C2508a) this.f55831b).m11624a((String) this.f55832c, (String) this.f55833d);
                return;
            case 13:
                ((C2498a1) this.f55831b).m11490a((C2839w0) this.f55832c, (Activity) this.f55833d);
                return;
            case 14:
                ((C2798b) this.f55831b).m14937b((C2800d) this.f55832c, (AppLovinPostbackListener) this.f55833d);
                return;
            case 15:
                ((C2774d) this.f55831b).m14435a((AbstractC2770b) this.f55832c, (C2774d.b) this.f55833d);
                return;
            case 16:
                ((C2584g1) this.f55831b).m12328b((C2594h1) this.f55832c, (C1155RI) this.f55833d);
                return;
            case 17:
                ((C2584g1) this.f55831b).m12325a((List) this.f55832c, (C1155RI) this.f55833d);
                return;
            case 18:
                ((C2683h) this.f55831b).m13395a((String) this.f55832c, (Runnable) this.f55833d);
                return;
            case 19:
                ((C2683h) this.f55831b).m13383a((AbstractC2546c3) this.f55832c, (Runnable) this.f55833d);
                return;
            case 20:
                C5034ha.m21912a((C3463Je) this.f55831b, (InterfaceC12816qv0) this.f55832c, (C3463Je) this.f55833d);
                return;
            case 21:
                C5034ha.m21918a((C12979rv0) this.f55831b, (Context) this.f55832c, (InterfaceC12816qv0) this.f55833d);
                return;
            case 22:
                C5878i.m27656a((C5878i) this.f55831b, (C5881l) this.f55832c, (InterfaceC5874e) this.f55833d);
                return;
            case 23:
                ((AbstractC2605i2) this.f55831b).m12556b((C2595h2) this.f55832c, (List) this.f55833d);
                return;
            case 24:
                C5045i2.c.m21989a((C5045i2) this.f55831b, (String) this.f55832c, (C5045i2.d) this.f55833d);
                return;
            case 25:
                byte[][] bArr = (byte[][]) this.f55831b;
                Activity activity = (Activity) this.f55832c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f55833d;
                C7322b c7322b = C7328g.f49221r;
                C6926T c6926t = C7328g.f49222s;
                C6981e c6981e = C6981e.f48074a;
                bArr[0] = AbstractC7152a.m31036f(AbstractC7152a.m31033c(activity, c7322b, c6926t), c7322b);
                countDownLatch.countDown();
                return;
            case 26:
                C5074jc.a.m22121a((C5074jc) this.f55831b, (InterfaceC3523N2) this.f55832c, (C3469K2) this.f55833d);
                return;
            case 27:
                C5993k.m27862a((C5994l) this.f55831b, (C6124w3) this.f55832c, (C6170o) this.f55833d);
                return;
            case 28:
                ((AbstractC2627k4) this.f55831b).m12797a((View) this.f55832c, (List) this.f55833d);
                return;
            default:
                ((AbstractC2627k4) this.f55831b).m12800a((String) this.f55832c, (Runnable) this.f55833d);
                return;
        }
    }

    public /* synthetic */ RunnableC12808qs1(Object obj, Object obj2, Object obj3, int i) {
        this.f55830a = i;
        this.f55831b = obj;
        this.f55832c = obj2;
        this.f55833d = obj3;
    }
}
