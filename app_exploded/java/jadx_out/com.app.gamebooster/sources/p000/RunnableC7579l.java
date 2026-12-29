package p000;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Handler;
import android.util.LongSparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.util.Util;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiActivity;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiOnboardingActivity;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;
import com.adapty.internal.crossplatform.p005ui.FlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.cache.CacheCleanupService;
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.adapty.react.AdaptyFlowViewManager;
import com.adapty.react.AdaptyOnboardingViewManager;
import com.adjust.sdk.ActivityHandler;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustThirdPartySharing;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.C2739r2;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.mediation.adapters.AppLovinAdapterAdViewListener;
import com.applovin.reactnative.AppLovinMAXNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.blob.BlobCollector;
import com.facebook.react.modules.blob.BlobModule;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C3293A6;
import com.ironsource.C3316Bb;
import com.ironsource.C3329C6;
import com.unity3d.ads.BannerAd;
import com.unity3d.ads.BannerConfiguration;
import com.unity3d.ads.LoadListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;

/* renamed from: l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC7579l implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f51297a;

    /* renamed from: b */
    public final /* synthetic */ Object f51298b;

    /* renamed from: c */
    public final /* synthetic */ Object f51299c;

    public /* synthetic */ RunnableC7579l(int i, Object obj, Object obj2) {
        this.f51297a = i;
        this.f51298b = obj;
        this.f51299c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.f51297a) {
            case 0:
                C3293A6.m17589a((C3293A6) this.f51298b, (C12400oN0) this.f51299c);
                return;
            case 1:
                ((ActivityHandler) this.f51298b).lambda$trackThirdPartySharing$37((AdjustThirdPartySharing) this.f51299c);
                return;
            case 2:
                ((ActivityHandler) this.f51298b).lambda$new$2((AdjustConfig) this.f51299c);
                return;
            case 3:
                AdaptyFlowViewManager.scheduleSetup$lambda$1((FlowView) this.f51298b, (AdaptyFlowViewManager) this.f51299c);
                return;
            case 4:
                AdaptyOnboardingViewManager.scheduleSetup$lambda$1((AdaptyOnboardingView) this.f51298b, (AdaptyOnboardingViewManager) this.f51299c);
                return;
            case 5:
                C8351wA c8351wA = (C8351wA) this.f51298b;
                ListenableFuture listenableFuture = (ListenableFuture) this.f51299c;
                try {
                    if (listenableFuture.isCancelled()) {
                        c8351wA.f59560e = null;
                        c8351wA.cancel(false);
                    } else {
                        try {
                            try {
                                AbstractC12931rf0.m33867b(listenableFuture);
                            } catch (ExecutionException e) {
                                c8351wA.m35325i(e.getCause());
                            }
                        } catch (Throwable th) {
                            c8351wA.m35325i(th);
                        }
                    }
                    return;
                } finally {
                    c8351wA.m35324h(null);
                }
            case 6:
                ((C8351wA) this.f51298b).m35324h((AbstractC11011fs0) this.f51299c);
                return;
            case 7:
                C10987fk0.m29533F((ViewOnAttachStateChangeListenerC1210S8) this.f51298b, (LongSparseArray) this.f51299c);
                return;
            case 8:
                ((C1333U4) this.f51298b).m7224a((AppCompatActivity) this.f51299c);
                return;
            case 9:
                C11197gz2 c11197gz2 = (C11197gz2) this.f51298b;
                AppCompatActivity appCompatActivity = (AppCompatActivity) this.f51299c;
                Iterator it = ((CopyOnWriteArrayList) c11197gz2.f45979b).iterator();
                AbstractC10379bz0.m10864p(it, "iterator(...)");
                while (it.hasNext()) {
                    ((C1333U4) it.next()).m7224a(appCompatActivity);
                }
                return;
            case 10:
                DQ1 dq1 = (DQ1) this.f51298b;
                Runnable runnable = (Runnable) this.f51299c;
                dq1.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    dq1.m1509a();
                }
            case 11:
                ((AppLovinAdLoadListener) this.f51298b).adReceived((AbstractC2770b) this.f51299c);
                return;
            case 12:
                ((AppLovinAdapterAdViewListener) this.f51298b).lambda$adReceived$0((AppLovinAd) this.f51299c);
                return;
            case 13:
                ((AppLovinFullscreenActivity) this.f51298b).m11449a((Long) this.f51299c);
                return;
            case 14:
                ((AppLovinFullscreenActivity) this.f51298b).m11447a((C2739r2) this.f51299c);
                return;
            case 15:
                AppLovinMAXNativeAdView.sizeToFit((View) this.f51298b, (View) this.f51299c);
                return;
            case 16:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) ((C10251bA2) this.f51298b).f21692b)).onAudioDecoderReleased((String) this.f51299c);
                return;
            case 17:
                BannerAd.Companion.load$lambda$0((LoadListener) this.f51298b, (BannerConfiguration) this.f51299c);
                return;
            case 18:
                C3316Bb.m17848a((C3316Bb) this.f51298b, (Map) this.f51299c);
                return;
            case 19:
                BlobCollector.m16194a((ReactApplicationContext) this.f51298b, (BlobModule) this.f51299c);
                return;
            case 20:
                C3329C6.m17895a((C3329C6) this.f51298b, (C12400oN0) this.f51299c);
                return;
            case 21:
                CacheCleanupService.clearExpired$lambda$2((CacheCleanupService) this.f51298b, (AdaptyUI.MediaCacheConfiguration) this.f51299c);
                return;
            case 22:
                ComponentActivity componentActivity = (ComponentActivity) this.f51298b;
                C9741Ud1 c9741Ud1 = (C9741Ud1) this.f51299c;
                AbstractC10379bz0.m10865q(componentActivity, "this$0");
                AbstractC10379bz0.m10865q(c9741Ud1, "$dispatcher");
                componentActivity.getLifecycle().mo3078a(new C1735aB(0, c9741Ud1, componentActivity));
                return;
            case 23:
                C0145CC c0145cc = (C0145CC) this.f51298b;
                InterfaceC10998fn2 interfaceC10998fn2 = (InterfaceC10998fn2) this.f51299c;
                interfaceC10998fn2.mo5899j();
                return;
            case 24:
                List list = (List) this.f51298b;
                AbstractC7457jE abstractC7457jE = (AbstractC7457jE) this.f51299c;
                AbstractC10379bz0.m10865q(list, "$listenersList");
                AbstractC10379bz0.m10865q(abstractC7457jE, "this$0");
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((C1278TD) it2.next()).m6977a(abstractC7457jE.f49885d);
                }
                return;
            case 25:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f51298b;
                ListenableFuture listenableFuture2 = (ListenableFuture) this.f51299c;
                synchronized (constraintTrackingWorker.f21525b) {
                    try {
                        if (constraintTrackingWorker.f21526c) {
                            C12246nS1 c12246nS1 = constraintTrackingWorker.f21527d;
                            AbstractC10379bz0.m10864p(c12246nS1, "future");
                            String str = AbstractC7594lE.f51417a;
                            c12246nS1.m32702h(new C14034yP0());
                        } else {
                            constraintTrackingWorker.f21527d.m32704j(listenableFuture2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 26:
                CrossplatformUiHelper.handleDismissView$lambda$9$lambda$8((AdaptyUiActivity) this.f51298b, (CrossplatformUiHelper) this.f51299c);
                return;
            case 27:
                CrossplatformUiHelper.handleDismissOnboardingView$lambda$25$lambda$24((AdaptyUiOnboardingActivity) this.f51298b, (CrossplatformUiHelper) this.f51299c);
                return;
            case 28:
                K71 k71 = (K71) this.f51298b;
                C1507Wj c1507Wj = (C1507Wj) this.f51299c;
                C10251bA2 c10251bA2 = ((LX0) k71.f7670b).f8729F0;
                Handler handler = (Handler) c10251bA2.f21691a;
                if (handler != null) {
                    handler.post(new RunnableC1120Qj(c10251bA2, c1507Wj, i));
                    return;
                }
                return;
            default:
                C0495HS c0495hs = (C0495HS) this.f51298b;
                String str2 = (String) this.f51299c;
                PopupWindow popupWindow = (PopupWindow) c0495hs.f5795c;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    Activity m8097a = ((C9893Wz1) c0495hs.f5793a).m8097a();
                    if (m8097a == null) {
                        AbstractC13498v50.m35062h("ReactNative", "Unable to display loading message because react activity isn't available");
                        return;
                    }
                    try {
                        Rect rect = new Rect();
                        m8097a.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                        int i2 = rect.top;
                        Object systemService = m8097a.getSystemService("layout_inflater");
                        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                        View inflate = ((LayoutInflater) systemService).inflate(2131558743, (ViewGroup) null);
                        AbstractC10379bz0.m10863o(inflate, "null cannot be cast to non-null type android.widget.TextView");
                        TextView textView = (TextView) inflate;
                        textView.setText(str2);
                        PopupWindow popupWindow2 = new PopupWindow(textView, -1, -2);
                        popupWindow2.setTouchable(false);
                        popupWindow2.showAtLocation(m8097a.getWindow().getDecorView(), 0, 0, i2);
                        c0495hs.f5794b = textView;
                        c0495hs.f5795c = popupWindow2;
                        return;
                    } catch (WindowManager.BadTokenException unused) {
                        AbstractC13498v50.m35062h("ReactNative", "Unable to display loading message because react activity isn't active, message: " + str2);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ RunnableC7579l(C8351wA c8351wA, ListenableFuture listenableFuture, int i) {
        this.f51297a = 5;
        this.f51298b = c8351wA;
        this.f51299c = listenableFuture;
    }
}
