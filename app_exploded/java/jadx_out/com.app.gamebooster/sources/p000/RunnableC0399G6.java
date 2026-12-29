package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.widget.EditText;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.applovin.impl.AbstractC2817t7;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.swmansion.reanimated.ReanimatedModule;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ilrd.C5958b;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: G6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0399G6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f4776a;

    public /* synthetic */ RunnableC0399G6(int i) {
        this.f4776a = i;
    }

    /* renamed from: a */
    private final void m2488a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditText editText;
        int i = 0;
        switch (this.f4776a) {
            case 0:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.f26906a;
                return;
            case 1:
                AnalyticsClient.m27562a();
                return;
            case 2:
                E31 e31 = AndroidComposeView.f20692N0;
                synchronized (e31) {
                    try {
                        if (Build.VERSION.SDK_INT < 30) {
                            Object[] objArr = e31.f3111a;
                            int i3 = e31.f3112b;
                            while (i < i3) {
                                AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i];
                                boolean showLayoutBounds = androidComposeView.getShowLayoutBounds();
                                Class cls = AndroidComposeView.f20689K0;
                                androidComposeView.setShowLayoutBounds(AbstractC10216az0.m10520p());
                                if (showLayoutBounds != androidComposeView.getShowLayoutBounds()) {
                                    AndroidComposeView.m9520k(androidComposeView.getRoot());
                                }
                                i++;
                            }
                        } else {
                            Object[] objArr2 = e31.f3111a;
                            int i4 = e31.f3112b;
                            while (i < i4) {
                                AndroidComposeView.m9520k(((AndroidComposeView) objArr2[i]).getRoot());
                                i++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap = AbstractC1430Vc.f16362d;
                float andSet = AbstractC1430Vc.f16359a.getAndSet(0);
                float andSet2 = AbstractC1430Vc.f16360b.getAndSet(0);
                float andSet3 = AbstractC1430Vc.f16361c.getAndSet(0);
                float f = andSet + andSet2 + andSet3;
                if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    float f2 = andSet / f;
                    float f3 = andSet3 / f;
                    if (andSet2 / f > 0.25f || f3 > 0.1f) {
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            AbstractC1430Vc.m7686a((C9524Qd0) entry.getKey(), -((Number) entry.getValue()).intValue());
                        }
                    } else if (f2 > 0.98f) {
                        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
                            AbstractC1430Vc.m7686a((C9524Qd0) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                        }
                    }
                    concurrentHashMap.clear();
                }
                ((Handler) AbstractC1430Vc.f16363e.getValue()).postDelayed(AbstractC1430Vc.f16364f, 2000L);
                return;
            case 4:
                long currentTimeMillis = System.currentTimeMillis() - 10000;
                ConcurrentHashMap concurrentHashMap2 = C9470Pd0.f11721d;
                Date date = new Date(currentTimeMillis);
                ConcurrentHashMap concurrentHashMap3 = C9470Pd0.f11721d;
                synchronized (concurrentHashMap3) {
                    try {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry3 : concurrentHashMap3.entrySet()) {
                            if (((C11804kk2) entry3.getValue()).f51103b.compareTo(date) < 0) {
                                linkedHashMap.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                            C1711Zq c1711Zq = ((C11804kk2) entry4.getValue()).f51102a;
                            ConcurrentHashMap concurrentHashMap4 = c1711Zq.f19614f;
                            Collection values = concurrentHashMap4.values();
                            AbstractC10379bz0.m10864p(values, "<get-values>(...)");
                            Iterator it = values.iterator();
                            while (it.hasNext()) {
                                ((C1645Yq) it.next()).f18848a.close();
                            }
                            concurrentHashMap4.clear();
                            c1711Zq.f19618j = -1;
                            C9470Pd0.f11721d.remove(entry4.getKey());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ((Handler) AbstractC1430Vc.f16363e.getValue()).postDelayed(AbstractC1430Vc.f16365g, 10000L);
                return;
            case 5:
                WeakReference weakReference = AbstractC10379bz0.f22188j;
                if (weakReference == null || (editText = (EditText) weakReference.get()) == null) {
                    return;
                }
                if (editText instanceof C13155sz1) {
                    ((C13155sz1) editText).m34526i();
                    return;
                } else {
                    editText.requestFocus();
                    return;
                }
            case 6:
                try {
                    C8663Ae1 c8663Ae1 = C8663Ae1.f381a;
                    C8879Ee1 c8879Ee1 = new C8879Ee1(null);
                    c8663Ae1.getClass();
                    C8663Ae1.m258b(c8879Ee1);
                    C8663Ae1.m257a(new C8933Fe1(null));
                    C8663Ae1.m259c(new C8987Ge1(null));
                    return;
                } catch (Throwable th3) {
                    synchronized (C8663Ae1.f384d) {
                        C8663Ae1.f383c = false;
                        GD0.m2539u(th3, new StringBuilder("OneSignalDispatchers.prewarm failed: "), th3);
                        return;
                    }
                }
            case 7:
                return;
            case 8:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
                return;
            case 9:
                Process.setThreadPriority(0);
                ReactMarker.logMarker(ReactMarkerConstants.CHANGE_THREAD_PRIORITY, "js_default");
                return;
            case 10:
                Process.setThreadPriority(0);
                return;
            case 11:
                ReanimatedModule.lambda$new$1();
                return;
            case 12:
                C5958b.m27809c();
                return;
            default:
                AbstractC2817t7.m15212c();
                return;
        }
    }
}
