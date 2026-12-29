package com.app.gamebooster.turbomodule.androidoverlay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.features.overlay.OverlayService;
import com.app.gamebooster.turbomodule.NativeAndroidOverlaySpec;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.C0743L4;
import p000.C13333u41;
import p000.C13496v41;
import p000.C7700mq;
import p000.SB0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ_\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/androidoverlay/NativeAndroidOverlayModule;", "Lcom/app/gamebooster/turbomodule/NativeAndroidOverlaySpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "checkOverlayPermission", "()Z", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "requestOverlayPermission", "(Lcom/facebook/react/bridge/Promise;)V", "Lcom/facebook/react/bridge/ReadableArray;", "typeNames", "availableTypeNames", "", "opacity", "size", "", "gameImage", "gameDisplayName", "notifyMe", "autoHide", "orientationState", "primaryProtocol", "Lcom/facebook/react/bridge/WritableMap;", "startOverlay", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;DDLjava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "stopOverlay", "()Lcom/facebook/react/bridge/WritableMap;", "invalidate", "()V", "LL4;", "activityResultDispatcher", "LL4;", "Lcom/facebook/react/bridge/ActivityEventListener;", "activityEventListener", "Lcom/facebook/react/bridge/ActivityEventListener;", "Companion", "v41", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NativeAndroidOverlayModule extends NativeAndroidOverlaySpec {
    public static final int $stable = 8;
    public static final C13496v41 Companion = new C13496v41();
    public static final String NAME = "NativeAndroidOverlay";
    private static final int OVERLAY_PERMISSION_REQUEST_CODE;
    private final ActivityEventListener activityEventListener;
    private final C0743L4 activityResultDispatcher;

    static {
        AtomicInteger atomicInteger = C0743L4.f8400b;
        OVERLAY_PERMISSION_REQUEST_CODE = C0743L4.f8400b.incrementAndGet();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAndroidOverlayModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.activityResultDispatcher = new C0743L4();
        C7700mq c7700mq = new C7700mq(this, 1);
        this.activityEventListener = c7700mq;
        reactApplicationContext.addActivityEventListener(c7700mq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 requestOverlayPermission$lambda$0(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestOverlayPermission$lambda$2(Promise promise, NativeAndroidOverlayModule nativeAndroidOverlayModule, int i, Intent intent) {
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        requestOverlayPermission$lambda$2$lambda$1(nativeAndroidOverlayModule, createMap);
        promise.resolve(createMap);
    }

    private static final Ti2 requestOverlayPermission$lambda$2$lambda$1(NativeAndroidOverlayModule nativeAndroidOverlayModule, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", Settings.canDrawOverlays(nativeAndroidOverlayModule.getReactApplicationContext()));
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 startOverlay$lambda$4(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private static final Ti2 stopOverlay$lambda$5(boolean z, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", z);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeAndroidOverlaySpec
    public boolean checkOverlayPermission() {
        return Settings.canDrawOverlays(getReactApplicationContext());
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.activityResultDispatcher.m4240b(OVERLAY_PERMISSION_REQUEST_CODE);
        getReactApplicationContext().removeActivityEventListener(this.activityEventListener);
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeAndroidOverlaySpec
    public void requestOverlayPermission(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        if (Settings.canDrawOverlays(getReactApplicationContext())) {
            SB0 sb0 = new SB0(15);
            Object createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            sb0.invoke(createMap);
            promise.resolve(createMap);
            return;
        }
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity == null) {
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_REQUEST_PERMISSION_NO_ACTIVITY");
            m34589g.putString("message", "Activity doesn't exist.");
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
            return;
        }
        try {
            if (this.activityResultDispatcher.m4241c(OVERLAY_PERMISSION_REQUEST_CODE, currentActivity, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getReactApplicationContext().getPackageName())), new C13333u41(promise, this))) {
                return;
            }
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_REQUEST_PERMISSION_ALREADY_IN_FLIGHT");
            m34589g2.putString("message", "An overlay permission request is already in flight.");
            createMap3.putMap("error", m34589g2);
            promise.resolve(createMap3);
        } catch (Throwable th) {
            this.activityResultDispatcher.m4240b(OVERLAY_PERMISSION_REQUEST_CODE);
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to request overlay permission.";
            }
            WritableMap createMap4 = Arguments.createMap();
            WritableMap m34589g3 = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_REQUEST_PERMISSION_FAILED");
            m34589g3.putString("message", message);
            createMap4.putMap("error", m34589g3);
            promise.resolve(createMap4);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeAndroidOverlaySpec
    public WritableMap startOverlay(ReadableArray typeNames, ReadableArray availableTypeNames, double opacity, double size, String gameImage, String gameDisplayName, boolean notifyMe, boolean autoHide, String orientationState, String primaryProtocol) {
        AbstractC10379bz0.m10865q(typeNames, "typeNames");
        AbstractC10379bz0.m10865q(availableTypeNames, "availableTypeNames");
        AbstractC10379bz0.m10865q(gameImage, "gameImage");
        AbstractC10379bz0.m10865q(gameDisplayName, "gameDisplayName");
        AbstractC10379bz0.m10865q(orientationState, "orientationState");
        AbstractC10379bz0.m10865q(primaryProtocol, "primaryProtocol");
        if (!Settings.canDrawOverlays(getReactApplicationContext())) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_START_PERMISSION_DENIED");
            m34589g.putString("message", "Overlay permission not granted.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        int size2 = typeNames.size();
        int i = 0;
        while (i < size2) {
            int i2 = size2;
            if (typeNames.getType(i) != ReadableType.String) {
                String str = "Expected String at typeNames[" + i + "].";
                AbstractC10379bz0.m10865q(str, "message");
                WritableMap createMap2 = Arguments.createMap();
                WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_START_INVALID_TYPE_NAME");
                m34589g2.putString("message", str);
                createMap2.putMap("error", m34589g2);
                return createMap2;
            }
            String string = typeNames.getString(i);
            if (string == null) {
                String str2 = "Overlay type at index " + i + " is null.";
                AbstractC10379bz0.m10865q(str2, "message");
                WritableMap createMap3 = Arguments.createMap();
                WritableMap m34589g3 = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_START_NULL_TYPE_NAME");
                m34589g3.putString("message", str2);
                createMap3.putMap("error", m34589g3);
                return createMap3;
            }
            arrayList.add(string);
            i++;
            size2 = i2;
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        int size3 = availableTypeNames.size();
        int i3 = 0;
        while (i3 < size3) {
            int i4 = size3;
            if (availableTypeNames.getType(i3) != ReadableType.String) {
                String str3 = "Expected String at availableTypeNames[" + i3 + "].";
                AbstractC10379bz0.m10865q(str3, "message");
                WritableMap createMap4 = Arguments.createMap();
                WritableMap m34589g4 = AbstractC13186t92.m34589g(createMap4, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_START_INVALID_AVAILABLE_TYPE_NAME");
                m34589g4.putString("message", str3);
                createMap4.putMap("error", m34589g4);
                return createMap4;
            }
            String string2 = availableTypeNames.getString(i3);
            if (string2 == null) {
                String str4 = "Available overlay type at index " + i3 + " is null.";
                AbstractC10379bz0.m10865q(str4, "message");
                WritableMap createMap5 = Arguments.createMap();
                WritableMap m34589g5 = AbstractC13186t92.m34589g(createMap5, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_START_NULL_AVAILABLE_TYPE_NAME");
                m34589g5.putString("message", str4);
                createMap5.putMap("error", m34589g5);
                return createMap5;
            }
            arrayList2.add(string2);
            i3++;
            size3 = i4;
        }
        Intent intent = new Intent(getReactApplicationContext(), (Class<?>) OverlayService.class);
        intent.putStringArrayListExtra("MONITOR_TYPES", arrayList);
        intent.putStringArrayListExtra("AVAILABLE_MONITOR_TYPES", arrayList2);
        intent.putExtra("PILL_OPACITY", (int) opacity);
        intent.putExtra("PILL_SIZE", (int) size);
        intent.putExtra("NOTIFY_ME", notifyMe);
        intent.putExtra("AUTO_HIDE", autoHide);
        intent.putExtra("ORIENTATION_STATE", orientationState);
        intent.putExtra("GAME_IMAGE", gameImage);
        intent.putExtra("GAME_NAME", gameDisplayName);
        intent.putExtra("PRIMARY_PROTOCOL", primaryProtocol);
        intent.addFlags(268435456);
        try {
            getReactApplicationContext().startService(intent);
            SB0 sb0 = new SB0(16);
            WritableMap createMap6 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap6, "createMap(...)");
            sb0.invoke(createMap6);
            return createMap6;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to start overlay service.";
            }
            WritableMap createMap7 = Arguments.createMap();
            WritableMap m34589g6 = AbstractC13186t92.m34589g(createMap7, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_START_SERVICE_FAILED");
            m34589g6.putString("message", message);
            createMap7.putMap("error", m34589g6);
            return createMap7;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeAndroidOverlaySpec
    public WritableMap stopOverlay() {
        try {
            boolean stopService = getReactApplicationContext().stopService(new Intent(getReactApplicationContext(), (Class<?>) OverlayService.class));
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            stopOverlay$lambda$5(stopService, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to stop overlay service.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "ANDROID_OVERLAY_STOP_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }
}
