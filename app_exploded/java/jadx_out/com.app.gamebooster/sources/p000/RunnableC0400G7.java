package p000;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Pair;
import android.view.ActionMode;
import android.view.AttachedSurfaceControl;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.C1806E;
import androidx.fragment.app.C1810c;
import androidx.fragment.app.C1814g;
import androidx.media3.common.Format;
import androidx.media3.common.Player;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.C1884n;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.applovin.impl.C2586g3;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.reactnative.AppLovinMAXAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.app.gamebooster.turbomodule.apkupdater.NativeApkUpdaterModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.dialog.DialogModule;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.ironsource.C3427He;
import com.ironsource.C3442Ib;
import com.ironsource.C5399w5;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.reactnativepagerview.PagerViewViewManager;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.C6362u;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* renamed from: G7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0400G7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f4780a;

    /* renamed from: b */
    public final /* synthetic */ Object f4781b;

    /* renamed from: c */
    public final /* synthetic */ Object f4782c;

    /* renamed from: d */
    public final /* synthetic */ Object f4783d;

    public /* synthetic */ RunnableC0400G7(C0093BP c0093bp, C1572Xk c1572Xk, C12732qP1 c12732qP1, C0853Mk c0853Mk) {
        this.f4780a = 10;
        this.f4781b = c0093bp;
        this.f4782c = c1572Xk;
        this.f4783d = c0853Mk;
    }

    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Object, sX] */
    /* JADX WARN: Type inference failed for: r1v61, types: [java.lang.Object, xY0] */
    @Override // java.lang.Runnable
    public final void run() {
        int incrementAndGet;
        AttachedSurfaceControl rootSurfaceControl;
        boolean add;
        switch (this.f4780a) {
            case 0:
                AnalyticsClient.m27568b((Sdk.SDKError.Reason) this.f4781b, (String) this.f4782c, (C6362u) this.f4783d);
                return;
            case 1:
                C1627Ya c1627Ya = (C1627Ya) this.f4781b;
                C1428Va c1428Va = (C1428Va) this.f4782c;
                C1497Wa c1497Wa = (C1497Wa) this.f4783d;
                ActionMode startActionMode = c1627Ya.f18669a.startActionMode(new ActionModeCallbackC13673w90(c1428Va), 1);
                AbstractC10379bz0.m10859k(c1627Ya.f18676h, startActionMode);
                if (startActionMode == null) {
                    c1497Wa.close();
                    return;
                }
                return;
            case 2:
                ((AppLovinAdServiceImpl) this.f4781b).m14172a((AppLovinAdLoadListener) this.f4782c, (AppLovinAd) this.f4783d);
                return;
            case 3:
                ((AppLovinAdServiceImpl) this.f4781b).m14166a((AppLovinError) this.f4782c, (AppLovinAdLoadListener) this.f4783d);
                return;
            case 4:
                ((AppLovinMAXAdView) this.f4781b).lambda$maybeAttachAdView$2((String) this.f4782c, (MaxAdFormat) this.f4783d);
                return;
            case 5:
                ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f4781b;
                Runnable runnable = (Runnable) this.f4782c;
                ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a2 = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f4783d;
                ViewTreeObserverOnGlobalLayoutListenerC5477a.a aVar = ViewTreeObserverOnGlobalLayoutListenerC5477a.f38462m;
                AbstractC10379bz0.m10865q(viewTreeObserverOnGlobalLayoutListenerC5477a, "$self");
                AbstractC10379bz0.m10865q(runnable, "$runnable");
                AbstractC10379bz0.m10865q(viewTreeObserverOnGlobalLayoutListenerC5477a2, "this$0");
                viewTreeObserverOnGlobalLayoutListenerC5477a.m24991a(new C7625lh(viewTreeObserverOnGlobalLayoutListenerC5477a, runnable, viewTreeObserverOnGlobalLayoutListenerC5477a2));
                return;
            case 6:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) ((C10251bA2) this.f4781b).f21692b)).onAudioInputFormatChanged((Format) this.f4782c, (C0762LM) this.f4783d);
                return;
            case 7:
                C7841or c7841or = (C7841or) this.f4781b;
                InterfaceC0993Os interfaceC0993Os = (InterfaceC0993Os) this.f4782c;
                F00 f00 = (F00) this.f4783d;
                C13893xZ1 c13893xZ1 = c7841or.f54317g;
                AbstractC10379bz0.m10865q(interfaceC0993Os, "$key");
                try {
                    c7841or.m33091e(interfaceC0993Os, f00);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AbstractC10379bz0.m10862n(f00);
                        c13893xZ1.m35807X(interfaceC0993Os, f00);
                        f00.close();
                    }
                }
            case 8:
                ((InterfaceC10998fn2) this.f4782c).mo5898i(new VideoSink$VideoSinkException((VideoFrameProcessingException) this.f4783d, (Format) Assertions.checkStateNotNull(((C0145CC) this.f4781b).f1712f)));
                return;
            case 9:
                ((BiConsumer) this.f4781b).accept((String) this.f4782c, (ConfigContainer) this.f4783d);
                return;
            case 10:
                C0093BP c0093bp = (C0093BP) this.f4781b;
                C1572Xk c1572Xk = (C1572Xk) this.f4782c;
                String str = c1572Xk.f17937a;
                C0853Mk c0853Mk = (C0853Mk) this.f4783d;
                c0093bp.getClass();
                Logger logger = C0093BP.f1044f;
                try {
                    InterfaceC13419ue2 m28631a = c0093bp.f1047c.m28631a(str);
                    if (m28631a == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        new IllegalArgumentException(str2);
                    } else {
                        ((AK1) c0093bp.f1049e).m154p(new C1531X5(c0093bp, c1572Xk, ((C1195Ru) m28631a).m6498a(c0853Mk), 3));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 11:
                ViewGroup viewGroup = (ViewGroup) this.f4781b;
                View view = (View) this.f4782c;
                C1810c c1810c = (C1810c) this.f4783d;
                AbstractC10379bz0.m10865q(viewGroup, "$container");
                AbstractC10379bz0.m10865q(c1810c, "this$0");
                viewGroup.endViewTransition(view);
                c1810c.f20981c.f20987a.m9795c(c1810c);
                return;
            case 12:
                C1806E c1806e = (C1806E) this.f4781b;
                C1806E c1806e2 = (C1806E) this.f4782c;
                C1814g c1814g = (C1814g) this.f4783d;
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e.f20950c;
                AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o2 = c1806e2.f20950c;
                boolean z = c1814g.f21000o;
                C8822Dd0 c8822Dd0 = AbstractC14065yd0.f61304a;
                AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, "inFragment");
                AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o2, "outFragment");
                if (z) {
                    abstractComponentCallbacksC1822o2.getEnterTransitionCallback();
                    return;
                } else {
                    abstractComponentCallbacksC1822o.getEnterTransitionCallback();
                    return;
                }
            case 13:
                DialogModule.showAlert$lambda$0((C0097BT) this.f4781b, (Bundle) this.f4782c, (Callback) this.f4783d);
                return;
            case 14:
                C8030rX c8030rX = (C8030rX) this.f4781b;
                this.f4782c.mo7126b(c8030rX.f56191a, c8030rX.f56192b, (Exception) this.f4783d);
                return;
            case 15:
                Ez2 ez2 = (Ez2) this.f4781b;
                AbstractC10369bv2 abstractC10369bv2 = (AbstractC10369bv2) this.f4782c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f4783d;
                try {
                    C9789Vb0 m9130C = AbstractC10075a61.m9130C(ez2.f3891a);
                    if (m9130C == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C9735Ub0 c9735Ub0 = (C9735Ub0) ((InterfaceC0907NZ) m9130C.f57988b);
                    synchronized (c9735Ub0.f15587d) {
                        c9735Ub0.f15589f = threadPoolExecutor;
                    }
                    ((InterfaceC0907NZ) m9130C.f57988b).mo2046a(new C1104QZ(abstractC10369bv2, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    abstractC10369bv2.mo3832E(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 16:
                ((EnhancedIntentService) this.f4781b).lambda$processIntent$0((Intent) this.f4782c, (TaskCompletionSource) this.f4783d);
                return;
            case 17:
                C9428Oj0 c9428Oj0 = (C9428Oj0) this.f4781b;
                C9320Mj0 c9320Mj0 = (C9320Mj0) this.f4782c;
                AbstractServiceC9590Rj0 abstractServiceC9590Rj0 = (AbstractServiceC9590Rj0) this.f4783d;
                synchronized (c9428Oj0) {
                    incrementAndGet = c9428Oj0.f11076c.incrementAndGet();
                    c9428Oj0.m5320c(c9320Mj0, incrementAndGet);
                }
                abstractServiceC9590Rj0.f13306a.add(Integer.valueOf(incrementAndGet));
                return;
            case 18:
                C3442Ib.a.m18643a(null, (C3427He) this.f4781b, (Context) this.f4782c, (C5399w5) this.f4783d, null);
                return;
            case 19:
                ImageViewUtils.m15077a((C2782l) this.f4781b, (Bitmap) this.f4782c, (ImageView) this.f4783d);
                return;
            case 20:
                ((MaxAdViewImpl) this.f4781b).m13129a((AbstractC2671a.a) this.f4782c, (EnumC2602i) this.f4783d);
                return;
            case 21:
                ((MaxFullscreenAdImpl.C2663b) this.f4781b).m13220a((C2586g3) this.f4782c, (MaxAd) this.f4783d);
                return;
            case 22:
                ((MaxFullscreenAdImpl.C2663b) this.f4781b).m13224a((String) this.f4782c, (MaxError) this.f4783d);
                return;
            case 23:
                C1884n c1884n = (C1884n) this.f4781b;
                C11500is0 c11500is0 = (C11500is0) this.f4782c;
                C12912rY0 c12912rY0 = (C12912rY0) this.f4783d;
                InterfaceC0601J7 interfaceC0601J7 = c1884n.f21246c;
                C11081gG1 m31341g = c11500is0.m31341g();
                C1483WM c1483wm = (C1483WM) interfaceC0601J7;
                C1414VM c1414vm = c1483wm.f16870d;
                Player player = (Player) Assertions.checkNotNull(c1483wm.f16873g);
                c1414vm.getClass();
                c1414vm.f16217b = AbstractC12315ns0.m32843q(m31341g);
                if (!m31341g.isEmpty()) {
                    c1414vm.f16220e = (C12912rY0) m31341g.get(0);
                    c1414vm.f16221f = (C12912rY0) Assertions.checkNotNull(c12912rY0);
                }
                if (c1414vm.f16219d == null) {
                    c1414vm.f16219d = C1414VM.m7621b(player, c1414vm.f16217b, c1414vm.f16220e, c1414vm.f16216a);
                }
                c1414vm.m7624d(player.getCurrentTimeline());
                return;
            case 24:
                C13727wY0 c13727wY0 = (C13727wY0) this.f4781b;
                this.f4782c.mo7146v(c13727wY0.f59768a, c13727wY0.f59769b, (C11279hY0) this.f4783d);
                return;
            case 25:
                C10251bA2 c10251bA2 = (C10251bA2) this.f4781b;
                Pair pair = (Pair) this.f4782c;
                ((C1483WM) ((GY0) c10251bA2.f21692b).f5061h).mo7126b(((Integer) pair.first).intValue(), (C12912rY0) pair.second, (Exception) this.f4783d);
                return;
            case 26:
                NativeApkUpdaterModule.installApkAndroid$lambda$8((Promise) this.f4781b, (NativeApkUpdaterModule) this.f4783d, (String) this.f4782c);
                return;
            case 27:
                PagerViewViewManager.createViewInstance$lambda$0((Go2) this.f4781b, (S92) this.f4782c, (C71) this.f4783d);
                return;
            case 28:
                C10251bA2 c10251bA22 = (C10251bA2) this.f4781b;
                String str3 = (String) this.f4782c;
                InterfaceC0030AS interfaceC0030AS = (InterfaceC0030AS) this.f4783d;
                Dialog dialog = (Dialog) c10251bA22.f21692b;
                if (dialog != null) {
                    dialog.dismiss();
                }
                Activity m8097a = ((C0162CS) c10251bA22.f21691a).f1898a.f7142b.m8097a();
                if (m8097a == null || m8097a.isFinishing()) {
                    m8097a = null;
                }
                if (m8097a == null) {
                    return;
                }
                View inflate = LayoutInflater.from(m8097a).inflate(2131559152, (ViewGroup) null);
                AbstractC10379bz0.m10864p(inflate, "inflate(...)");
                inflate.findViewById(2131361959).setOnClickListener(new ViewOnClickListenerC7924pv(interfaceC0030AS, 11));
                ((TextView) inflate.findViewById(2131361961)).setText(str3);
                Dialog dialog2 = new Dialog(m8097a, 2132017572);
                dialog2.setContentView(inflate);
                dialog2.setCancelable(false);
                c10251bA22.f21692b = dialog2;
                Window window = dialog2.getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    AbstractC10379bz0.m10864p(attributes, "getAttributes(...)");
                    attributes.dimAmount = 0.2f;
                    window.setAttributes(attributes);
                    window.addFlags(2);
                    window.setGravity(48);
                    window.setElevation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    window.setBackgroundDrawableResource(2131231286);
                }
                Dialog dialog3 = (Dialog) c10251bA22.f21692b;
                if (dialog3 != null) {
                    dialog3.show();
                    return;
                }
                return;
            default:
                C8793Cp1 c8793Cp1 = (C8793Cp1) this.f4781b;
                SurfaceView surfaceView = (SurfaceView) this.f4782c;
                Runnable runnable2 = (Runnable) this.f4783d;
                rootSurfaceControl = surfaceView.getRootSurfaceControl();
                if (rootSurfaceControl == null) {
                    return;
                }
                SurfaceSyncGroup m36125m = AbstractC14050yX0.m36125m();
                c8793Cp1.f2232a = m36125m;
                add = m36125m.add(rootSurfaceControl, new RunnableC0399G6(7));
                Assertions.checkState(add);
                runnable2.run();
                rootSurfaceControl.applyTransactionOnDraw(AbstractC9429Oj1.m5337m());
                return;
        }
    }

    public /* synthetic */ RunnableC0400G7(Promise promise, NativeApkUpdaterModule nativeApkUpdaterModule, String str) {
        this.f4780a = 26;
        this.f4781b = promise;
        this.f4783d = nativeApkUpdaterModule;
        this.f4782c = str;
    }

    public /* synthetic */ RunnableC0400G7(Object obj, Object obj2, Object obj3, int i) {
        this.f4780a = i;
        this.f4781b = obj;
        this.f4782c = obj2;
        this.f4783d = obj3;
    }
}
