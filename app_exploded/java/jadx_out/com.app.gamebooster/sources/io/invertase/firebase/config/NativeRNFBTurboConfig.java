package io.invertase.firebase.config;

import android.os.Bundle;
import com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.ConfigUpdateListenerRegistration;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigInfo;
import io.invertase.firebase.common.RNFBHandleCollisionException;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import p000.C10660dj2;
import p000.C12850r61;
import p000.C13013s61;
import p000.C13176t61;
import p000.C13992y62;
import p000.C8753Bw1;
import p000.C9568Qz0;
import p000.CallableC10333bj2;
import p000.CallableC6414d9;
import p000.CallableC7701mr;
import p000.RunnableC12808qs1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class NativeRNFBTurboConfig extends NativeRNFBTurboConfigSpec {
    private static final String SERVICE_NAME = "Config";
    private static final C8753Bw1 configUpdateListeners = new C8753Bw1();
    private final C10660dj2 module;

    public NativeRNFBTurboConfig(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.module = new C10660dj2(reactApplicationContext, SERVICE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$activate$0(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithConstants(task.getResult(), str));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureInitialized$7(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithVoidConstants(str));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetch$1(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithVoidConstants(str));
        } else {
            rejectPromiseWithConfigException(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fetchAndActivate$2(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithConstants(task.getResult(), str));
        } else {
            rejectPromiseWithConfigException(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reset$3(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithVoidConstants(str));
        } else {
            rejectPromiseWithConfigException(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setConfigSettings$4(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithVoidConstants(str));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCustomSignals$8(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithVoidConstants(str));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDefaults$5(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithConstants(task.getResult(), str));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDefaultsFromResource$6(Promise promise, String str, Task task) {
        if (task.isSuccessful()) {
            promise.resolve(resultWithConstants(task.getResult(), str));
            return;
        }
        Exception exception = task.getException();
        if (exception == null || !exception.getMessage().equals("resource_not_found")) {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.getException());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "resource_not_found", "The specified resource name was not found.");
        }
    }

    private void rejectPromiseWithConfigException(Promise promise, Exception exc) {
        if (exc == null) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "unknown", "Operation cannot be completed successfully, due to an unknown error.");
        } else if (exc.getCause() instanceof FirebaseRemoteConfigFetchThrottledException) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "throttled", "fetch() operation cannot be completed successfully, due to throttling.", exc.getMessage());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "failure", "fetch() operation cannot be completed successfully.", exc.getMessage());
        }
    }

    private WritableMap resultWithConstants(Object obj, String str) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("result", obj);
        this.module.getClass();
        hashMap.put("constants", C10660dj2.m28866m(str));
        return Arguments.makeNativeMap(hashMap);
    }

    private WritableMap resultWithVoidConstants(String str) {
        HashMap hashMap = new HashMap(1);
        this.module.getClass();
        hashMap.put("constants", C10660dj2.m28866m(str));
        return Arguments.makeNativeMap(hashMap);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void activate(String str, Promise promise) {
        this.module.getClass();
        FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).activate().addOnCompleteListener(new C12850r61(this, promise, str, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void ensureInitialized(String str, Promise promise) {
        this.module.getClass();
        Task<FirebaseRemoteConfigInfo> ensureInitialized = FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).ensureInitialized();
        try {
            Tasks.await(FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).fetchAndActivate());
        } catch (Exception unused) {
        }
        ensureInitialized.addOnCompleteListener(new C12850r61(this, promise, str, 7));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void fetch(String str, double d, Promise promise) {
        C10660dj2 c10660dj2 = this.module;
        c10660dj2.getClass();
        Tasks.call(((C13992y62) c10660dj2.f6810a).m35983a(), new CallableC10333bj2(FirebaseApp.getInstance(str), (long) d, 1)).addOnCompleteListener(new C12850r61(this, promise, str, 3));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void fetchAndActivate(String str, Promise promise) {
        this.module.getClass();
        FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).fetchAndActivate().addOnCompleteListener(new C12850r61(this, promise, str, 6));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public Map<String, Object> getTypedExportedConstants() {
        this.module.getClass();
        return C10660dj2.m28866m(FirebaseApp.DEFAULT_APP_NAME);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        ArrayList arrayList;
        super.invalidate();
        C9568Qz0 c9568Qz0 = configUpdateListeners.f1434a;
        synchronized (c9568Qz0.f12837a) {
            arrayList = new ArrayList(((HashMap) c9568Qz0.f12838b).values());
            ((HashMap) c9568Qz0.f12838b).clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C13013s61 c13013s61 = (C13013s61) it.next();
            if (c13013s61 != null) {
                c13013s61.f56700a.remove();
            }
        }
        ((C13992y62) this.module.f6810a).m35987f();
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void onConfigUpdated(String str) {
        C8753Bw1 c8753Bw1 = configUpdateListeners;
        if (((C13013s61) c8753Bw1.f1434a.m6143m(str)) != null) {
            return;
        }
        ConfigUpdateListenerRegistration addOnConfigUpdateListener = FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).addOnConfigUpdateListener(new C13176t61(str));
        Objects.requireNonNull(addOnConfigUpdateListener);
        C13013s61 c13013s61 = new C13013s61(addOnConfigUpdateListener);
        try {
            c8753Bw1.f1434a.m6133C(str, c13013s61);
        } catch (RNFBHandleCollisionException unused) {
            c13013s61.f56700a.remove();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void removeConfigUpdateRegistration(String str) {
        Object remove;
        C9568Qz0 c9568Qz0 = configUpdateListeners.f1434a;
        synchronized (c9568Qz0.f12837a) {
            remove = ((HashMap) c9568Qz0.f12838b).remove(str);
        }
        C13013s61 c13013s61 = (C13013s61) remove;
        if (c13013s61 != null) {
            c13013s61.f56700a.remove();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void reset(String str, Promise promise) {
        this.module.getClass();
        FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).reset().addOnCompleteListener(new C12850r61(this, promise, str, 8));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void setConfigSettings(String str, ReadableMap readableMap, Promise promise) {
        C10660dj2 c10660dj2 = this.module;
        Bundle bundle = Arguments.toBundle(readableMap);
        c10660dj2.getClass();
        Tasks.call(((C13992y62) c10660dj2.f6810a).m35983a(), new CallableC6414d9(12, bundle, FirebaseApp.getInstance(str))).addOnCompleteListener(new C12850r61(this, promise, str, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void setCustomSignals(String str, ReadableMap readableMap, Promise promise) {
        C10660dj2 c10660dj2 = this.module;
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        c10660dj2.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((C13992y62) c10660dj2.f6810a).m35983a().execute(new RunnableC12808qs1(hashMap, FirebaseApp.getInstance(str), taskCompletionSource, 8));
        taskCompletionSource.getTask().addOnCompleteListener(new C12850r61(this, promise, str, 2));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void setDefaults(String str, ReadableMap readableMap, Promise promise) {
        C10660dj2 c10660dj2 = this.module;
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        c10660dj2.getClass();
        FirebaseRemoteConfig.getInstance(FirebaseApp.getInstance(str)).setDefaultsAsync(hashMap).addOnCompleteListener(new C12850r61(this, promise, str, 4));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboConfigSpec
    public void setDefaultsFromResource(String str, String str2, Promise promise) {
        C10660dj2 c10660dj2 = this.module;
        c10660dj2.getClass();
        Tasks.call(((C13992y62) c10660dj2.f6810a).m35983a(), new CallableC7701mr(c10660dj2, str2, FirebaseApp.getInstance(str), 5)).addOnCompleteListener(new C12850r61(this, promise, str, 5));
    }
}
