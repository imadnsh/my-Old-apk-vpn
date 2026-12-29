package com.swmansion.gesturehandler.react;

import android.view.ViewGroup;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.soloader.SoLoader;
import com.google.android.gms.ads.RequestConfiguration;
import com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC11627jg0;
import p000.AbstractC9131Iw1;
import p000.C9077Hw1;
import p000.C9185Jw1;
import p000.C9239Kw1;
import p000.C9347Mw1;
import p000.C9455Ow1;
import p000.EB1;
import p000.GD0;
import p000.InterfaceC12116mg0;
import p000.InterfaceC13840xA1;
import p000.RunnableC12416oV0;

@InterfaceC13840xA1(name = "RNGestureHandlerModule")
@Metadata(m32049d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001eH\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020*H\u0017¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000fH\u0017¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u000fH\u0017¢\u0006\u0004\b0\u0010/J\u001f\u00102\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020*H\u0017¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u0010/J\u0015\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0019¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0019¢\u0006\u0004\b:\u00109R\u0017\u0010<\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00190F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, m32050d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;", "Lcom/swmansion/gesturehandler/NativeRNGestureHandlerModuleSpec;", "Lmg0;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Ljg0;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "handlerName", "", "handlerTag", "Lcom/facebook/react/bridge/ReadableMap;", "config", "LTi2;", "createGestureHandlerHelper", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;)V", "updateGestureHandlerHelper", "(ILcom/facebook/react/bridge/ReadableMap;)V", "", "jsiPtr", "decorateRuntime", "(J)V", "viewTag", "LOw1;", "findRootHelperForViewAncestor", "(I)LOw1;", "getName", "()Ljava/lang/String;", "", "handlerTagDouble", "createGestureHandler", "(Ljava/lang/String;DLcom/facebook/react/bridge/ReadableMap;)V", "viewTagDouble", "actionTypeDouble", "attachGestureHandler", "(DDD)V", "updateGestureHandler", "(DLcom/facebook/react/bridge/ReadableMap;)V", "dropGestureHandler", "(D)V", "", "blockNativeResponder", "handleSetJSResponder", "(DZ)V", "handleClearJSResponder", "()V", "flushOperations", "newState", "setGestureHandlerState", "(II)V", "install", "()Z", "invalidate", "root", "registerRootHelper", "(LOw1;)V", "unregisterRootHelper", "LMw1;", "registry", "LMw1;", "getRegistry", "()LMw1;", "LHw1;", "eventDispatcher", "LHw1;", "LJw1;", "interactionManager", "LJw1;", "", "roots", "Ljava/util/List;", "Companion", "Kw1", "react-native-gesture-handler_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RNGestureHandlerModule extends NativeRNGestureHandlerModuleSpec implements InterfaceC12116mg0 {
    public static final C9239Kw1 Companion = new C9239Kw1();
    public static final String NAME = "RNGestureHandlerModule";
    private final C9077Hw1 eventDispatcher;
    private final C9185Jw1 interactionManager;
    private final C9347Mw1 registry;
    private final List<C9455Ow1> roots;

    public RNGestureHandlerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.registry = new C9347Mw1();
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext2, "getReactApplicationContext(...)");
        this.eventDispatcher = new C9077Hw1(reactApplicationContext2);
        this.interactionManager = new C9185Jw1();
        this.roots = new ArrayList();
    }

    private final <T extends AbstractC11627jg0> void createGestureHandlerHelper(String handlerName, int handlerTag, ReadableMap config) {
        AbstractC11188gw2 abstractC11188gw2;
        if (this.registry.m4855d(handlerTag) != null) {
            throw new IllegalStateException(GD0.m2526h(handlerTag, "Handler with tag ", " already exists. Please ensure that no Gesture instance is used across multiple GestureDetectors."));
        }
        AbstractC10379bz0.m10865q(handlerName, "handlerName");
        int i = 0;
        while (true) {
            if (i >= 9) {
                abstractC11188gw2 = null;
                break;
            }
            abstractC11188gw2 = AbstractC9131Iw1.f6722a[i];
            if (abstractC11188gw2.mo28767A().equals(handlerName)) {
                break;
            } else {
                i++;
            }
        }
        if (abstractC11188gw2 == null) {
            throw new JSApplicationIllegalArgumentException("Invalid handler name ".concat(handlerName));
        }
        AbstractC11627jg0 mo28770l = abstractC11188gw2.mo28770l(getReactApplicationContext());
        mo28770l.f50203d = handlerTag;
        mo28770l.f50192A = this.eventDispatcher;
        this.registry.m4857f(mo28770l);
        this.interactionManager.m3933a(mo28770l, config);
        abstractC11188gw2.mo28769U(mo28770l, config);
    }

    private final native void decorateRuntime(long jsiPtr);

    private final C9455Ow1 findRootHelperForViewAncestor(int viewTag) {
        C9455Ow1 c9455Ow1;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        NativeModule nativeModule = reactApplicationContext.getNativeModule((Class<NativeModule>) UIManagerModule.class);
        AbstractC10379bz0.m10862n(nativeModule);
        int resolveRootTagFromReactTag = ((UIManagerModule) nativeModule).resolveRootTagFromReactTag(viewTag);
        Object obj = null;
        if (resolveRootTagFromReactTag < 1) {
            return null;
        }
        synchronized (this.roots) {
            try {
                Iterator<T> it = this.roots.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    ViewGroup viewGroup = ((C9455Ow1) next).f11270d;
                    if ((viewGroup instanceof EB1) && ((EB1) viewGroup).getRootViewTag() == resolveRootTagFromReactTag) {
                        obj = next;
                        break;
                    }
                }
                c9455Ow1 = (C9455Ow1) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c9455Ow1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$1(RNGestureHandlerModule rNGestureHandlerModule) {
        try {
            SoLoader.m16276m("gesturehandler");
            JavaScriptContextHolder javaScriptContextHolder = rNGestureHandlerModule.getReactApplicationContext().getJavaScriptContextHolder();
            AbstractC10379bz0.m10862n(javaScriptContextHolder);
            rNGestureHandlerModule.decorateRuntime(javaScriptContextHolder.getContext());
        } catch (Exception unused) {
            AbstractC6925S.m30769z("[RNGestureHandler]", "Could not install JSI bindings.");
        }
    }

    private final <T extends AbstractC11627jg0> void updateGestureHandlerHelper(int handlerTag, ReadableMap config) {
        AbstractC11188gw2 abstractC11188gw2;
        AbstractC11627jg0 m4855d = this.registry.m4855d(handlerTag);
        if (m4855d == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 9) {
                abstractC11188gw2 = null;
                break;
            }
            abstractC11188gw2 = AbstractC9131Iw1.f6722a[i];
            if (abstractC11188gw2.mo28768F().equals(m4855d.getClass())) {
                break;
            } else {
                i++;
            }
        }
        if (abstractC11188gw2 == null) {
            return;
        }
        C9185Jw1 c9185Jw1 = this.interactionManager;
        c9185Jw1.f7521a.remove(handlerTag);
        c9185Jw1.f7522b.remove(handlerTag);
        c9185Jw1.f7523c.remove(handlerTag);
        this.interactionManager.m3933a(m4855d, config);
        abstractC11188gw2.mo28769U(m4855d, config);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void attachGestureHandler(double handlerTagDouble, double viewTagDouble, double actionTypeDouble) {
        int i = (int) handlerTagDouble;
        if (!this.registry.m4852a(i, (int) viewTagDouble, (int) actionTypeDouble)) {
            throw new JSApplicationIllegalArgumentException(GD0.m2526h(i, "Handler with tag ", " does not exists"));
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void createGestureHandler(String handlerName, double handlerTagDouble, ReadableMap config) {
        AbstractC10379bz0.m10865q(handlerName, "handlerName");
        AbstractC10379bz0.m10865q(config, "config");
        createGestureHandlerHelper(handlerName, (int) handlerTagDouble, config);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void dropGestureHandler(double handlerTagDouble) {
        int i = (int) handlerTagDouble;
        C9185Jw1 c9185Jw1 = this.interactionManager;
        c9185Jw1.f7521a.remove(i);
        c9185Jw1.f7522b.remove(i);
        c9185Jw1.f7523c.remove(i);
        this.registry.m4854c(i);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void flushOperations() {
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNGestureHandlerModule";
    }

    public final C9347Mw1 getRegistry() {
        return this.registry;
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void handleClearJSResponder() {
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void handleSetJSResponder(double viewTagDouble, boolean blockNativeResponder) {
        C9455Ow1 findRootHelperForViewAncestor = findRootHelperForViewAncestor((int) viewTagDouble);
        if (findRootHelperForViewAncestor == null || !blockNativeResponder) {
            return;
        }
        UiThreadUtil.runOnUiThread(new RunnableC12416oV0(findRootHelperForViewAncestor, 24));
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public boolean install() {
        getReactApplicationContext().runOnJSQueueThread(new RunnableC12416oV0(this, 23));
        return true;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        C9347Mw1 c9347Mw1 = this.registry;
        synchronized (c9347Mw1) {
            c9347Mw1.f9756a.clear();
            c9347Mw1.f9757b.clear();
            c9347Mw1.f9758c.clear();
        }
        C9185Jw1 c9185Jw1 = this.interactionManager;
        c9185Jw1.f7521a.clear();
        c9185Jw1.f7522b.clear();
        c9185Jw1.f7523c.clear();
        synchronized (this.roots) {
            while (!this.roots.isEmpty()) {
                this.roots.size();
                this.roots.get(0).m5451b();
                this.roots.size();
            }
        }
        super.invalidate();
    }

    public final void registerRootHelper(C9455Ow1 root) {
        AbstractC10379bz0.m10865q(root, "root");
        synchronized (this.roots) {
            this.roots.contains(root);
            this.roots.add(root);
        }
    }

    @Override // p000.InterfaceC12116mg0
    public void setGestureHandlerState(int handlerTag, int newState) {
        AbstractC11627jg0 m4855d = this.registry.m4855d(handlerTag);
        if (m4855d != null) {
            if (newState == 1) {
                m4855d.m31720m();
                return;
            }
            if (newState == 2) {
                m4855d.m31714d();
                return;
            }
            if (newState == 3) {
                m4855d.m31715e();
            } else if (newState == 4) {
                m4855d.mo4104a(true);
            } else {
                if (newState != 5) {
                    return;
                }
                m4855d.m31718k();
            }
        }
    }

    public final void unregisterRootHelper(C9455Ow1 root) {
        AbstractC10379bz0.m10865q(root, "root");
        synchronized (this.roots) {
            this.roots.remove(root);
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void updateGestureHandler(double handlerTagDouble, ReadableMap config) {
        AbstractC10379bz0.m10865q(config, "config");
        updateGestureHandlerHelper((int) handlerTagDouble, config);
    }
}
