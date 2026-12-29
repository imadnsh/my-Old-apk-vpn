package com.zoontek.rnedgetoedge;

import android.app.Activity;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13498v50;
import p000.AbstractC1625YY;
import p000.InterfaceC13840xA1;
import p000.RunnableC1495WY;
import p000.RunnableC1593Y3;

@InterfaceC13840xA1(name = NativeEdgeToEdgeModuleSpec.NAME)
@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\tJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m32050d2 = {"Lcom/zoontek/rnedgetoedge/EdgeToEdgeModule;", "Lcom/zoontek/rnedgetoedge/NativeEdgeToEdgeModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "LTi2;", "invalidate", "()V", "", "getName", "()Ljava/lang/String;", "onHostResume", "onHostPause", "onHostDestroy", "onColorSchemeChange", "style", "setStatusBarStyle", "(Ljava/lang/String;)V", "setNavigationBarStyle", "", "hidden", "setStatusBarHidden", "(Z)V", "setNavigationBarHidden", "react-native-edge-to-edge_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EdgeToEdgeModule extends NativeEdgeToEdgeModuleSpec implements LifecycleEventListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdgeToEdgeModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeEdgeToEdgeModuleSpec.NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void onColorSchemeChange() {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            AbstractC13498v50.m35073s("ReactNative", "RNEdgeToEdge: Ignored, current activity is null.");
        } else {
            currentActivity.runOnUiThread(new RunnableC1593Y3(currentActivity, 3));
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            AbstractC13498v50.m35073s("ReactNative", "RNEdgeToEdge: Ignored, current activity is null.");
        } else {
            currentActivity.runOnUiThread(new RunnableC1593Y3(currentActivity, 3));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setNavigationBarHidden(boolean hidden) {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            AbstractC13498v50.m35073s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            AbstractC1625YY.f18656c = hidden;
            currentActivity.runOnUiThread(new RunnableC1593Y3(currentActivity, 1));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setNavigationBarStyle(String style) {
        Activity currentActivity;
        AbstractC10379bz0.m10865q(style, "style");
        LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            AbstractC13498v50.m35073s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            if (AbstractC1625YY.m8635c(currentActivity, 2130969093)) {
                return;
            }
            currentActivity.runOnUiThread(new RunnableC1495WY(currentActivity, style, 1));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setStatusBarHidden(boolean hidden) {
        Activity currentActivity;
        LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            AbstractC13498v50.m35073s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            AbstractC1625YY.f18655b = hidden;
            currentActivity.runOnUiThread(new RunnableC1593Y3(currentActivity, 2));
        }
    }

    @Override // com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec
    public void setStatusBarStyle(String style) {
        Activity currentActivity;
        AbstractC10379bz0.m10865q(style, "style");
        LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext == null || (currentActivity = reactApplicationContext.getCurrentActivity()) == null) {
            AbstractC13498v50.m35073s("ReactNative", "RNEdgeToEdge: Ignored system bars change, current activity is null.");
        } else {
            currentActivity.runOnUiThread(new RunnableC1495WY(currentActivity, style, 0));
        }
    }
}
