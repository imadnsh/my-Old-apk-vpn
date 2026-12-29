package io.invertase.firebase.analytics;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.C0281EH;
import p000.C10496cj2;
import p000.C1930b6;
import p000.CallableC10170aj2;
import p000.CallableC10333bj2;
import p000.CallableC6414d9;
import p000.CallableC7701mr;
import p000.CallableC7767nr;
import p000.RunnableC10383c01;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NativeRNFBTurboAnalytics extends NativeRNFBTurboAnalyticsSpec {
    private static final long GET_SESSION_ID_TIMEOUT_MS = 60000;
    private static final String[] LONG_NUMERIC_PARAM_KEYS = {FirebaseAnalytics.Param.QUANTITY, FirebaseAnalytics.Param.INDEX, "level", FirebaseAnalytics.Param.NUMBER_OF_NIGHTS, FirebaseAnalytics.Param.NUMBER_OF_PASSENGERS, FirebaseAnalytics.Param.NUMBER_OF_ROOMS, FirebaseAnalytics.Param.SCORE};
    private static final String SERVICE_NAME = "Analytics";
    private final C10496cj2 module;

    public NativeRNFBTurboAnalytics(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.module = new C10496cj2(reactApplicationContext, SERVICE_NAME);
    }

    private static void coerceLongNumericParams(Bundle bundle) {
        for (String str : LONG_NUMERIC_PARAM_KEYS) {
            if (bundle.containsKey(str)) {
                bundle.putLong(str, (long) bundle.getDouble(str));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (((java.lang.Number) r1).longValue() != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (com.speedchecker.android.sdk.Models.Config.Debug.UNIQUE_ID_YES_MODE.equals(r1) == false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (((java.lang.Boolean) r1).booleanValue() != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
    
        r3 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void coerceSuccessParamToLong(android.os.Bundle r7) {
        /*
            java.lang.String r0 = "success"
            boolean r1 = r7.containsKey(r0)
            if (r1 != 0) goto L9
            return
        L9:
            java.lang.Object r1 = r7.get(r0)
            r7.remove(r0)
            boolean r2 = r1 instanceof java.lang.Boolean
            r3 = 1
            r5 = 0
            if (r2 == 0) goto L24
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L21
            goto L22
        L21:
            r3 = r5
        L22:
            r5 = r3
            goto L5c
        L24:
            boolean r2 = r1 instanceof java.lang.Number
            if (r2 == 0) goto L33
            java.lang.Number r1 = (java.lang.Number) r1
            long r1 = r1.longValue()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 == 0) goto L21
            goto L22
        L33:
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L5c
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.trim()
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r2)
            java.lang.String r2 = "1"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L22
            java.lang.String r2 = "true"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L22
            java.lang.String r2 = "yes"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L21
            goto L22
        L5c:
            r7.putLong(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.invertase.firebase.analytics.NativeRNFBTurboAnalytics.coerceSuccessParamToLong(android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAppInstanceId$3(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSessionId$4(AtomicBoolean atomicBoolean, Promise promise) {
        if (atomicBoolean.compareAndSet(false, true)) {
            promise.resolve(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getSessionId$5(Handler handler, Runnable runnable, AtomicBoolean atomicBoolean, Promise promise, Task task) {
        handler.removeCallbacks(runnable);
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!task.isSuccessful()) {
                ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
            } else {
                Long l = (Long) task.getResult();
                promise.resolve(l != null ? Double.valueOf(l.doubleValue()) : null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$logEvent$0(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$resetAnalyticsData$9(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAnalyticsCollectionEnabled$1(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setConsent$11(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDefaultEventParameters$10(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setSessionTimeoutDuration$2(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserId$6(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserProperties$8(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserProperty$7(Promise promise, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(task.getResult());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    private Bundle toBundle(ReadableMap readableMap) {
        Bundle bundle = Arguments.toBundle(readableMap);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get("items");
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if (arrayList.isEmpty()) {
                bundle.putParcelableArray("items", new Bundle[0]);
            } else {
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof Bundle) {
                        Bundle bundle2 = (Bundle) next;
                        coerceLongNumericParams(bundle2);
                        arrayList2.add(bundle2);
                    }
                }
                bundle.putParcelableArray("items", (Parcelable[]) arrayList2.toArray(new Bundle[0]));
            }
        }
        coerceLongNumericParams(bundle);
        coerceSuccessParamToLong(bundle);
        if (bundle.containsKey(FirebaseAnalytics.Param.EXTEND_SESSION)) {
            bundle.putLong(FirebaseAnalytics.Param.EXTEND_SESSION, (long) bundle.getDouble(FirebaseAnalytics.Param.EXTEND_SESSION));
        }
        return bundle;
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void getAppInstanceId(Promise promise) {
        FirebaseAnalytics.getInstance((Context) this.module.f6811b).getAppInstanceId().addOnCompleteListener(new C1930b6(11, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void getSessionId(Promise promise) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Handler handler = new Handler(Looper.getMainLooper());
        RunnableC10383c01 runnableC10383c01 = new RunnableC10383c01(8, atomicBoolean, promise);
        handler.postDelayed(runnableC10383c01, GET_SESSION_ID_TIMEOUT_MS);
        FirebaseAnalytics.getInstance((Context) this.module.f6811b).getSessionId().addOnCompleteListener(new C0281EH(handler, runnableC10383c01, atomicBoolean, promise, 2));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithEmailAddress(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithEmailAddress is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithHashedEmailAddress(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithHashedEmailAddress is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithHashedPhoneNumber(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithHashedPhoneNumber is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void initiateOnDeviceConversionMeasurementWithPhoneNumber(String str, Promise promise) {
        promise.reject("platform-unsupported", "initiateOnDeviceConversionMeasurementWithPhoneNumber is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void logEvent(String str, ReadableMap readableMap, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        Bundle bundle = toBundle(readableMap);
        c10496cj2.getClass();
        Tasks.call(new CallableC7701mr(c10496cj2, str, bundle, 3)).addOnCompleteListener(new C1930b6(8, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void logTransaction(String str, Promise promise) {
        promise.reject("platform-unsupported", "logTransaction is only supported on iOS");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void resetAnalyticsData(Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        c10496cj2.getClass();
        Tasks.call(new CallableC7767nr(c10496cj2, 8)).addOnCompleteListener(new C1930b6(10, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setAnalyticsCollectionEnabled(boolean z, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        Boolean valueOf = Boolean.valueOf(z);
        c10496cj2.getClass();
        Tasks.call(new CallableC6414d9(10, c10496cj2, valueOf)).addOnCompleteListener(new C1930b6(9, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setConsent(ReadableMap readableMap, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        Bundle bundle = Arguments.toBundle(readableMap);
        c10496cj2.getClass();
        Tasks.call(new CallableC10170aj2(c10496cj2, bundle, 1)).addOnCompleteListener(new C1930b6(12, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setDefaultEventParameters(ReadableMap readableMap, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        Bundle bundle = toBundle(readableMap);
        c10496cj2.getClass();
        Tasks.call(new CallableC10170aj2(c10496cj2, bundle, 2)).addOnCompleteListener(new C1930b6(6, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setSessionTimeoutDuration(double d, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        c10496cj2.getClass();
        Tasks.call(new CallableC10333bj2(c10496cj2, (long) d, 0)).addOnCompleteListener(new C1930b6(4, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setUserId(String str, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        c10496cj2.getClass();
        Tasks.call(new CallableC6414d9(11, c10496cj2, str)).addOnCompleteListener(new C1930b6(3, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setUserProperties(ReadableMap readableMap, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        Bundle bundle = Arguments.toBundle(readableMap);
        c10496cj2.getClass();
        Tasks.call(new CallableC10170aj2(c10496cj2, bundle, 0)).addOnCompleteListener(new C1930b6(7, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAnalyticsSpec
    public void setUserProperty(String str, String str2, Promise promise) {
        C10496cj2 c10496cj2 = this.module;
        c10496cj2.getClass();
        Tasks.call(new CallableC7701mr(c10496cj2, str, str2, 4)).addOnCompleteListener(new C1930b6(5, promise));
    }
}
