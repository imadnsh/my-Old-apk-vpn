package com.reactnativekeyboardcontroller;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5142d;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11188gw2;
import p000.C12876rG0;
import p000.RunnableC0042Ae;
import p000.RunnableC0399G6;
import p000.RunnableC10740eA1;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010\u0011R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, m32050d2 = {"Lcom/reactnativekeyboardcontroller/KeyboardControllerModule;", "Lcom/reactnativekeyboardcontroller/NativeKeyboardControllerSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "mReactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "", "", "getTypedExportedConstants", "()Ljava/util/Map;", "", C5126m4.a.f35779t, "LTi2;", "setInputMode", "(D)V", "setDefaultMode", "()V", "preload", "", "translucent", "setTranslucent", "(Z)V", "keepFocus", "animated", "dismiss", "(ZZ)V", "direction", "setFocusTo", "(Ljava/lang/String;)V", "viewTag", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "viewPositionInWindow", "(DLcom/facebook/react/bridge/Promise;)V", C5126m4.i.f35978m0, "addListener", "count", "removeListeners", "LrG0;", "module", "LrG0;", "react-native-keyboard-controller_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class KeyboardControllerModule extends NativeKeyboardControllerSpec {
    private final C12876rG0 module;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardControllerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "mReactContext");
        this.module = new C12876rG0(reactApplicationContext);
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void addListener(String eventName) {
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void dismiss(final boolean keepFocus, final boolean animated) {
        final C12876rG0 c12876rG0 = this.module;
        final Activity currentActivity = c12876rG0.f56033a.getCurrentActivity();
        WeakReference weakReference = AbstractC10379bz0.f22188j;
        final EditText editText = weakReference != null ? (EditText) weakReference.get() : null;
        if (editText != null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: oG0
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v5, types: [qG0] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i = Build.VERSION.SDK_INT;
                    final EditText editText2 = editText;
                    final boolean z = keepFocus;
                    if (i >= 30 && !animated) {
                        c12876rG0.f56035c.m31464G(editText2, new Function1() { // from class: qG0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                C13953xt2 c13953xt2 = (C13953xt2) obj;
                                AbstractC10379bz0.m10865q(c13953xt2, "insetsController");
                                c13953xt2.m35891a(false);
                                boolean z2 = z;
                                EditText editText3 = editText2;
                                editText3.post(new RunnableC7710n(z2, editText3, 4));
                                return Ti2.f14964a;
                            }
                        });
                        return;
                    }
                    Activity activity = currentActivity;
                    Object systemService = activity != null ? activity.getSystemService("input_method") : null;
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                    }
                    if (z) {
                        return;
                    }
                    editText2.clearFocus();
                }
            });
        }
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeKeyboardControllerSpec.NAME;
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public Map<String, Object> getTypedExportedConstants() {
        this.module.getClass();
        return AbstractC10949fW0.m29439l0(new Pair("keyboardBorderRadius", 0));
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void preload() {
        this.module.getClass();
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void removeListeners(double count) {
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setDefaultMode() {
        C12876rG0 c12876rG0 = this.module;
        UiThreadUtil.runOnUiThread(new RunnableC0042Ae(c12876rG0, c12876rG0.f56036d, 6));
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setFocusTo(String direction) {
        AbstractC10379bz0.m10865q(direction, "direction");
        this.module.getClass();
        if (direction.equals("current")) {
            UiThreadUtil.runOnUiThread(new RunnableC0399G6(5));
            return;
        }
        WeakReference weakReference = AbstractC10379bz0.f22188j;
        EditText editText = weakReference != null ? (EditText) weakReference.get() : null;
        if (editText != null) {
            UiThreadUtil.runOnUiThread(new RunnableC10740eA1(direction.equals(C5142d.f36182D) ? AbstractC11188gw2.m29912p(1, editText) : AbstractC11188gw2.m29912p(-1, editText), 28));
        }
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setInputMode(double mode) {
        C12876rG0 c12876rG0 = this.module;
        c12876rG0.getClass();
        UiThreadUtil.runOnUiThread(new RunnableC0042Ae(c12876rG0, (int) mode, 6));
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void setTranslucent(boolean translucent) {
        this.module.getClass();
    }

    @Override // com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec
    public void viewPositionInWindow(final double viewTag, final Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        final C12876rG0 c12876rG0 = this.module;
        c12876rG0.getClass();
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: pG0
            @Override // java.lang.Runnable
            public final void run() {
                C12876rG0 c12876rG02 = C12876rG0.this;
                double d = viewTag;
                View view = null;
                try {
                    UIManager uIManager = c12876rG02.f56034b;
                    if (uIManager != null) {
                        view = uIManager.resolveView((int) d);
                    }
                } catch (IllegalViewOperationException unused) {
                    int i = AbstractC13039sG0.f56837a;
                    AbstractC10379bz0.m10865q("Could not resolve view for tag " + ((int) d), "message");
                }
                Promise promise2 = promise;
                if (view == null) {
                    promise2.reject("E_VIEW_NOT_FOUND", "Could not find view for tag");
                    return;
                }
                view.getLocationOnScreen(new int[2]);
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putDouble("x", AbstractC13032sC2.m34148B(r1[0]));
                createMap.putDouble("y", AbstractC13032sC2.m34148B(r1[1]));
                createMap.putDouble("width", AbstractC13032sC2.m34148B(view.getWidth()));
                createMap.putDouble("height", AbstractC13032sC2.m34148B(view.getHeight()));
                promise2.resolve(createMap);
            }
        });
    }
}
