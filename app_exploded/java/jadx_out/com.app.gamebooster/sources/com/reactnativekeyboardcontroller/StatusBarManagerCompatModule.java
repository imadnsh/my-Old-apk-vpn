package com.reactnativekeyboardcontroller;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.Cg2;
import p000.J02;
import p000.K02;
import p000.O02;
import p000.P02;
import p000.QI1;
import p000.RunnableC7710n;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m32050d2 = {"Lcom/reactnativekeyboardcontroller/StatusBarManagerCompatModule;", "Lcom/reactnativekeyboardcontroller/NativeStatusBarManagerCompatSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "mReactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "", "", "getConstants", "()Ljava/util/Map;", "", "hidden", "LTi2;", "setHidden", "(Z)V", "", C5126m4.i.f35949V, "animated", "setColor", "(DZ)V", "translucent", "setTranslucent", "style", "setStyle", "(Ljava/lang/String;)V", "LJ02;", "module", "LJ02;", "react-native-keyboard-controller_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StatusBarManagerCompatModule extends NativeStatusBarManagerCompatSpec {
    private final J02 module;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarManagerCompatModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "mReactContext");
        this.module = new J02(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        O02 o02 = this.module.f6799b;
        o02.getClass();
        try {
            Method method = (Method) o02.f10597e;
            Object invoke = method != null ? method.invoke(o02.f10593a, null) : null;
            if (Cg2.m1314b0(invoke)) {
                return (Map) invoke;
            }
            return null;
        } catch (Exception unused) {
            int i = P02.f11307a;
            return null;
        }
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "StatusBarManager";
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setColor(double color, boolean animated) {
        J02 j02 = this.module;
        int i = (int) color;
        j02.getClass();
        if (J02.m3717b()) {
            int i2 = K02.f7555a;
            return;
        }
        O02 o02 = j02.f6799b;
        double d = i;
        o02.getClass();
        try {
            Method method = (Method) o02.f10594b;
            if (method != null) {
                method.invoke(o02.f10593a, Double.valueOf(d), Boolean.valueOf(animated));
            }
        } catch (Exception unused) {
            int i3 = P02.f11307a;
        }
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setHidden(boolean hidden) {
        J02 j02 = this.module;
        j02.getClass();
        UiThreadUtil.runOnUiThread(new RunnableC7710n(hidden, j02, 8));
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setStyle(String style) {
        AbstractC10379bz0.m10865q(style, "style");
        J02 j02 = this.module;
        j02.getClass();
        if (J02.m3717b()) {
            UiThreadUtil.runOnUiThread(new QI1(12, j02, style));
            return;
        }
        O02 o02 = j02.f6799b;
        o02.getClass();
        try {
            Method method = (Method) o02.f10596d;
            if (method != null) {
                method.invoke(o02.f10593a, style);
            }
        } catch (Exception unused) {
            int i = P02.f11307a;
        }
    }

    @Override // com.reactnativekeyboardcontroller.NativeStatusBarManagerCompatSpec
    public void setTranslucent(boolean translucent) {
        J02 j02 = this.module;
        j02.getClass();
        if (J02.m3717b()) {
            int i = K02.f7555a;
            return;
        }
        O02 o02 = j02.f6799b;
        o02.getClass();
        try {
            Method method = (Method) o02.f10595c;
            if (method != null) {
                method.invoke(o02.f10593a, Boolean.valueOf(translucent));
            }
        } catch (Exception unused) {
            int i2 = P02.f11307a;
        }
    }
}
