package com.app.gamebooster.turbomodule.localnotifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.SharedPreferences;
import android.util.Log;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.adjust.sdk.Constants;
import com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;
import p000.A52;
import p000.AbstractC10379bz0;
import p000.AbstractC10696dv2;
import p000.AbstractC13186t92;
import p000.AbstractC13814x12;
import p000.AbstractC1609YI;
import p000.AbstractC8997Gj1;
import p000.B52;
import p000.C10401c61;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C11197gz2;
import p000.C13080sa1;
import p000.C13826x52;
import p000.C13989y52;
import p000.C14151z52;
import p000.C52;
import p000.C6724hu;
import p000.C8093sJ;
import p000.C9571Ra1;
import p000.Ti2;
import p000.Zu2;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J_\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$¨\u0006'"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;", "Lcom/app/gamebooster/turbomodule/NativeLocalNotificationsSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "LTi2;", "ensureDefaultChannel", "()V", "", C5126m4.i.f35925G0, "body", Constants.DEEPLINK, "notificationId", "ownerUserId", "source", "notificationType", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "showNotification", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "", "delaySeconds", "tapNotificationId", "scheduleNotification", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "expectedUserId", "Lcom/facebook/react/bridge/WritableMap;", "consumePendingNotificationTap", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "cancelScheduledNotification", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "clearAllDeliveredNotifications", "(Lcom/facebook/react/bridge/Promise;)V", "areNotificationsEnabled", "invalidate", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Companion", "c61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NativeLocalNotificationsModule extends NativeLocalNotificationsSpec {
    public static final int $stable = 8;
    private static final String CHANNEL_ID = "appRN";
    private static final String CHANNEL_NAME = "app Notifications";
    public static final C10401c61 Companion = new C10401c61();
    public static final String NAME = "NativeLocalNotifications";
    private static volatile WeakReference<NativeLocalNotificationsModule> activeInstance;
    private final ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeLocalNotificationsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        activeInstance = new WeakReference<>(this);
    }

    private static final Ti2 clearAllDeliveredNotifications$lambda$1(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    public static final void emitPendingNotificationTap(double d) {
        NativeLocalNotificationsModule nativeLocalNotificationsModule;
        Companion.getClass();
        WeakReference weakReference = activeInstance;
        if (weakReference == null || (nativeLocalNotificationsModule = (NativeLocalNotificationsModule) weakReference.get()) == null) {
            return;
        }
        try {
            WritableMap createMap = Arguments.createMap();
            createMap.putDouble("sequence", d);
            nativeLocalNotificationsModule.emitOnPendingNotificationTap(createMap);
        } catch (Exception unused) {
        }
    }

    private final void ensureDefaultChannel() {
        ReactApplicationContext reactApplicationContext = this.reactContext;
        int i = (8 & 4) != 0 ? 3 : 4;
        AbstractC10379bz0.m10865q(reactApplicationContext, "context");
        Object systemService = reactApplicationContext.getSystemService("notification");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (notificationManager.getNotificationChannel(CHANNEL_ID) != null) {
            return;
        }
        notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, i));
        Log.d("NotificationHelper", "Channel created — id=" + CHANNEL_ID);
    }

    private static final Ti2 scheduleNotification$lambda$0(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec
    public void areNotificationsEnabled(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            ReactApplicationContext reactApplicationContext = this.reactContext;
            AbstractC10379bz0.m10865q(reactApplicationContext, "context");
            promise.resolve(Boolean.valueOf(new C9571Ra1(reactApplicationContext).f13220b.areNotificationsEnabled()));
        } catch (Exception e) {
            promise.reject("LOCAL_NOTIFICATION_ERROR", e.getMessage(), e);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec
    public void cancelScheduledNotification(String notificationId, Promise promise) {
        Promise promise2;
        C11197gz2 c11197gz2;
        AbstractC10379bz0.m10865q(notificationId, "notificationId");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            Zu2 m9092e = Zu2.m9092e(this.reactContext);
            C6724hu c6724hu = new C6724hu(m9092e, notificationId, true);
            m9092e.f19692d.m35079a(c6724hu);
            c11197gz2 = (C11197gz2) c6724hu.f49609b;
            AbstractC10379bz0.m10864p(c11197gz2, "cancelUniqueWork(...)");
            promise2 = promise;
        } catch (Exception e) {
            e = e;
            promise2 = promise;
        }
        try {
            AbstractC10696dv2.m28945c(this.reactContext, c11197gz2, promise2, null, "LOCAL_NOTIFICATION_CANCEL_WORK_FAILED", "WorkManager failed to cancel local notification.", false);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            promise2.reject("LOCAL_NOTIFICATION_CANCEL_ERROR", exc.getMessage(), exc);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec
    public void clearAllDeliveredNotifications(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            Object systemService = this.reactContext.getSystemService("notification");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancelAll();
            ReactApplicationContext reactApplicationContext = this.reactContext;
            AbstractC10379bz0.m10865q(reactApplicationContext, "context");
            AbstractC8997Gj1.m2779b(reactApplicationContext);
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            clearAllDeliveredNotifications$lambda$1(createMap);
            promise.resolve(createMap);
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Failed to clear delivered local notifications.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "LOCAL_NOTIFICATION_CLEAR_DELIVERED_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise.resolve(createMap2);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec
    public WritableMap consumePendingNotificationTap(String expectedUserId) {
        String string;
        Object obj;
        WritableMap createMap;
        AbstractC10379bz0.m10865q(expectedUserId, "expectedUserId");
        ReactApplicationContext reactApplicationContext = this.reactContext;
        AbstractC10379bz0.m10865q(reactApplicationContext, "context");
        String m2783f = AbstractC8997Gj1.m2783f(expectedUserId);
        if (m2783f == null) {
            obj = C14151z52.f61626a;
        } else {
            synchronized (AbstractC8997Gj1.f5199a) {
                SharedPreferences sharedPreferences = reactApplicationContext.getApplicationContext().getSharedPreferences("owned_local_notification_taps", 0);
                string = sharedPreferences.getString("pending_payload_v1", null);
                if (string != null) {
                    sharedPreferences.edit().remove("pending_payload_v1").commit();
                }
            }
            if (string == null) {
                obj = C13826x52.f60132a;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String optString = jSONObject.optString("ownerUserId");
                    AbstractC10379bz0.m10864p(optString, "optString(...)");
                    String obj2 = AbstractC13814x12.m35628n1(optString).toString();
                    String optString2 = jSONObject.optString("notificationId");
                    AbstractC10379bz0.m10864p(optString2, "optString(...)");
                    String obj3 = AbstractC13814x12.m35628n1(optString2).toString();
                    String optString3 = jSONObject.optString("source");
                    AbstractC10379bz0.m10864p(optString3, "optString(...)");
                    String obj4 = AbstractC13814x12.m35628n1(optString3).toString();
                    String optString4 = jSONObject.optString("type");
                    AbstractC10379bz0.m10864p(optString4, "optString(...)");
                    String obj5 = AbstractC13814x12.m35628n1(optString4).toString();
                    String optString5 = jSONObject.optString(C5126m4.i.f35925G0);
                    AbstractC10379bz0.m10864p(optString5, "optString(...)");
                    String obj6 = AbstractC13814x12.m35628n1(optString5).toString();
                    String optString6 = jSONObject.optString("body");
                    AbstractC10379bz0.m10864p(optString6, "optString(...)");
                    String obj7 = AbstractC13814x12.m35628n1(optString6).toString();
                    String optString7 = jSONObject.optString(Constants.DEEPLINK);
                    long optLong = jSONObject.optLong("deliveredAtMs", 0L);
                    long optLong2 = jSONObject.optLong("tappedAtMs", 0L);
                    if (obj2.length() != 0 && obj3.length() != 0 && AbstractC8997Gj1.f5200b.contains(obj4) && AbstractC8997Gj1.f5201c.contains(obj5) && obj6.length() != 0 && obj7.length() != 0) {
                        AbstractC10379bz0.m10862n(optString7);
                        if (AbstractC8997Gj1.m2782e(optString7) && optLong > 0 && optLong2 > 0) {
                            if (obj2.equals(m2783f)) {
                                long currentTimeMillis = System.currentTimeMillis() - optLong2;
                                if (0 > currentTimeMillis || currentTimeMillis >= 900001) {
                                    obj = C13989y52.f60903a;
                                } else {
                                    String jSONObject2 = jSONObject.toString();
                                    AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
                                    obj = new C52(jSONObject2);
                                }
                            } else {
                                obj = B52.f824a;
                            }
                        }
                    }
                    obj = A52.f59a;
                } catch (Exception unused) {
                    obj = A52.f59a;
                }
            }
        }
        if (obj instanceof C52) {
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            createMap2.putString("value", ((C52) obj).f1588a);
            return createMap2;
        }
        if (obj.equals(C13826x52.f60132a)) {
            WritableMap createMap3 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
            createMap3.putString("value", "");
            return createMap3;
        }
        if (obj.equals(C14151z52.f61626a)) {
            createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "LOCAL_NOTIFICATION_TAP_INVALID_EXPECTED_USER");
            m34589g.putString("message", "Expected notification owner is invalid.");
            createMap.putMap("error", m34589g);
        } else if (obj.equals(A52.f59a)) {
            createMap = Arguments.createMap();
            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "LOCAL_NOTIFICATION_TAP_INVALID_PAYLOAD");
            m34589g2.putString("message", "Pending local-notification tap is invalid.");
            createMap.putMap("error", m34589g2);
        } else if (obj.equals(B52.f824a)) {
            createMap = Arguments.createMap();
            WritableMap m34589g3 = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "LOCAL_NOTIFICATION_TAP_OWNER_MISMATCH");
            m34589g3.putString("message", "Pending local-notification tap belongs to another account.");
            createMap.putMap("error", m34589g3);
        } else {
            if (!obj.equals(C13989y52.f60903a)) {
                throw new NoWhenBranchMatchedException();
            }
            createMap = Arguments.createMap();
            WritableMap m34589g4 = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "LOCAL_NOTIFICATION_TAP_EXPIRED");
            m34589g4.putString("message", "Pending local-notification tap expired.");
            createMap.putMap("error", m34589g4);
        }
        return createMap;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        WeakReference<NativeLocalNotificationsModule> weakReference = activeInstance;
        if ((weakReference != null ? weakReference.get() : null) == this) {
            activeInstance = null;
        }
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec
    public void scheduleNotification(String title, String body, String deeplink, double delaySeconds, String notificationId, String tapNotificationId, String ownerUserId, String source, String notificationType, Promise promise) {
        C11197gz2 m10458b;
        ReactApplicationContext reactApplicationContext;
        WritableMap createMap;
        Promise promise2 = promise;
        AbstractC10379bz0.m10865q(title, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(body, "body");
        AbstractC10379bz0.m10865q(deeplink, Constants.DEEPLINK);
        AbstractC10379bz0.m10865q(notificationId, "notificationId");
        AbstractC10379bz0.m10865q(tapNotificationId, "tapNotificationId");
        AbstractC10379bz0.m10865q(ownerUserId, "ownerUserId");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(notificationType, "notificationType");
        AbstractC10379bz0.m10865q(promise2, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(C5126m4.i.f35925G0, title);
            hashMap.put("body", body);
            hashMap.put(Constants.DEEPLINK, deeplink);
            hashMap.put("tap_notification_id", tapNotificationId);
            hashMap.put("owner_user_id", ownerUserId);
            hashMap.put("source", source);
            hashMap.put("notification_type", notificationType);
            C8093sJ c8093sJ = new C8093sJ(hashMap);
            C8093sJ.m34212e(c8093sJ);
            m10458b = Zu2.m9092e(this.reactContext).m10458b(notificationId, 1, (C10810ef1) ((C10647df1) ((C10647df1) new C10647df1(LocalNotificationWorker.class).m7866g((long) delaySeconds, TimeUnit.SECONDS)).m7867h(c8093sJ)).m7862b());
            AbstractC10379bz0.m10864p(m10458b, "enqueueUniqueWork(...)");
            reactApplicationContext = this.reactContext;
            createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            scheduleNotification$lambda$0(createMap);
        } catch (Exception e) {
            e = e;
        }
        try {
            AbstractC10696dv2.m28945c(reactApplicationContext, m10458b, promise2, createMap, "LOCAL_NOTIFICATION_SCHEDULE_WORK_FAILED", "WorkManager failed to schedule local notification.", true);
        } catch (Exception e2) {
            e = e2;
            promise2 = promise2;
            String message = e.getMessage();
            if (message == null) {
                message = "Failed to schedule local notification.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "LOCAL_NOTIFICATION_SCHEDULE_ERROR");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            promise2.resolve(createMap2);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeLocalNotificationsSpec
    public void showNotification(String title, String body, String deeplink, String notificationId, String ownerUserId, String source, String notificationType, Promise promise) {
        AbstractC10379bz0.m10865q(title, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(body, "body");
        AbstractC10379bz0.m10865q(deeplink, Constants.DEEPLINK);
        AbstractC10379bz0.m10865q(notificationId, "notificationId");
        AbstractC10379bz0.m10865q(ownerUserId, "ownerUserId");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(notificationType, "notificationType");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            ensureDefaultChannel();
            int m2784g = AbstractC8997Gj1.m2784g("local-immediate", ownerUserId, notificationId);
            promise.resolve(Boolean.valueOf(AbstractC1609YI.m8498G(this.reactContext, m2784g, new C13080sa1(CHANNEL_ID, title, body, AbstractC8997Gj1.m2778a(this.reactContext, m2784g, notificationId, ownerUserId, source, notificationType, title, body, deeplink), 24))));
        } catch (Exception e) {
            promise.reject("LOCAL_NOTIFICATION_ERROR", e.getMessage(), e);
        }
    }
}
