package com.reactnativekeyboardcontroller;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.view.ReactViewManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC10853et2;
import p000.AbstractC10949fW0;
import p000.AbstractC12586pY0;
import p000.C10754eG0;
import p000.C13202tG0;
import p000.C13365uG0;
import p000.C13734wb0;
import p000.C2024cZ;
import p000.IG0;
import p000.InterfaceC13528vG0;
import p000.InterfaceC13680wB1;
import p000.RQ1;
import p000.S92;
import p000.T92;
import p000.TC1;
import p000.Un2;
import p000.ViewTreeObserverOnGlobalLayoutListenerC11505it2;

@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0012J)\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u000eJ\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\"H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R0\u0010,\u001a\u001e\u0012\f\u0012\n +*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n +*\u0004\u0018\u00010\u00000\u00000*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m32050d2 = {"Lcom/reactnativekeyboardcontroller/KeyboardControllerViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "LvG0;", "LTC1;", "<init>", "()V", "LS92;", "context", "createViewInstance", "(LS92;)LTC1;", "LTi2;", "invalidate", AdaptyUiEventListener.VIEW, "onAfterUpdateTransaction", "(LTC1;)V", "", "value", "setStatusBarTranslucent", "(LTC1;Z)V", "setNavigationBarTranslucent", "setPreserveEdgeToEdge", "setEnabled", "root", "", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(LTC1;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "synchronizeFocusedInputLayout", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "LUn2;", "getDelegate", "()LUn2;", "getName", "()Ljava/lang/String;", "LuG0;", "manager", "LuG0;", "LtG0;", "kotlin.jvm.PlatformType", "mDelegate", "LtG0;", "react-native-keyboard-controller_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class KeyboardControllerViewManager extends ReactViewManager implements InterfaceC13528vG0 {
    private final C13365uG0 manager = new C13365uG0();
    private final C13202tG0 mDelegate = new C13202tG0(this);

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        this.manager.getClass();
        return AbstractC10949fW0.m29436i0(new Pair(IG0.f6251f.f5597a, AbstractC10369bv2.m10765B("registrationName", "onKeyboardMove")), new Pair(IG0.f6252g.f5597a, AbstractC10369bv2.m10765B("registrationName", "onKeyboardMoveStart")), new Pair(IG0.f6253h.f5597a, AbstractC10369bv2.m10765B("registrationName", "onKeyboardMoveEnd")), new Pair(IG0.f6254i.f5597a, AbstractC10369bv2.m10765B("registrationName", "onKeyboardMoveInteractive")), new Pair("topFocusedInputLayoutChanged", AbstractC10369bv2.m10765B("registrationName", "onFocusedInputLayoutChanged")), new Pair("topFocusedInputTextChanged", AbstractC10369bv2.m10765B("registrationName", "onFocusedInputTextChanged")), new Pair("topFocusedInputSelectionChanged", AbstractC10369bv2.m10765B("registrationName", "onFocusedInputSelectionChanged")));
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "KeyboardControllerView";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        ViewTreeObserver viewTreeObserver;
        super.invalidate();
        C13365uG0 c13365uG0 = this.manager;
        RQ1 rq1 = c13365uG0.f58314a;
        if (rq1 != null) {
            ViewGroup viewGroup = (ViewGroup) rq1.f13112d;
            if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserverOnGlobalLayoutListenerC11505it2) rq1.f13111c);
            }
            rq1.f13112d = null;
            rq1.f13111c = null;
            RQ1.f13108e = -1;
        }
        c13365uG0.f58314a = null;
        c13365uG0.f58315b = null;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public TC1 createViewInstance2(S92 context) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        AbstractC10379bz0.m10865q(context, "context");
        C13365uG0 c13365uG0 = this.manager;
        c13365uG0.getClass();
        RQ1 rq1 = c13365uG0.f58314a;
        if (rq1 == null || c13365uG0.f58315b != context) {
            if (rq1 != null) {
                ViewGroup viewGroup = (ViewGroup) rq1.f13112d;
                if (viewGroup != null && (viewTreeObserver2 = viewGroup.getViewTreeObserver()) != null) {
                    viewTreeObserver2.removeOnGlobalLayoutListener((ViewTreeObserverOnGlobalLayoutListenerC11505it2) rq1.f13111c);
                }
                rq1.f13112d = null;
                rq1.f13111c = null;
                RQ1.f13108e = -1;
            }
            final RQ1 rq12 = new RQ1(context);
            c13365uG0.f58314a = rq12;
            if (RQ1.f13108e != context.hashCode()) {
                RQ1.f13108e = context.hashCode();
                final ViewGroup m33286n = AbstractC12586pY0.m33286n(context);
                rq12.f13112d = m33286n;
                rq12.m6396u(m33286n);
                rq12.f13111c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: it2
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        RQ1.this.m6396u(m33286n);
                    }
                };
                if (m33286n != null && (viewTreeObserver = m33286n.getViewTreeObserver()) != null) {
                    viewTreeObserver.addOnGlobalLayoutListener((ViewTreeObserverOnGlobalLayoutListenerC11505it2) rq12.f13111c);
                }
            }
            c13365uG0.f58315b = context;
        }
        return new C2024cZ(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(TC1 view) {
        Window window;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((KeyboardControllerViewManager) view);
        this.manager.getClass();
        S92 s92 = ((C2024cZ) view).f22593a;
        Activity currentActivity = s92.f13719a.getCurrentActivity();
        if (currentActivity != null) {
            AbstractC10853et2.m29216b(currentActivity.getWindow(), false);
        }
        Activity currentActivity2 = s92.f13719a.getCurrentActivity();
        if (currentActivity2 == null || (window = currentActivity2.getWindow()) == null) {
            return;
        }
        window.clearFlags(1024);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public void receiveCommand(TC1 root, String commandId, ReadableArray args) {
        AbstractC10379bz0.m10865q(root, "root");
        AbstractC10379bz0.m10865q(commandId, "commandId");
        if (commandId.equals("synchronizeFocusedInputLayout")) {
            synchronizeFocusedInputLayout(root);
        } else {
            super.receiveCommand(root, commandId, args);
        }
    }

    @Override // p000.InterfaceC13528vG0
    @InterfaceC13680wB1(name = "enabled")
    public void setEnabled(TC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        ((C2024cZ) view).setActive(value);
    }

    @Override // p000.InterfaceC13528vG0
    @InterfaceC13680wB1(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(TC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        ((C2024cZ) view).setNavigationBarTranslucent(value);
    }

    @Override // p000.InterfaceC13528vG0
    @InterfaceC13680wB1(name = "preserveEdgeToEdge")
    public void setPreserveEdgeToEdge(TC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        ((C2024cZ) view).setPreserveEdgeToEdge(value);
    }

    @Override // p000.InterfaceC13528vG0
    @InterfaceC13680wB1(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(TC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        ((C2024cZ) view).setStatusBarTranslucent(value);
    }

    @Override // p000.InterfaceC13528vG0
    public void synchronizeFocusedInputLayout(TC1 view) {
        C13734wb0 c13734wb0;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        C2024cZ c2024cZ = (C2024cZ) view;
        this.manager.getClass();
        C10754eG0 callback$react_native_keyboard_controller_release = c2024cZ.getCallback$react_native_keyboard_controller_release();
        if (callback$react_native_keyboard_controller_release != null && (c13734wb0 = callback$react_native_keyboard_controller_release.f43996p) != null) {
            c13734wb0.m35481c();
        }
        S92 reactContext = c2024cZ.getReactContext();
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        T92.m6943b(reactContext, "KeyboardController::layoutDidSynchronize", createMap);
    }
}
