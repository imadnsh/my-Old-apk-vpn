package io.invertase.firebase.app;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.fbreact.specs.NativeRNFBTurboAppSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10075a61;
import p000.AbstractC10698dw1;
import p000.C13132sr2;
import p000.CT1;
import p000.NA1;
import p000.OA1;
import p000.PA1;
import p000.QA1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NativeRNFBTurboApp extends NativeRNFBTurboAppSpec implements LifecycleEventListener {
    private static final String TAG = "App";
    public static final Map<String, String> authDomains = new ConcurrentHashMap();

    public NativeRNFBTurboApp(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public static void configureAuthDomain(String str, String str2) {
        if (str2 == null) {
            authDomains.remove(str);
            return;
        }
        Log.d(TAG, str + " custom authDomain " + str2);
        authDomains.put(str, str2);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void deleteApp(String str, Promise promise) {
        FirebaseApp firebaseApp = FirebaseApp.getInstance(str);
        if (firebaseApp != null) {
            firebaseApp.delete();
            authDomains.remove(str);
        }
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsAddListener(String str) {
        PA1 pa1 = PA1.f11386m;
        synchronized (pa1.f11389c) {
            try {
                pa1.f11398l++;
                if (pa1.f11389c.containsKey(str)) {
                    pa1.f11389c.put(str, Integer.valueOf(((Integer) pa1.f11389c.get(str)).intValue() + 1));
                } else {
                    pa1.f11389c.put(str, 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        pa1.f11387a.post(new OA1(pa1, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsGetListeners(Promise promise) {
        ReactContext reactContext;
        ReactContext reactContext2;
        ReactContext reactContext3;
        PA1 pa1 = PA1.f11386m;
        pa1.getClass();
        WritableMap createMap = Arguments.createMap();
        WritableMap createMap2 = Arguments.createMap();
        synchronized (pa1.f11389c) {
            reactContext = (ReactContext) pa1.f11391e.get();
            reactContext2 = (ReactContext) pa1.f11390d.get();
        }
        if (reactContext == null) {
            reactContext = reactContext2;
        }
        ReactContext m5546f = PA1.m5546f(reactContext);
        synchronized (pa1.f11389c) {
            try {
                pa1.m5552h(m5546f);
                reactContext3 = (ReactContext) pa1.f11390d.get();
                createMap.putInt("listeners", pa1.f11398l);
                createMap.putInt("queued", pa1.f11388b.size());
                createMap.putBoolean("jsReady", pa1.f11397k);
                createMap.putInt("attachedContextHash", reactContext3 == null ? 0 : System.identityHashCode(reactContext3));
                for (Map.Entry entry : pa1.f11389c.entrySet()) {
                    createMap2.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ReactContext m5546f2 = PA1.m5546f(reactContext3);
        createMap.putInt("currentContextHash", m5546f2 != null ? System.identityHashCode(m5546f2) : 0);
        createMap.putMap("events", createMap2);
        promise.resolve(createMap);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsNotifyReady(boolean z) {
        PA1 pa1 = PA1.f11386m;
        synchronized (pa1.f11389c) {
            pa1.f11397k = z;
        }
        pa1.f11387a.post(new OA1(pa1, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsPing(String str, ReadableMap readableMap, Promise promise) {
        PA1 pa1 = PA1.f11386m;
        WritableMap createMap = Arguments.createMap();
        createMap.merge(readableMap);
        pa1.m5551g(new NA1(str, createMap));
        WritableMap createMap2 = Arguments.createMap();
        createMap2.merge(readableMap);
        promise.resolve(createMap2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void eventsRemoveListener(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            PA1 r0 = p000.PA1.f11386m
            java.util.HashMap r1 = r0.f11389c
            monitor-enter(r1)
            java.util.HashMap r2 = r0.f11389c     // Catch: java.lang.Throwable -> L2b
            boolean r2 = r2.containsKey(r7)     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L3b
            java.util.HashMap r2 = r0.f11389c     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r2 = r2.get(r7)     // Catch: java.lang.Throwable -> L2b
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L2b
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L2b
            r3 = 1
            if (r2 <= r3) goto L2d
            if (r8 == 0) goto L1f
            goto L2d
        L1f:
            java.util.HashMap r4 = r0.f11389c     // Catch: java.lang.Throwable -> L2b
            int r5 = r2 + (-1)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L2b
            r4.put(r7, r5)     // Catch: java.lang.Throwable -> L2b
            goto L32
        L2b:
            r7 = move-exception
            goto L3d
        L2d:
            java.util.HashMap r4 = r0.f11389c     // Catch: java.lang.Throwable -> L2b
            r4.remove(r7)     // Catch: java.lang.Throwable -> L2b
        L32:
            int r7 = r0.f11398l     // Catch: java.lang.Throwable -> L2b
            if (r8 == 0) goto L37
            goto L38
        L37:
            r2 = r3
        L38:
            int r7 = r7 - r2
            r0.f11398l = r7     // Catch: java.lang.Throwable -> L2b
        L3b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            return
        L3d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.invertase.firebase.app.NativeRNFBTurboApp.eventsRemoveListener(java.lang.String, boolean):void");
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<FirebaseApp> it = FirebaseApp.getApps(getReactApplicationContext()).iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC10698dw1.m28949a(it.next()));
        }
        hashMap.put("NATIVE_FIREBASE_APPS", arrayList);
        QA1.f12283b.getClass();
        hashMap.put("FIREBASE_RAW_JSON", "{\"analytics_auto_collection_enabled\":false,\"analytics_default_allow_ad_storage\":false,\"analytics_default_allow_analytics_storage\":false,\"analytics_default_allow_ad_user_data\":false,\"analytics_default_allow_ad_personalization_signals\":false}");
        return hashMap;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.addLifecycleEventListener(this);
        PA1.f11386m.m5548c(reactApplicationContext);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void initializeApp(ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        FirebaseOptions.Builder builder = new FirebaseOptions.Builder();
        String string = readableMap2.getString("name");
        builder.setApiKey(readableMap.getString("apiKey"));
        builder.setApplicationId(readableMap.getString(RemoteConfigConstants.RequestFieldKey.APP_ID));
        builder.setProjectId(readableMap.getString("projectId"));
        builder.setDatabaseUrl(readableMap.getString("databaseURL"));
        if (readableMap.hasKey("measurementId")) {
            builder.setGaTrackingId(readableMap.getString("measurementId"));
        }
        builder.setStorageBucket(readableMap.getString("storageBucket"));
        builder.setGcmSenderId(readableMap.getString("messagingSenderId"));
        FirebaseApp initializeApp = string.equals(FirebaseApp.DEFAULT_APP_NAME) ? FirebaseApp.initializeApp(reactApplicationContext, builder.build()) : FirebaseApp.initializeApp(reactApplicationContext, builder.build(), string);
        if (readableMap2.hasKey("automaticDataCollectionEnabled")) {
            initializeApp.setDataCollectionDefaultEnabled(Boolean.valueOf(readableMap2.getBoolean("automaticDataCollectionEnabled")));
        }
        if (readableMap2.hasKey("automaticResourceManagement")) {
            initializeApp.setAutomaticResourceManagementEnabled(readableMap2.getBoolean("automaticResourceManagement"));
        }
        configureAuthDomain(readableMap2.getString("name"), readableMap.getString("authDomain"));
        promise.resolve(Arguments.makeNativeMap(AbstractC10698dw1.m28949a(initializeApp)));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.removeLifecycleEventListener(this);
        PA1 pa1 = PA1.f11386m;
        synchronized (pa1.f11389c) {
            try {
                ReactContext reactContext = (ReactContext) pa1.f11391e.get();
                if (reactContext == reactApplicationContext && pa1.f11390d.get() != reactApplicationContext) {
                    Log.i("RNFB_EMITTER", "Cancelled pending ReactContext@" + System.identityHashCode(reactApplicationContext) + "; attached remains @" + System.identityHashCode(pa1.f11390d.get()));
                    pa1.m5549d();
                    HashMap hashMap = pa1.f11389c;
                    if (pa1.f11393g == null) {
                        pa1.f11397k = false;
                        hashMap.clear();
                        pa1.f11398l = 0;
                        pa1.f11396j = false;
                    } else {
                        hashMap.clear();
                        hashMap.putAll(pa1.f11393g);
                        pa1.f11397k = pa1.f11394h;
                        pa1.f11398l = pa1.f11395i;
                        pa1.m5550e();
                        pa1.f11396j = true;
                    }
                    pa1.f11387a.post(new OA1(pa1, 0));
                } else if (pa1.f11390d.get() == reactApplicationContext) {
                    if (reactContext == null || reactContext == reactApplicationContext) {
                        Log.i("RNFB_EMITTER", "Detached ReactContext@" + System.identityHashCode(reactApplicationContext));
                        pa1.f11390d = new WeakReference(null);
                        pa1.f11397k = false;
                        pa1.f11389c.clear();
                        pa1.f11398l = 0;
                        pa1.m5549d();
                        pa1.m5550e();
                        pa1.f11396j = false;
                    } else {
                        Log.i("RNFB_EMITTER", "Detached ReactContext@" + System.identityHashCode(reactApplicationContext) + "; promoting pending @" + System.identityHashCode(reactContext));
                        pa1.f11390d = new WeakReference(reactContext);
                        pa1.f11391e = new WeakReference(null);
                        pa1.m5550e();
                        pa1.f11396j = false;
                        pa1.f11387a.post(new OA1(pa1, 0));
                    }
                }
            } finally {
            }
        }
        super.invalidate();
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void jsonGetAll(Promise promise) {
        QA1 qa1 = QA1.f12283b;
        qa1.getClass();
        WritableMap createMap = Arguments.createMap();
        JSONObject jSONObject = qa1.f12284a;
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                try {
                    String next = keys.next();
                    CT1.m1196e(createMap, next, jSONObject.get(next));
                } catch (JSONException unused) {
                }
            }
        }
        promise.resolve(createMap);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void metaGetAll(Promise promise) {
        ApplicationInfo applicationInfo;
        Bundle bundle = null;
        try {
            Context context = AbstractC10075a61.f19816h;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null) {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        WritableMap createMap = Arguments.createMap();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                if (str.startsWith("rnfirebase_")) {
                    Object obj = bundle.get(str);
                    if (obj == null) {
                        createMap.putNull(str);
                    } else if (obj instanceof String) {
                        createMap.putString(str, (String) obj);
                    } else if (obj instanceof Boolean) {
                        createMap.putBoolean(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Integer) {
                        createMap.putInt(str, ((Integer) obj).intValue());
                    }
                }
            }
        }
        promise.resolve(createMap);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        PA1.f11386m.m5548c(getReactApplicationContext());
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesClearAll(Promise promise) {
        C13132sr2.f57277c.m34440P().edit().clear().apply();
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesGetAll(Promise promise) {
        WritableMap createMap = Arguments.createMap();
        for (Map.Entry<String, ?> entry : C13132sr2.f57277c.m34440P().getAll().entrySet()) {
            CT1.m1196e(createMap, entry.getKey(), entry.getValue());
        }
        promise.resolve(createMap);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesSetBool(String str, boolean z, Promise promise) {
        C13132sr2.f57277c.m34440P().edit().putBoolean(str, z).apply();
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesSetString(String str, String str2, Promise promise) {
        C13132sr2.f57277c.m34440P().edit().putString(str, str2).apply();
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void removeListeners(double d) {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void setAutomaticDataCollectionEnabled(String str, boolean z) {
        FirebaseApp.getInstance(str).setDataCollectionDefaultEnabled(z);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void setLogLevel(String str) {
    }
}
