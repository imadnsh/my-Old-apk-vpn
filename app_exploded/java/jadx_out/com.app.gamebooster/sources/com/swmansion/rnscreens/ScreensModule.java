package com.swmansion.rnscreens;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.C1808a;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.C11747kN1;
import p000.C12236nN1;
import p000.C12848r52;
import p000.DM1;
import p000.InterfaceC10279bN1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC7539kV;
import p000.LV1;
import p000.RM1;
import p000.SM1;
import p000.WM1;

@InterfaceC13840xA1(name = "RNSModule")
@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\rJ\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\rJ\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0016\u0010%\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, m32050d2 = {"Lcom/swmansion/rnscreens/ScreensModule;", "Lcom/swmansion/rnscreens/NativeScreensModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "jsiPtr", "LTi2;", "nativeInstall", "(J)V", "nativeUninstall", "()V", "setupFabric", "", "reactTag", "", "startTransition", "(Ljava/lang/Integer;)[I", "", ReactProgressBarViewManager.PROP_PROGRESS, "updateTransition", "(D)V", "", "canceled", "finishTransition", "(Ljava/lang/Integer;Z)V", "invalidate", "initialize", "", "getName", "()Ljava/lang/String;", "onHostResume", "onHostPause", "onHostDestroy", "Lcom/facebook/react/bridge/ReactApplicationContext;", "topScreenId", "I", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isActiveTransition", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/swmansion/rnscreens/NativeProxy;", "proxy", "Lcom/swmansion/rnscreens/NativeProxy;", "Companion", "nN1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreensModule extends NativeScreensModuleSpec implements LifecycleEventListener {
    public static final C12236nN1 Companion = new C12236nN1();
    public static final String NAME = "RNSModule";
    private final AtomicBoolean isActiveTransition;
    private NativeProxy proxy;
    private final ReactApplicationContext reactContext;
    private int topScreenId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreensModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.topScreenId = -1;
        this.isActiveTransition = new AtomicBoolean(false);
        try {
            System.loadLibrary("rnscreens");
            JavaScriptContextHolder javaScriptContextHolder = getReactApplicationContext().getJavaScriptContextHolder();
            if (javaScriptContextHolder != null) {
                nativeInstall(javaScriptContextHolder.getContext());
            } else {
                AbstractC6925S.m30751h("[RNScreens]", "Could not install JSI bindings.");
            }
        } catch (UnsatisfiedLinkError unused) {
            AbstractC6925S.m30769z("[RNScreens]", "Could not load RNScreens module.");
        }
    }

    @InterfaceC7539kV
    private final void finishTransition(Integer reactTag, boolean canceled) {
        UiThreadUtil.assertOnUiThread();
        if (!this.isActiveTransition.get() || reactTag == null) {
            AbstractC6925S.m30751h("[RNScreens]", "Unable to call `finishTransition` method before transition start.");
            return;
        }
        UIManager m4353I = LV1.m4353I(this.reactContext, reactTag.intValue());
        View resolveView = m4353I != null ? m4353I.resolveView(reactTag.intValue()) : null;
        if (resolveView instanceof WM1) {
            if (canceled) {
                WM1 wm1 = (WM1) resolveView;
                ArrayList arrayList = wm1.f5670a;
                if (arrayList.size() < 2) {
                    throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
                }
                C1808a m3070b = wm1.m3070b();
                RM1 rm1 = (RM1) ((SM1) AbstractC8323vk.m35196g(2, arrayList));
                rm1.getClass();
                m3070b.m9809k(rm1);
                m3070b.m9807i();
            } else {
                WM1 wm12 = (WM1) resolveView;
                DM1 topScreen = wm12.getTopScreen();
                AbstractC10379bz0.m10863o(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
                if (wm12.getContext() instanceof ReactContext) {
                    int m4349E = LV1.m4349E(wm12.getContext());
                    Context context = wm12.getContext();
                    AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    EventDispatcher m4412z = LV1.m4412z((ReactContext) context, topScreen.getId());
                    if (m4412z != null) {
                        m4412z.mo85g(new C12848r52(m4349E, topScreen.getId(), 16));
                    }
                }
            }
            this.isActiveTransition.set(false);
        }
        this.topScreenId = -1;
    }

    private final native void nativeInstall(long jsiPtr);

    private final native void nativeUninstall();

    private final void setupFabric() {
        UIManager m4351G = LV1.m4351G(this.reactContext, 2);
        AbstractC10379bz0.m10863o(m4351G, "null cannot be cast to non-null type com.facebook.react.fabric.FabricUIManager");
        FabricUIManager fabricUIManager = (FabricUIManager) m4351G;
        NativeProxy nativeProxy = this.proxy;
        if (nativeProxy != null) {
            nativeProxy.nativeAddMutationsListener(fabricUIManager);
        }
    }

    @InterfaceC7539kV
    private final int[] startTransition(Integer reactTag) {
        WM1 wm1;
        ArrayList<InterfaceC10279bN1> fragments;
        int size;
        UiThreadUtil.assertOnUiThread();
        if (this.isActiveTransition.get() || reactTag == null) {
            return new int[]{-1, -1};
        }
        this.topScreenId = -1;
        int[] iArr = {-1, -1};
        UIManager m4353I = LV1.m4353I(this.reactContext, reactTag.intValue());
        View resolveView = m4353I != null ? m4353I.resolveView(reactTag.intValue()) : null;
        if (!(resolveView instanceof WM1) || (size = (fragments = (wm1 = (WM1) resolveView).getFragments()).size()) <= 1) {
            return iArr;
        }
        this.isActiveTransition.set(true);
        ArrayList arrayList = wm1.f5670a;
        if (arrayList.size() < 2) {
            throw new RuntimeException("[RNScreens] Unable to run transition for less than 2 screens.");
        }
        C1808a m3070b = wm1.m3070b();
        DM1 topScreen = wm1.getTopScreen();
        AbstractC10379bz0.m10863o(topScreen, "null cannot be cast to non-null type com.swmansion.rnscreens.Screen");
        AbstractComponentCallbacksC1822o fragment = topScreen.getFragment();
        AbstractC10379bz0.m10863o(fragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        m3070b.m9809k(fragment);
        RM1 rm1 = (RM1) ((SM1) arrayList.get(arrayList.size() - 2));
        rm1.getClass();
        m3070b.mo9803c(wm1.getId(), rm1, null, 1);
        AbstractComponentCallbacksC1822o fragment2 = topScreen.getFragment();
        AbstractC10379bz0.m10863o(fragment2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        m3070b.mo9803c(wm1.getId(), fragment2, null, 1);
        m3070b.m9807i();
        int id = fragments.get(size - 1).getScreen().getId();
        this.topScreenId = id;
        iArr[0] = id;
        iArr[1] = fragments.get(size - 2).getScreen().getId();
        return iArr;
    }

    @InterfaceC7539kV
    private final void updateTransition(double progress) {
        UiThreadUtil.assertOnUiThread();
        int i = this.topScreenId;
        if (i == -1) {
            return;
        }
        float f = (float) progress;
        short s = (short) (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : f == 1.0f ? 2 : 3);
        EventDispatcher m4412z = LV1.m4412z(this.reactContext, i);
        if (m4412z != null) {
            m4412z.mo85g(new C11747kN1(LV1.m4349E(this.reactContext), this.topScreenId, f, true, true, s));
        }
    }

    @Override // com.swmansion.rnscreens.NativeScreensModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSModule";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        this.proxy = new NativeProxy();
        this.reactContext.addLifecycleEventListener(this);
        setupFabric();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        NativeProxy nativeProxy = this.proxy;
        if (nativeProxy != null) {
            nativeProxy.invalidateNative();
        }
        this.proxy = null;
        this.reactContext.removeLifecycleEventListener(this);
        nativeUninstall();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        NativeProxy nativeProxy = this.proxy;
        if (nativeProxy != null) {
            nativeProxy.cleanupExpiredMountingCoordinators();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        setupFabric();
    }
}
