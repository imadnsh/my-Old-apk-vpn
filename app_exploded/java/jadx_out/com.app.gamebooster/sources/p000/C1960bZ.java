package p000;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.lugg.RNCConfig.NativeConfigModuleSpec;
import com.lugg.RNCConfig.RNCConfigModule;
import com.margelo.nitro.NitroModules;
import com.reactnativekeyboardcontroller.ClippingScrollViewDecoratorViewManager;
import com.reactnativekeyboardcontroller.KeyboardBackgroundViewManager;
import com.reactnativekeyboardcontroller.KeyboardControllerModule;
import com.reactnativekeyboardcontroller.KeyboardControllerViewManager;
import com.reactnativekeyboardcontroller.KeyboardGestureAreaViewManager;
import com.reactnativekeyboardcontroller.KeyboardToolbarGroupViewManager;
import com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec;
import com.reactnativekeyboardcontroller.OverKeyboardViewManager;
import com.reactnativekeyboardcontroller.StatusBarManagerCompatModule;
import com.swmansion.rnscreens.ModalScreenViewManager;
import com.swmansion.rnscreens.ScreenContainerViewManager;
import com.swmansion.rnscreens.ScreenContentWrapperManager;
import com.swmansion.rnscreens.ScreenFooterManager;
import com.swmansion.rnscreens.ScreenStackHeaderConfigViewManager;
import com.swmansion.rnscreens.ScreenStackHeaderSubviewManager;
import com.swmansion.rnscreens.ScreenStackViewManager;
import com.swmansion.rnscreens.ScreenViewManager;
import com.swmansion.rnscreens.ScreensModule;
import com.swmansion.rnscreens.SearchBarManager;
import com.swmansion.rnscreens.gamma.stack.host.StackHostViewManager;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenViewManager;
import com.swmansion.rnscreens.gamma.tabs.TabsHostViewManager;
import com.swmansion.rnscreens.gamma.tabs.TabsScreenViewManager;
import com.swmansion.rnscreens.safearea.SafeAreaViewManager;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import com.th3rdwave.safeareacontext.SafeAreaContextModule;
import com.th3rdwave.safeareacontext.SafeAreaProviderManager;
import com.zoontek.rnedgetoedge.EdgeToEdgeModule;
import com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* renamed from: bZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1960bZ extends AbstractC0515Hm {

    /* renamed from: a */
    public final /* synthetic */ int f21854a;

    public /* synthetic */ C1960bZ(int i) {
        this.f21854a = i;
    }

    @Override // p000.AbstractC0515Hm, p000.InterfaceC12047mB1
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        switch (this.f21854a) {
            case 1:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                return Uv2.m7484S(new KeyboardControllerViewManager(), new KeyboardGestureAreaViewManager(), new OverKeyboardViewManager(), new KeyboardBackgroundViewManager(), new ClippingScrollViewDecoratorViewManager(), new KeyboardToolbarGroupViewManager());
            case 2:
            case 3:
            default:
                return super.createViewManagers(reactApplicationContext);
            case 4:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                ScreenDummyLayoutHelper screenDummyLayoutHelper = new ScreenDummyLayoutHelper();
                screenDummyLayoutHelper.f41333g = C0797Ls.f8985c;
                screenDummyLayoutHelper.f41334h = new WeakReference(reactApplicationContext);
                try {
                    System.loadLibrary("react_codegen_rnscreens");
                } catch (UnsatisfiedLinkError unused) {
                    AbstractC6925S.m30769z("ScreenDummyLayoutHelper", "[RNScreens] Failed to load react_codegen_rnscreens library.");
                }
                ScreenDummyLayoutHelper.f41326k = new WeakReference(screenDummyLayoutHelper);
                if (!reactApplicationContext.hasCurrentActivity() || !screenDummyLayoutHelper.m27100b(reactApplicationContext)) {
                    reactApplicationContext.addLifecycleEventListener(screenDummyLayoutHelper);
                }
                LifecycleEventListener lifecycleEventListener = C9994Yw0.f18916a;
                if (C9994Yw0.f18920e) {
                    AbstractC6925S.m30769z("[RNScreens]", "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues");
                }
                C9994Yw0.f18920e = true;
                reactApplicationContext.addLifecycleEventListener(lifecycleEventListener);
                return Uv2.m7484S(new ScreenContainerViewManager(), new ScreenViewManager(), new ModalScreenViewManager(), new ScreenStackViewManager(), new ScreenStackHeaderConfigViewManager(), new ScreenStackHeaderSubviewManager(), new SearchBarManager(), new ScreenFooterManager(), new ScreenContentWrapperManager(), new TabsHostViewManager(), new TabsScreenViewManager(), new SafeAreaViewManager(), new StackHostViewManager(), new StackScreenViewManager());
            case 5:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                return Uv2.m7484S(new SafeAreaProviderManager(), new com.th3rdwave.safeareacontext.SafeAreaViewManager());
        }
    }

    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        switch (this.f21854a) {
            case 0:
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                if (str.equals(NativeEdgeToEdgeModuleSpec.NAME)) {
                    return new EdgeToEdgeModule(reactApplicationContext);
                }
                return null;
            case 1:
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                if (str.equals(NativeKeyboardControllerSpec.NAME)) {
                    return new KeyboardControllerModule(reactApplicationContext);
                }
                if (str.equals("StatusBarManager")) {
                    return new StatusBarManagerCompatModule(reactApplicationContext);
                }
                return null;
            case 2:
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                if (str.equals("NitroModules")) {
                    return new NitroModules(reactApplicationContext);
                }
                return null;
            case 3:
                if (str.equals(NativeConfigModuleSpec.NAME)) {
                    return new RNCConfigModule(reactApplicationContext);
                }
                return null;
            case 4:
                AbstractC10379bz0.m10865q(str, "s");
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactApplicationContext");
                if (str.equals("RNSModule")) {
                    return new ScreensModule(reactApplicationContext);
                }
                return null;
            default:
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                if (str.equals("RNCSafeAreaContext")) {
                    return new SafeAreaContextModule(reactApplicationContext);
                }
                return null;
        }
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        switch (this.f21854a) {
            case 0:
                return new C0177Cg(2);
            case 1:
                return new C0177Cg(5);
            case 2:
                return new C0177Cg(7);
            case 3:
                return new C11187gw1(0);
            case 4:
                return new C0177Cg(11);
            default:
                HashMap hashMap = new HashMap();
                Class cls = new Class[]{SafeAreaContextModule.class}[0];
                InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class);
                if (interfaceC13840xA1 != null) {
                    hashMap.put(interfaceC13840xA1.name(), new ReactModuleInfo(interfaceC13840xA1.name(), cls.getName(), true, interfaceC13840xA1.needsEagerInit(), interfaceC13840xA1.isCxxModule(), true));
                }
                return new C1541XF(0, hashMap);
        }
    }
}
