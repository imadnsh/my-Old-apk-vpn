package com.airbnb.android.react.lottie;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.airbnb.android.react.lottie.LottieAnimationViewManager;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.C10093aC1;
import p000.C11923lU0;
import p000.C12249nU0;
import p000.C12848r52;
import p000.C13082sb0;
import p000.C13230tU0;
import p000.C13393uU0;
import p000.C7720n9;
import p000.InterfaceC12904rU0;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.LV1;
import p000.MU0;
import p000.OG1;
import p000.RunnableC12414oU0;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = "LottieAnimationView")
@Metadata(m32049d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010\u0019J\u0017\u0010&\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0019J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010\u0019J!\u0010)\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b)\u0010*J!\u0010,\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010+\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b,\u0010*J!\u0010.\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b.\u0010*J!\u0010/\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010-\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b/\u0010*J\u001f\u00102\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00101\u001a\u000200H\u0017¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b5\u0010*J!\u00107\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b7\u0010*J\u001f\u0010:\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00109\u001a\u000208H\u0017¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<H\u0017¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010@\u001a\u000200H\u0017¢\u0006\u0004\bA\u00103J\u001f\u0010C\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010B\u001a\u000200H\u0017¢\u0006\u0004\bC\u00103J!\u0010E\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010D\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\bE\u0010*J\u001f\u0010G\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010F\u001a\u000200H\u0017¢\u0006\u0004\bG\u00103J\u001f\u0010I\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010H\u001a\u000200H\u0017¢\u0006\u0004\bI\u00103J\u001f\u0010K\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010J\u001a\u000200H\u0017¢\u0006\u0004\bK\u00103J!\u0010M\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bM\u0010NJ!\u0010P\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010O\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bP\u0010NJ#\u0010R\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bR\u0010NJ!\u0010T\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010Q\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020V2\u0006\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\bW\u0010XR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020V0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006^"}, m32050d2 = {"Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LlU0;", "LrU0;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LlU0;", "", "getExportedCustomDirectEventTypeConstants", AdaptyUiEventListener.VIEW, "LTi2;", "onAfterUpdateTransaction", "(LlU0;)V", "root", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(LlU0;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "", "startFrame", "endFrame", "play", "(LlU0;II)V", "reset", "pause", "resume", "name", "setSourceName", "(LlU0;Ljava/lang/String;)V", "json", "setSourceJson", "urlString", "setSourceURL", "setSourceDotLottieURI", "", "cacheComposition", "setCacheComposition", "(LlU0;Z)V", "resizeMode", "setResizeMode", "renderMode", "setRenderMode", "", ReactProgressBarViewManager.PROP_PROGRESS, "setProgress", "(LlU0;F)V", "", "speed", "setSpeed", "(LlU0;D)V", "loop", "setLoop", "autoPlay", "setAutoPlay", "imageAssetsFolder", "setImageAssetsFolder", "enableMergePaths", "setEnableMergePathsAndroidForKitKatAndAbove", "enableSafeMode", "setEnableSafeModeAndroid", "hardwareAccelerationAndroid", "setHardwareAccelerationAndroid", "colorFilters", "setColorFilters", "(LlU0;Lcom/facebook/react/bridge/ReadableArray;)V", "textFilters", "setTextFiltersAndroid", "value", "setTextFiltersIOS", "Lcom/facebook/react/bridge/ReadableMap;", "setDummy", "(LlU0;Lcom/facebook/react/bridge/ReadableMap;)V", "LtU0;", "getOrCreatePropertyManager", "(LlU0;)LtU0;", "Ljava/util/WeakHashMap;", "propManagersMap", "Ljava/util/WeakHashMap;", "delegate", "LUn2;", "lottie-react-native_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LottieAnimationViewManager extends SimpleViewManager<C11923lU0> implements InterfaceC12904rU0 {
    private final WeakHashMap<C11923lU0, C13230tU0> propManagersMap = new WeakHashMap<>();
    private final Un2 delegate = new C7720n9(this, 7);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(C11923lU0 c11923lU0, Throwable th) {
        AbstractC10379bz0.m10862n(th);
        AbstractC10379bz0.m10865q(c11923lU0, AdaptyUiEventListener.VIEW);
        Context context = c11923lU0.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        S92 s92 = (S92) context;
        EventDispatcher m4412z = LV1.m4412z(s92, c11923lU0.getId());
        if (m4412z != null) {
            m4412z.mo85g(new C13082sb0(s92.f13720b, c11923lU0.getId(), 2, th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$1(C11923lU0 c11923lU0, C13393uU0 c13393uU0) {
        AbstractC10379bz0.m10865q(c11923lU0, AdaptyUiEventListener.VIEW);
        Context context = c11923lU0.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        S92 s92 = (S92) context;
        EventDispatcher m4412z = LV1.m4412z(s92, c11923lU0.getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(s92.f13720b, c11923lU0.getId(), 11));
        }
    }

    private final C13230tU0 getOrCreatePropertyManager(C11923lU0 view) {
        C13230tU0 c13230tU0 = this.propManagersMap.get(view);
        if (c13230tU0 != null) {
            return c13230tU0;
        }
        C13230tU0 c13230tU02 = new C13230tU0(view);
        this.propManagersMap.put(view, c13230tU02);
        return c13230tU02;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C11923lU0 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        final C11923lU0 c11923lU0 = new C11923lU0(context);
        c11923lU0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        c11923lU0.setFailureListener(new MU0() { // from class: mU0
            @Override // p000.MU0
            public final void onResult(Object obj) {
                LottieAnimationViewManager.createViewInstance$lambda$0(C11923lU0.this, (Throwable) obj);
            }
        });
        C12249nU0 c12249nU0 = new C12249nU0(c11923lU0);
        C13393uU0 composition = c11923lU0.getComposition();
        if (composition != null) {
            createViewInstance$lambda$1(c11923lU0, composition);
        }
        c11923lU0.f51604o.add(c12249nU0);
        c11923lU0.f51597h.f6400b.addListener(new C10093aC1(c11923lU0, 2));
        return c11923lU0;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10369bv2.m10766C("topAnimationFinish", AbstractC10369bv2.m10765B("registrationName", "onAnimationFinish"), "topAnimationFailure", AbstractC10369bv2.m10765B("registrationName", "onAnimationFailure"), "topAnimationLoaded", AbstractC10369bv2.m10765B("registrationName", "onAnimationLoaded"));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("VERSION", 1);
        return hashMap;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "LottieAnimationView";
    }

    @Override // p000.InterfaceC12904rU0
    public void setDummy(C11923lU0 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C11923lU0 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((LottieAnimationViewManager) view);
        getOrCreatePropertyManager(view).m34646a();
    }

    @Override // p000.InterfaceC12904rU0
    public void pause(C11923lU0 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        new Handler(Looper.getMainLooper()).post(new RunnableC12414oU0(view, 2));
    }

    @Override // p000.InterfaceC12904rU0
    public void play(final C11923lU0 view, final int startFrame, final int endFrame) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        final boolean z = (startFrame == -1 || endFrame == -1) ? false : true;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: pU0
            @Override // java.lang.Runnable
            public final void run() {
                C11923lU0 c11923lU0 = view;
                IU0 iu0 = c11923lU0.f51597h;
                boolean z2 = z;
                if (z2) {
                    int i = startFrame;
                    int i2 = endFrame;
                    if (i > i2) {
                        iu0.m3575s(i2, i);
                        if (c11923lU0.getSpeed() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            SU0 su0 = iu0.f6400b;
                            su0.f13913d = -su0.f13913d;
                        }
                    } else {
                        iu0.m3575s(i, i2);
                        if (c11923lU0.getSpeed() < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            SU0 su02 = iu0.f6400b;
                            su02.f13913d = -su02.f13913d;
                        }
                    }
                } else {
                    C13393uU0 composition = c11923lU0.getComposition();
                    Integer valueOf = composition != null ? Integer.valueOf((int) composition.f58477l) : null;
                    C13393uU0 composition2 = c11923lU0.getComposition();
                    Integer valueOf2 = composition2 != null ? Integer.valueOf((int) composition2.f58478m) : null;
                    int minFrame = (int) c11923lU0.getMinFrame();
                    int maxFrame = (int) c11923lU0.getMaxFrame();
                    if (valueOf != null && valueOf2 != null && (minFrame != valueOf.intValue() || maxFrame != valueOf2.intValue())) {
                        iu0.m3575s(valueOf.intValue(), valueOf2.intValue());
                    }
                }
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                if (!c11923lU0.isAttachedToWindow()) {
                    c11923lU0.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC12741qU0(c11923lU0, z2));
                } else if (z2) {
                    c11923lU0.m32226e();
                } else {
                    c11923lU0.f51603n.add(EnumC11597jU0.f50028f);
                    iu0.m3571o();
                }
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C11923lU0 root, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(root, "root");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        Un2 un2 = this.delegate;
        un2.getClass();
        if (args == null) {
            throw new IllegalStateException("Required value was null.");
        }
        un2.mo6D(root, commandId, args);
    }

    @Override // p000.InterfaceC12904rU0
    public void reset(C11923lU0 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        new Handler(Looper.getMainLooper()).post(new RunnableC12414oU0(view, 0));
    }

    @Override // p000.InterfaceC12904rU0
    public void resume(C11923lU0 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        new Handler(Looper.getMainLooper()).post(new RunnableC12414oU0(view, 1));
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "autoPlay")
    public void setAutoPlay(C11923lU0 view, boolean autoPlay) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57775q = Boolean.valueOf(autoPlay);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "cacheComposition")
    public void setCacheComposition(C11923lU0 view, boolean cacheComposition) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setCacheComposition(cacheComposition);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "colorFilters")
    public void setColorFilters(C11923lU0 view, ReadableArray colorFilters) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57766h = colorFilters;
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "enableMergePathsAndroidForKitKatAndAbove")
    public void setEnableMergePathsAndroidForKitKatAndAbove(C11923lU0 view, boolean enableMergePaths) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57764f = Boolean.valueOf(enableMergePaths);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "enableSafeModeAndroid")
    public void setEnableSafeModeAndroid(C11923lU0 view, boolean enableSafeMode) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57765g = Boolean.valueOf(enableSafeMode);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "hardwareAccelerationAndroid")
    public void setHardwareAccelerationAndroid(C11923lU0 view, boolean hardwareAccelerationAndroid) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57769k = hardwareAccelerationAndroid ? 2 : 1;
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "imageAssetsFolder")
    public void setImageAssetsFolder(C11923lU0 view, String imageAssetsFolder) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57763e = imageAssetsFolder;
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "loop")
    public void setLoop(C11923lU0 view, boolean loop) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57774p = Boolean.valueOf(loop);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = ReactProgressBarViewManager.PROP_PROGRESS)
    public void setProgress(C11923lU0 view, float progress) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57773o = Float.valueOf(progress);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "renderMode")
    public void setRenderMode(C11923lU0 view, String renderMode) {
        OG1 og1;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        if (renderMode != null) {
            int hashCode = renderMode.hashCode();
            if (hashCode != 165298699) {
                if (hashCode != 899536360) {
                    if (hashCode == 2101957031 && renderMode.equals("SOFTWARE")) {
                        og1 = OG1.f10784c;
                    }
                } else if (renderMode.equals("HARDWARE")) {
                    og1 = OG1.f10783b;
                }
            } else if (renderMode.equals("AUTOMATIC")) {
                og1 = OG1.f10782a;
            }
            orCreatePropertyManager.f57768j = og1;
        }
        og1 = null;
        orCreatePropertyManager.f57768j = og1;
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "resizeMode")
    public void setResizeMode(C11923lU0 view, String resizeMode) {
        ImageView.ScaleType scaleType;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        if (resizeMode != null) {
            int hashCode = resizeMode.hashCode();
            if (hashCode != -1364013995) {
                if (hashCode != 94852023) {
                    if (hashCode == 951526612 && resizeMode.equals("contain")) {
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    }
                } else if (resizeMode.equals("cover")) {
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
            } else if (resizeMode.equals("center")) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            }
            orCreatePropertyManager.f57762d = scaleType;
        }
        scaleType = null;
        orCreatePropertyManager.f57762d = scaleType;
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "sourceDotLottieURI")
    public void setSourceDotLottieURI(C11923lU0 view, String urlString) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57772n = urlString;
        orCreatePropertyManager.m34646a();
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "sourceJson")
    public void setSourceJson(C11923lU0 view, String json) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57770l = json;
        orCreatePropertyManager.m34646a();
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "sourceName")
    public void setSourceName(C11923lU0 view, String name) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        if (name != null && !AbstractC13814x12.m35631y0(name, ".", false)) {
            name = name.concat(".json");
        }
        orCreatePropertyManager.f57761c = name;
        orCreatePropertyManager.f57760b = true;
        orCreatePropertyManager.m34646a();
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "sourceURL")
    public void setSourceURL(C11923lU0 view, String urlString) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57771m = urlString;
        orCreatePropertyManager.m34646a();
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "speed")
    public void setSpeed(C11923lU0 view, double speed) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57776r = Float.valueOf((float) speed);
    }

    @Override // p000.InterfaceC12904rU0
    @InterfaceC13680wB1(name = "textFiltersAndroid")
    public void setTextFiltersAndroid(C11923lU0 view, ReadableArray textFilters) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C13230tU0 orCreatePropertyManager = getOrCreatePropertyManager(view);
        AbstractC10379bz0.m10865q(orCreatePropertyManager, "viewManager");
        orCreatePropertyManager.f57767i = textFilters;
    }

    @Override // p000.InterfaceC12904rU0
    public void setTextFiltersIOS(C11923lU0 view, ReadableArray value) {
    }
}
