package com.app.gamebooster.turbomodule.mgmnotifications;

import android.app.NotificationManager;
import com.app.gamebooster.features.mgmnotifications.MgmRealtimeWorker;
import com.app.gamebooster.turbomodule.NativeMgmNotificationsSpec;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.AbstractC10696dv2;
import p000.AbstractC8997Gj1;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C10891f61;
import p000.C11197gz2;
import p000.C6724hu;
import p000.C8093sJ;
import p000.Zu2;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017¨\u0006\u001a"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/mgmnotifications/NativeMgmNotificationsModule;", "Lcom/app/gamebooster/turbomodule/NativeMgmNotificationsSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", C5126m4.i.f35925G0, "body", "", "delaySeconds", "ownerUserId", "notificationId", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "scheduleMgmRealtime", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "showMgmDailyGGStreak", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "cancelMgmRealtime", "(Lcom/facebook/react/bridge/Promise;)V", "cancelMgmDailyGGStreak", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Companion", "f61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativeMgmNotificationsModule extends NativeMgmNotificationsSpec {
    public static final int $stable = 8;
    public static final C10891f61 Companion = new C10891f61();
    public static final String NAME = "NativeMgmNotifications";
    private final ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeMgmNotificationsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    @Override // com.app.gamebooster.turbomodule.NativeMgmNotificationsSpec
    public void cancelMgmDailyGGStreak(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            Object systemService = this.reactContext.getSystemService("notification");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancel(AbstractC8997Gj1.m2784g("mgm-dailygg-singleton", "mgm-dailygg-singleton", "mgm_dailygg_streak"));
            promise.resolve(null);
        } catch (Exception e) {
            promise.reject("MGM_DAILYGG_CANCEL_ERROR", e.getMessage(), e);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeMgmNotificationsSpec
    public void cancelMgmRealtime(Promise promise) {
        Promise promise2;
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            Zu2 m9092e = Zu2.m9092e(this.reactContext);
            C6724hu c6724hu = new C6724hu(m9092e, "mgm_realtime", true);
            m9092e.f19692d.m35079a(c6724hu);
            C11197gz2 c11197gz2 = (C11197gz2) c6724hu.f49609b;
            AbstractC10379bz0.m10864p(c11197gz2, "cancelUniqueWork(...)");
            promise2 = promise;
            try {
                AbstractC10696dv2.m28945c(this.reactContext, c11197gz2, promise2, null, "MGM_CANCEL_WORK_FAILED", "WorkManager failed to cancel MGM realtime notification.", false);
            } catch (Exception e) {
                e = e;
                Exception exc = e;
                promise2.reject("MGM_CANCEL_ERROR", exc.getMessage(), exc);
            }
        } catch (Exception e2) {
            e = e2;
            promise2 = promise;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeMgmNotificationsSpec
    public void scheduleMgmRealtime(String title, String body, double delaySeconds, String ownerUserId, String notificationId, Promise promise) {
        Promise promise2;
        C11197gz2 m10458b;
        AbstractC10379bz0.m10865q(title, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(body, "body");
        AbstractC10379bz0.m10865q(ownerUserId, "ownerUserId");
        AbstractC10379bz0.m10865q(notificationId, "notificationId");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        long j = delaySeconds > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? (long) delaySeconds : 86400L;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(C5126m4.i.f35925G0, title);
            hashMap.put("body", body);
            hashMap.put("owner_user_id", ownerUserId);
            hashMap.put("notification_id", notificationId);
            C8093sJ c8093sJ = new C8093sJ(hashMap);
            C8093sJ.m34212e(c8093sJ);
            m10458b = Zu2.m9092e(this.reactContext).m10458b("mgm_realtime", 1, (C10810ef1) ((C10647df1) ((C10647df1) new C10647df1(MgmRealtimeWorker.class).m7866g(j, TimeUnit.SECONDS)).m7867h(c8093sJ)).m7862b());
            AbstractC10379bz0.m10864p(m10458b, "enqueueUniqueWork(...)");
            promise2 = promise;
        } catch (Exception e) {
            e = e;
            promise2 = promise;
        }
        try {
            AbstractC10696dv2.m28945c(this.reactContext, m10458b, promise2, null, "MGM_SCHEDULE_WORK_FAILED", "WorkManager failed to schedule MGM realtime notification.", false);
        } catch (Exception e2) {
            e = e2;
            Exception exc = e;
            promise2.reject("MGM_SCHEDULE_ERROR", exc.getMessage(), exc);
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeMgmNotificationsSpec
    public void showMgmDailyGGStreak(String title, String body, String ownerUserId, String notificationId, Promise promise) {
        AbstractC10379bz0.m10865q(title, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(body, "body");
        AbstractC10379bz0.m10865q(ownerUserId, "ownerUserId");
        AbstractC10379bz0.m10865q(notificationId, "notificationId");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        try {
            AbstractC10216az0.m10496D(this.reactContext, title, body, "mgm_dailygg_streak", ownerUserId, notificationId);
            promise.resolve(null);
        } catch (Exception e) {
            promise.reject("MGM_SHOW_ERROR", e.getMessage(), e);
        }
    }
}
