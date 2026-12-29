package com.adapty.react;

import android.app.Activity;
import com.adapty.Adapty;
import com.adapty.internal.crossplatform.CrossplatformHelper;
import com.adapty.internal.crossplatform.EventCallback;
import com.adapty.react.AdaptyReactModule;
import com.adapty.utils.FileLocation;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC13814x12;
import p000.C1729a6;
import p000.C1930b6;
import p000.C8475y2;

@Metadata(m32049d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010!\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m32050d2 = {"Lcom/adapty/react/AdaptyReactModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/adapty/utils/FileLocation$Companion;", "", "value", "Lcom/adapty/utils/FileLocation;", "extract", "(Lcom/adapty/utils/FileLocation$Companion;Ljava/lang/String;)Lcom/adapty/utils/FileLocation;", "LTi2;", "initialize", "()V", "getName", "()Ljava/lang/String;", "", "", "getConstants", "()Ljava/util/Map;", C5126m4.i.f35978m0, "addListener", "(Ljava/lang/String;)V", "", "count", "removeListeners", "(Ljava/lang/Integer;)V", "methodName", "Lcom/facebook/react/bridge/ReadableMap;", "args", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "handle", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "listenerCount", "I", "Lcom/adapty/internal/crossplatform/CrossplatformHelper;", "crossplatformHelper$delegate", "Lkotlin/Lazy;", "getCrossplatformHelper", "()Lcom/adapty/internal/crossplatform/CrossplatformHelper;", "crossplatformHelper", "react-native-adapty_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyReactModule extends ReactContextBaseJavaModule {

    /* renamed from: crossplatformHelper$delegate, reason: from kotlin metadata */
    private final Lazy crossplatformHelper;
    private int listenerCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyReactModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.crossplatformHelper = AbstractC13019s81.m34078U(new C8475y2(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CrossplatformHelper crossplatformHelper_delegate$lambda$0() {
        return CrossplatformHelper.INSTANCE.getShared();
    }

    private final FileLocation extract(FileLocation.Companion companion, String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        Character valueOf = str.length() == 0 ? null : Character.valueOf(str.charAt(str.length() - 1));
        if (valueOf == null || valueOf.charValue() != 'r') {
            return companion.fromAsset(AbstractC13814x12.m35590B0(1, str));
        }
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        return companion.fromResId(reactApplicationContext, getReactApplicationContext().getResources().getIdentifier(AbstractC13814x12.m35590B0(1, str), "raw", getReactApplicationContext().getPackageName()));
    }

    private final CrossplatformHelper getCrossplatformHelper() {
        return (CrossplatformHelper) this.crossplatformHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handle$lambda$4(Promise promise, String str) {
        AbstractC10379bz0.m10865q(str, "data");
        promise.resolve(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1(AdaptyReactModule adaptyReactModule, String str, String str2) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(str2, "eventData");
        if (adaptyReactModule.listenerCount > 0) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) adaptyReactModule.getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileLocation initialize$lambda$2(AdaptyReactModule adaptyReactModule, String str) {
        AbstractC10379bz0.m10865q(str, "value");
        return adaptyReactModule.extract(FileLocation.INSTANCE, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity initialize$lambda$3(AdaptyReactModule adaptyReactModule) {
        return adaptyReactModule.getReactApplicationContext().getCurrentActivity();
    }

    @ReactMethod
    public final void addListener(String eventName) {
        this.listenerCount++;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return AbstractC10949fW0.m29436i0(new Pair("HANDLER", "handle"));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNAdapty";
    }

    @ReactMethod
    public final void handle(String methodName, ReadableMap args, Promise promise) {
        AbstractC10379bz0.m10865q(methodName, "methodName");
        AbstractC10379bz0.m10865q(args, "args");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        CrossplatformHelper crossplatformHelper = getCrossplatformHelper();
        String string = args.getString("args");
        if (string == null) {
            string = "";
        }
        crossplatformHelper.onMethodCall(string, methodName, new C1930b6(0, promise));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        CrossplatformHelper.Companion companion = CrossplatformHelper.INSTANCE;
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        CrossplatformHelper.Companion.init$default(companion, reactApplicationContext, new EventCallback() { // from class: Z5
            @Override // com.adapty.internal.crossplatform.EventCallback
            public final void invoke(String str, Object obj) {
                AdaptyReactModule.initialize$lambda$1(AdaptyReactModule.this, str, (String) obj);
            }
        }, new C1729a6(this), false, 8, null);
        getCrossplatformHelper().setActivity(new C1729a6(this));
    }

    @ReactMethod
    public final void removeListeners(Integer count) {
        int i = this.listenerCount - 1;
        this.listenerCount = i;
        if (i == 0) {
            Adapty.setOnProfileUpdatedListener(null);
        }
    }
}
