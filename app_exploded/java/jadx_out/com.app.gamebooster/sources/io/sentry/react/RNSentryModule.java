package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.MimeTypes;
import com.facebook.hermes.instrumentation.HermesSamplingProfiler;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import io.sentry.AbstractC6855S1;
import io.sentry.C6787B0;
import io.sentry.C6864U2;
import io.sentry.C7245m2;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7168f0;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.android.core.C6891A0;
import io.sentry.android.core.C6903G0;
import io.sentry.android.core.C6950e;
import io.sentry.android.core.C6954g;
import io.sentry.android.core.C7026v;
import io.sentry.android.core.C7028w;
import io.sentry.android.core.C7031x0;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.ViewHierarchyEventProcessor;
import io.sentry.android.core.internal.util.C6981e;
import io.sentry.android.core.internal.util.C6992p;
import io.sentry.android.core.performance.C7009c;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.protocol.C7280J;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7388d;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000.C11869l61;
import p000.C12928re0;
import p000.RunnableC12808qs1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RNSentryModule extends NativeRNSentrySpec {
    private final C7328g impl;

    public RNSentryModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.impl = new C7328g(reactApplicationContext);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void addBreadcrumb(ReadableMap readableMap) {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C7325e(0, readableMap));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void addFeatureFlag(String str, boolean z) {
        this.impl.getClass();
        AbstractC6855S1.m30601d().mo30557g(str, Boolean.valueOf(z));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void addListener(String str) {
        this.impl.getClass();
        C7328g.f49221r.mo30505i(EnumC7361t2.ERROR, "addListener of NativeEventEmitter can't be used on Android!", new Object[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00f4, code lost:
    
        if (r12 == 1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00f7, code lost:
    
        if (r12 == 2) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00fa, code lost:
    
        if (r12 == 3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00fd, code lost:
    
        if (r12 == 4) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x011b, code lost:
    
        if (r14 != r6) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x011e, code lost:
    
        r4 = new byte[r14];
        java.lang.System.arraycopy(r8, 0, r4, 0, r14);
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0129, code lost:
    
        if (r21.hasKey("hardCrashed") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x012f, code lost:
    
        if (r21.getBoolean("hardCrashed") != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0132, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0133, code lost:
    
        io.sentry.android.core.AbstractC6925S.m30748e(r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0137, code lost:
    
        io.sentry.react.C7328g.f49221r.mo30505i(io.sentry.EnumC7361t2.ERROR, "Error while capturing envelope", new java.lang.Object[0]);
        r22.resolve(java.lang.Boolean.FALSE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0100, code lost:
    
        r4 = r14 + 1;
        r8[r14] = (byte) (r13 >> 10);
        r14 = r14 + 2;
        r8[r4] = (byte) (r13 >> 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0111, code lost:
    
        r8[r14] = (byte) (r13 >> 4);
        r14 = r14 + 1;
     */
    @Override // io.sentry.react.NativeRNSentrySpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void captureEnvelope(java.lang.String r20, com.facebook.react.bridge.ReadableMap r21, com.facebook.react.bridge.Promise r22) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.RNSentryModule.captureEnvelope(java.lang.String, com.facebook.react.bridge.ReadableMap, com.facebook.react.bridge.Promise):void");
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void captureReplay(boolean z, Promise promise) {
        C7307w mo30489p;
        this.impl.getClass();
        AbstractC6855S1.m30601d().mo30560j().getReplayController().mo30429C(Boolean.valueOf(z));
        InterfaceC7168f0 m30754k = AbstractC6925S.m30754k();
        promise.resolve((m30754k == null || (mo30489p = m30754k.mo30489p()) == C7307w.f49159b) ? null : mo30489p.m31222a());
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void captureScreenshot(Promise promise) {
        byte[] bArr;
        C7328g c7328g = this.impl;
        C7322b c7322b = C7328g.f49221r;
        Activity currentActivity = c7328g.f49225a.getCurrentActivity();
        if (currentActivity == null) {
            c7322b.mo30505i(EnumC7361t2.WARNING, "CurrentActivity is null, can't capture screenshot.", new Object[0]);
            promise.resolve(null);
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        byte[][] bArr2 = {new byte[0]};
        RunnableC12808qs1 runnableC12808qs1 = new RunnableC12808qs1(bArr2, currentActivity, countDownLatch, 25);
        if (UiThreadUtil.isOnUiThread()) {
            runnableC12808qs1.run();
        } else {
            UiThreadUtil.runOnUiThread(runnableC12808qs1);
        }
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
            bArr = bArr2[0];
        } catch (InterruptedException unused) {
            c7322b.mo30505i(EnumC7361t2.ERROR, "Screenshot process was interrupted.", new Object[0]);
            bArr = new byte[0];
        }
        if (bArr == null || bArr.length == 0) {
            c7322b.mo30505i(EnumC7361t2.WARNING, "Screenshot is null, screen was not captured.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (byte b : bArr) {
            writableNativeArray.pushInt(b);
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("contentType", MimeTypes.IMAGE_PNG);
        writableNativeMap.putArray("data", writableNativeArray);
        writableNativeMap.putString("filename", "screenshot.png");
        WritableNativeArray writableNativeArray2 = new WritableNativeArray();
        writableNativeArray2.pushMap(writableNativeMap);
        promise.resolve(writableNativeArray2);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void clearBreadcrumbs() {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C6787B0(19));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void closeNativeSdk(Promise promise) {
        String str;
        FrameMetricsAggregator frameMetricsAggregator;
        C7328g c7328g = this.impl;
        c7328g.getClass();
        AbstractC6855S1.m30599b();
        if (c7328g.f49230f && (frameMetricsAggregator = c7328g.f49227c) != null) {
            frameMetricsAggregator.m9576b();
            c7328g.f49227c = null;
        }
        C6992p c6992p = c7328g.f49228d;
        if (c6992p != null && (str = c7328g.f49229e) != null) {
            c6992p.m30844c(str);
        }
        c7328g.f49228d = null;
        c7328g.f49229e = null;
        promise.resolve(Boolean.TRUE);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void crash() {
        this.impl.getClass();
        throw new RuntimeException("TEST - Sentry Client Crash (only works in release mode)");
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void crashedLastRun(Promise promise) {
        this.impl.getClass();
        promise.resolve(AbstractC6855S1.m30601d().mo30575z());
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void disableNativeFramesTracking() {
        String str;
        FrameMetricsAggregator frameMetricsAggregator;
        C7328g c7328g = this.impl;
        if (c7328g.f49230f && (frameMetricsAggregator = c7328g.f49227c) != null) {
            frameMetricsAggregator.m9576b();
            c7328g.f49227c = null;
        }
        C6992p c6992p = c7328g.f49228d;
        if (c6992p != null && (str = c7328g.f49229e) != null) {
            c6992p.m30844c(str);
        }
        c7328g.f49228d = null;
        c7328g.f49229e = null;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void disableShakeDetection() {
        C7328g c7328g = this.impl;
        c7328g.getClass();
        try {
            C6903G0 c6903g0 = c7328g.f49238n;
            if (c6903g0 != null) {
                c6903g0.m30715d();
                c7328g.f49238n = null;
            }
        } catch (Throwable th) {
            C7328g.f49221r.mo30504f(EnumC7361t2.WARNING, "Failed to stop shake detection.", th);
            c7328g.f49238n = null;
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void enableNativeFramesTracking() {
        C6992p frameMetricsCollector;
        String str;
        C7328g c7328g = this.impl;
        C7322b c7322b = C7328g.f49221r;
        c7328g.f49230f = true;
        c7328g.f49227c = new FrameMetricsAggregator();
        Activity currentActivity = c7328g.f49225a.getCurrentActivity();
        FrameMetricsAggregator frameMetricsAggregator = c7328g.f49227c;
        if (frameMetricsAggregator == null || currentActivity == null) {
            c7322b.mo30505i(EnumC7361t2.INFO, "currentActivity isn't available.", new Object[0]);
        } else {
            try {
                frameMetricsAggregator.m9575a(currentActivity);
                c7322b.mo30505i(EnumC7361t2.INFO, "FrameMetricsAggregator installed.", new Object[0]);
            } catch (Throwable unused) {
                c7322b.mo30505i(EnumC7361t2.ERROR, "Error adding Activity to frameMetricsAggregator.", new Object[0]);
            }
        }
        try {
            C6864U2 mo30560j = AbstractC6855S1.m30601d().mo30560j();
            if (!(mo30560j instanceof SentryAndroidOptions) || (frameMetricsCollector = ((SentryAndroidOptions) mo30560j).getFrameMetricsCollector()) == null) {
                return;
            }
            C6992p c6992p = c7328g.f49228d;
            if (c6992p != null && (str = c7328g.f49229e) != null) {
                c6992p.m30844c(str);
            }
            c7328g.f49228d = null;
            c7328g.f49229e = null;
            String m30843b = frameMetricsCollector.m30843b(new C7324d());
            if (m30843b != null) {
                c7328g.f49228d = frameMetricsCollector;
                c7328g.f49229e = m30843b;
                c7322b.mo30505i(EnumC7361t2.INFO, "SentryFrameMetricsCollector listener installed.", new Object[0]);
            }
        } catch (Throwable unused2) {
            c7322b.mo30505i(EnumC7361t2.WARNING, "Error starting frame metrics collection.", new Object[0]);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void enableShakeDetection() {
        C7328g c7328g = this.impl;
        C7322b c7322b = C7328g.f49221r;
        if (c7328g.f49238n != null) {
            return;
        }
        try {
            ReactApplicationContext reactApplicationContext = c7328g.f49225a;
            C6903G0 c6903g0 = new C6903G0(c7322b);
            c7328g.f49238n = c6903g0;
            c6903g0.m30714c(reactApplicationContext, new C7327f(c7328g));
        } catch (Throwable th) {
            c7322b.mo30504f(EnumC7361t2.WARNING, "Failed to start shake detection.", th);
            c7328g.f49238n = null;
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void encodeToBase64(ReadableArray readableArray, Promise promise) {
        this.impl.getClass();
        byte[] bArr = new byte[readableArray.size()];
        for (int i = 0; i < readableArray.size(); i++) {
            bArr[i] = (byte) readableArray.getInt(i);
        }
        promise.resolve(Base64.encodeToString(bArr, 0));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchModules(Promise promise) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.impl.f49225a.getResources().getAssets().open("modules.json"));
            try {
                byte[] bArr = new byte[bufferedInputStream.available()];
                bufferedInputStream.read(bArr);
                bufferedInputStream.close();
                promise.resolve(new String(bArr, C7328g.f49223t));
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.resolve(null);
        } catch (Throwable unused2) {
            C7328g.f49221r.mo30505i(EnumC7361t2.WARNING, "Fetching JS Modules failed.", new Object[0]);
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeAppStart(Promise promise) {
        this.impl.getClass();
        C7013g m30851c = C7013g.m30851c();
        C7013g m30851c2 = C7013g.m30851c();
        ArrayList arrayList = new ArrayList();
        C7014h c7014h = new C7014h();
        C7014h c7014h2 = m30851c2.f48173d;
        long j = c7014h2.f48195b;
        long j2 = c7014h2.f48196c;
        long j3 = C7013g.f48168y;
        c7014h.f48194a = "Process Initialization";
        c7014h.f48195b = j;
        c7014h.f48196c = j2;
        c7014h.f48197d = j3;
        AbstractC6925S.m30746c(c7014h, arrayList);
        AbstractC6925S.m30746c(m30851c2.f48175f, arrayList);
        ArrayList arrayList2 = new ArrayList(m30851c2.f48176g.values());
        Collections.sort(arrayList2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            AbstractC6925S.m30746c((C7014h) it.next(), arrayList);
        }
        ArrayList arrayList3 = new ArrayList(m30851c2.f48177h);
        Collections.sort(arrayList3);
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C7009c c7009c = (C7009c) it2.next();
            AbstractC6925S.m30746c(c7009c.f48162a, arrayList);
            AbstractC6925S.m30746c(c7009c.f48163b, arrayList);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("spans", arrayList);
        hashMap.put("type", m30851c2.f48170a.toString().toLowerCase(Locale.ROOT));
        if (c7014h2.m30863d()) {
            hashMap.put("app_start_timestamp_ms", Long.valueOf(c7014h2.f48195b));
        }
        C7322b c7322b = C7328g.f49221r;
        if (!Boolean.TRUE.equals(m30851c.f48171b)) {
            c7322b.mo30505i(EnumC7361t2.WARNING, "Invalid app start data: app not launched in foreground.", new Object[0]);
            promise.resolve(null);
            return;
        }
        WritableMap writableMap = (WritableMap) AbstractC7323c.m31234a(hashMap);
        long j4 = m30851c.f48173d.f48195b;
        long j5 = C7328g.f49224u;
        boolean z = j5 > 0 && j5 == j4;
        writableMap.putBoolean("has_fetched", z);
        if (C7328g.f49224u < 0) {
            c7322b.mo30505i(EnumC7361t2.DEBUG, "App Start data reported to the RN layer for the first time.", new Object[0]);
        } else if (z) {
            c7322b.mo30505i(EnumC7361t2.DEBUG, "App Start data already fetched from native before.", new Object[0]);
        } else {
            c7322b.mo30505i(EnumC7361t2.DEBUG, "App Start data updated, reporting to the RN layer again.", new Object[0]);
        }
        C7328g.f49224u = j4;
        m30851c.m30856d();
        promise.resolve(writableMap);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeDeviceContexts(Promise promise) {
        C7328g c7328g = this.impl;
        c7328g.getClass();
        C6864U2 mo30560j = AbstractC6855S1.m30601d().mo30560j();
        Context applicationContext = c7328g.f49225a.getApplicationContext();
        InterfaceC7168f0 m30754k = AbstractC6925S.m30754k();
        if (!(mo30560j instanceof SentryAndroidOptions)) {
            promise.resolve(null);
            return;
        }
        if (applicationContext == null) {
            promise.resolve(null);
            return;
        }
        HashMap m30767x = AbstractC6925S.m30767x(applicationContext, (SentryAndroidOptions) mo30560j, m30754k);
        Object obj = m30767x.get("breadcrumbs");
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (obj2 instanceof Map) {
                    Map map = (Map) obj2;
                    if (!"react-native".equals(map.get("origin"))) {
                        arrayList.add(map);
                    }
                }
            }
            m30767x.put("breadcrumbs", arrayList);
        }
        promise.resolve(AbstractC7323c.m31234a(m30767x));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeFrames(Promise promise) {
        FrameMetricsAggregator frameMetricsAggregator;
        int i;
        int i2;
        int i3;
        C7328g c7328g = this.impl;
        if (!c7328g.f49230f || (frameMetricsAggregator = c7328g.f49227c) == null) {
            promise.resolve(null);
            return;
        }
        try {
            SparseIntArray sparseIntArray = ((SparseIntArray[]) frameMetricsAggregator.f20823a.f20129b)[0];
            if (sparseIntArray != null) {
                i = 0;
                i2 = 0;
                i3 = 0;
                for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                    int keyAt = sparseIntArray.keyAt(i4);
                    int valueAt = sparseIntArray.valueAt(i4);
                    i += valueAt;
                    if (keyAt > 700) {
                        i3 += valueAt;
                    } else if (keyAt > 16) {
                        i2 += valueAt;
                    }
                }
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            WritableMap createMap = Arguments.createMap();
            createMap.putInt("totalFrames", i);
            createMap.putInt("slowFrames", i2);
            createMap.putInt("frozenFrames", i3);
            promise.resolve(createMap);
        } catch (Throwable unused) {
            C7328g.f49221r.mo30505i(EnumC7361t2.WARNING, "Error fetching native frames.", new Object[0]);
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeFramesDelay(double d, double d2, Promise promise) {
        C7328g c7328g = this.impl;
        c7328g.getClass();
        try {
            long nanoTime = System.nanoTime();
            double currentTimeMillis = System.currentTimeMillis() / 1000.0d;
            double d3 = currentTimeMillis - d;
            double d4 = currentTimeMillis - d2;
            if (d3 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d4 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                long j = (long) (d3 * 1.0E9d);
                if (j <= nanoTime) {
                    long j2 = (long) (d4 * 1.0E9d);
                    if (j2 <= nanoTime) {
                        long j3 = nanoTime - j;
                        long j4 = nanoTime - j2;
                        C6992p c6992p = c7328g.f49228d;
                        if (c6992p == null) {
                            promise.resolve(null);
                            return;
                        }
                        double d5 = c6992p.m30842a(j3, j4).f47684a;
                        if (d5 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            promise.resolve(Double.valueOf(d5));
                            return;
                        } else {
                            promise.resolve(null);
                            return;
                        }
                    }
                }
            }
            promise.resolve(null);
        } catch (Throwable unused) {
            C7328g.f49221r.mo30505i(EnumC7361t2.WARNING, "Error fetching native frames delay.", new Object[0]);
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeLogAttributes(Promise promise) {
        C7328g c7328g = this.impl;
        c7328g.getClass();
        C6864U2 mo30560j = AbstractC6855S1.m30601d().mo30560j();
        Context applicationContext = c7328g.f49225a.getApplicationContext();
        InterfaceC7168f0 m30754k = AbstractC6925S.m30754k();
        if (!(mo30560j instanceof SentryAndroidOptions) || applicationContext == null) {
            promise.resolve(null);
            return;
        }
        Object obj = AbstractC6925S.m30767x(applicationContext, (SentryAndroidOptions) mo30560j, m30754k).get("contexts");
        if (!(obj instanceof Map)) {
            promise.resolve(null);
            return;
        }
        Map map = (Map) obj;
        HashMap hashMap = new HashMap();
        if (map.containsKey(C4933c7.f34616F)) {
            hashMap.put(C4933c7.f34616F, map.get(C4933c7.f34616F));
        }
        if (map.containsKey(C5126m4.i.f35930J)) {
            hashMap.put(C5126m4.i.f35930J, map.get(C5126m4.i.f35930J));
        }
        hashMap.put("release", mo30560j.getRelease());
        HashMap hashMap2 = new HashMap();
        hashMap2.put("contexts", hashMap);
        promise.resolve(AbstractC7323c.m31234a(hashMap2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public String fetchNativePackageName() {
        return this.impl.f49226b.packageName;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeRelease(Promise promise) {
        C7328g c7328g = this.impl;
        c7328g.getClass();
        WritableMap createMap = Arguments.createMap();
        PackageInfo packageInfo = c7328g.f49226b;
        createMap.putString("id", packageInfo.packageName);
        createMap.putString("version", packageInfo.versionName);
        createMap.putString("build", String.valueOf(packageInfo.versionCode));
        promise.resolve(createMap);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchNativeSdkInfo(Promise promise) {
        this.impl.getClass();
        C7305u sdkVersion = AbstractC6855S1.m30601d().mo30560j().getSdkVersion();
        if (sdkVersion == null) {
            promise.resolve(null);
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putString("name", sdkVersion.f49147a);
        writableNativeMap.putString("version", sdkVersion.f49148b);
        promise.resolve(writableNativeMap);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public WritableMap fetchNativeStackFramesBy(ReadableArray readableArray) {
        return null;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void fetchViewHierarchy(Promise promise) {
        Activity currentActivity = this.impl.f49225a.getCurrentActivity();
        C7322b c7322b = C7328g.f49221r;
        C7280J m30786b = ViewHierarchyEventProcessor.m30786b(currentActivity, new ArrayList(0), C6981e.f48074a, c7322b);
        if (m30786b == null) {
            c7322b.mo30505i(EnumC7361t2.ERROR, "Could not get ViewHierarchy.", new Object[0]);
            promise.resolve(null);
            return;
        }
        byte[] m31289c = AbstractC7388d.m31289c(AbstractC6855S1.m30601d().mo30560j().getSerializer(), c7322b, m30786b);
        if (m31289c == null) {
            c7322b.mo30505i(EnumC7361t2.ERROR, "Could not serialize ViewHierarchy.", new Object[0]);
            promise.resolve(null);
        } else {
            if (m31289c.length < 1) {
                c7322b.mo30505i(EnumC7361t2.ERROR, "Got empty bytes array after serializing ViewHierarchy.", new Object[0]);
                promise.resolve(null);
                return;
            }
            WritableNativeArray writableNativeArray = new WritableNativeArray();
            for (byte b : m31289c) {
                writableNativeArray.pushInt(b);
            }
            promise.resolve(writableNativeArray);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public String getCurrentReplayId() {
        C7307w mo30489p;
        this.impl.getClass();
        InterfaceC7168f0 m30754k = AbstractC6925S.m30754k();
        if (m30754k == null || (mo30489p = m30754k.mo30489p()) == C7307w.f49159b) {
            return null;
        }
        return mo30489p.m31222a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        if (r4.equals(r6.toLowerCase(r5) + ".fileprovider") != false) goto L75;
     */
    @Override // io.sentry.react.NativeRNSentrySpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getDataFromUri(java.lang.String r10, com.facebook.react.bridge.Promise r11) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.RNSentryModule.getDataFromUri(java.lang.String, com.facebook.react.bridge.Promise):void");
    }

    @Override // io.sentry.react.NativeRNSentrySpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeRNSentrySpec.NAME;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void getNewScreenTimeToDisplay(Promise promise) {
        C6891A0 c6891a0 = this.impl.f49240p;
        C12928re0 c12928re0 = AbstractC7337p.f49262a;
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            promise.reject("GetTimeToDisplay is not able to measure the time to display: Main looper not available.");
        } else {
            new Handler(mainLooper).post(new RunnableC6909J0(11, c6891a0, promise));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void initNativeReactNavigationNewFrameTracking(Promise promise) {
        AbstractC1831x supportFragmentManager;
        C7328g c7328g = this.impl;
        C7332k c7332k = new C7332k(C7328g.f49222s, c7328g.f49237m, C7328g.f49221r);
        FragmentActivity fragmentActivity = (FragmentActivity) c7328g.f49225a.getCurrentActivity();
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        supportFragmentManager.m9861W(c7332k);
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void initNativeSdk(ReadableMap readableMap, Promise promise) {
        WeakReference weakReference;
        C7328g c7328g = this.impl;
        C7322b c7322b = C7328g.f49221r;
        C7322b c7322b2 = C7328g.f49220q;
        ReactApplicationContext reactApplicationContext = c7328g.f49225a;
        if (reactApplicationContext != null) {
            c7322b2.getClass();
            weakReference = new WeakReference(reactApplicationContext);
        } else {
            weakReference = null;
        }
        c7322b2.f49215b = weakReference;
        try {
            Context applicationContext = reactApplicationContext.getApplicationContext();
            if (applicationContext == null) {
                c7322b.mo30505i(EnumC7361t2.ERROR, "ApplicationContext is null, using ReactApplicationContext fallback.", new Object[0]);
                applicationContext = reactApplicationContext;
            }
            AbstractC7323c.m31235b(applicationContext, readableMap, reactApplicationContext.getCurrentActivity(), new C7031x0(1), c7322b);
            try {
                RNSentryTurboModulePerfTracker.m31232b(readableMap.hasKey("enableTurboModuleTracking") && readableMap.getType("enableTurboModuleTracking") == ReadableType.Boolean && readableMap.getBoolean("enableTurboModuleTracking"));
            } catch (Throwable th) {
                c7322b.mo30505i(EnumC7361t2.WARNING, "Failed to toggle TurboModule perf tracking: " + th.getMessage(), new Object[0]);
            }
            promise.resolve(Boolean.TRUE);
        } catch (Throwable th2) {
            c7322b.mo30504f(EnumC7361t2.ERROR, "Failed to initialize Sentry Android SDK", th2);
            promise.reject("SentryReactNative", th2.getMessage(), th2);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        C7328g c7328g = this.impl;
        C7322b c7322b = C7328g.f49221r;
        if (c7328g.f49232h.getAndSet(false)) {
            C7028w c7028w = (C7028w) c7328g.f49231g.getAndSet(null);
            try {
                HermesSamplingProfiler.disable();
                c7322b.mo30505i(EnumC7361t2.INFO, "Stopped Hermes sampling profiler on React instance destroy.", new Object[0]);
            } catch (Throwable th) {
                c7322b.mo30505i(EnumC7361t2.WARNING, "Failed to stop Hermes sampling profiler on teardown: " + th, new Object[0]);
            }
            if (c7028w != null) {
                try {
                    C7026v m30885a = c7028w.m30885a(null, false);
                    if (m30885a != null) {
                        File file = m30885a.f48243c;
                        if (file != null) {
                            try {
                                file.delete();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    c7322b.mo30505i(EnumC7361t2.WARNING, "AndroidProfiler cleanup failed during invalidate: " + th2, new Object[0]);
                }
            }
        }
        super.invalidate();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void pauseAppHangTracking() {
        this.impl.getClass();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void popTimeToDisplayFor(String str, Promise promise) {
        this.impl.getClass();
        if (str != null) {
            promise.resolve((Double) AbstractC7337p.f49262a.remove(str));
        } else {
            promise.resolve(null);
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void removeAttribute(String str) {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C6950e(str, 2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void removeContext(String str) {
        this.impl.getClass();
        if (str == null) {
            C7328g.f49221r.mo30505i(EnumC7361t2.ERROR, "RNSentry.removeContext called with null key, can't remove context.", new Object[0]);
        } else {
            AbstractC6855S1.m30600c(null, new C6950e(str, 1));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void removeListeners(double d) {
        this.impl.getClass();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void resumeAppHangTracking() {
        this.impl.getClass();
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public boolean setActiveSpanId(String str) {
        this.impl.getClass();
        AbstractC7337p.f49263b = str;
        return true;
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setAttribute(String str, String str2) {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C11869l61(str, str2, 2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setAttributes(ReadableMap readableMap) {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C7325e(1, readableMap));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setContext(String str, ReadableMap readableMap) {
        this.impl.getClass();
        if (str == null) {
            C7328g.f49221r.mo30505i(EnumC7361t2.ERROR, "RNSentry.setContext called with null key, can't change context.", new Object[0]);
        } else {
            AbstractC6855S1.m30600c(null, new C6954g(9, readableMap, str));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setExtra(String str, String str2) {
        this.impl.getClass();
        if (str == null || str2 == null) {
            C7328g.f49221r.mo30505i(EnumC7361t2.ERROR, "RNSentry.setExtra called with null key or value, can't change extra.", new Object[0]);
        } else {
            AbstractC6855S1.m30600c(null, new C11869l61(str, str2, 1));
        }
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setTag(String str, String str2) {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C11869l61(str, str2, 3));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public void setUser(ReadableMap readableMap, ReadableMap readableMap2) {
        this.impl.getClass();
        AbstractC6855S1.m30600c(null, new C6954g(8, readableMap, readableMap2));
    }

    @Override // io.sentry.react.NativeRNSentrySpec
    public WritableMap startProfiling(boolean z) {
        C7328g c7328g = this.impl;
        AtomicBoolean atomicBoolean = c7328g.f49232h;
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        AtomicReference atomicReference = c7328g.f49231g;
        if (atomicReference.get() == null && z) {
            C7322b c7322b = C7328g.f49221r;
            ReactApplicationContext reactApplicationContext = c7328g.f49225a;
            if (c7328g.f49236l == null) {
                c7328g.f49236l = new C7245m2();
            }
            if (c7328g.f49235k == null) {
                c7328g.f49235k = new File(reactApplicationContext.getCacheDir(), "sentry/react").getAbsolutePath();
            }
            File file = new File(c7328g.f49235k, "profiling_trace");
            file.mkdirs();
            String absolutePath = file.getAbsolutePath();
            C6992p c6992p = null;
            try {
                C6864U2 mo30560j = AbstractC6855S1.m30601d().mo30560j();
                if (mo30560j instanceof SentryAndroidOptions) {
                    c6992p = ((SentryAndroidOptions) mo30560j).getFrameMetricsCollector();
                }
            } catch (Throwable unused) {
            }
            if (c6992p == null) {
                c6992p = new C6992p(reactApplicationContext, c7322b, C7328g.f49222s);
            }
            atomicReference.set(new C7028w(absolutePath, ((int) TimeUnit.SECONDS.toMicros(1L)) / 101, c6992p, new C7327f(c7328g), c7322b));
        }
        try {
            HermesSamplingProfiler.disable();
            HermesSamplingProfiler.enable();
            atomicBoolean.set(true);
            C7028w c7028w = (C7028w) atomicReference.get();
            if (c7028w != null) {
                c7028w.m30887c();
            }
            writableNativeMap.putBoolean(C5126m4.i.f35966g0, true);
        } catch (Throwable th) {
            if (atomicBoolean.getAndSet(false)) {
                try {
                    HermesSamplingProfiler.disable();
                } catch (Throwable unused2) {
                }
            }
            writableNativeMap.putBoolean(C5126m4.i.f35966g0, false);
            writableNativeMap.putString("error", th.toString());
        }
        return writableNativeMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.sentry.react.NativeRNSentrySpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.react.bridge.WritableMap stopProfiling() {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.react.RNSentryModule.stopProfiling():com.facebook.react.bridge.WritableMap");
    }
}
