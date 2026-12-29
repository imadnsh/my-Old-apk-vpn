package com.app.gamebooster.turbomodule.ramcleaner;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import android.util.Log;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.NativeRamCleanerSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.C10126aS1;
import p000.C13828x61;
import p000.GD0;
import p000.RunnableC10383c01;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/ramcleaner/NativeRamCleanerModule;", "Lcom/app/gamebooster/turbomodule/NativeRamCleanerSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "", "encodeIconToBase64", "(Landroid/graphics/drawable/Drawable;)Ljava/lang/String;", "Landroid/graphics/Bitmap;", "drawableToBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "Lcom/facebook/react/bridge/ReadableArray;", "protectedApps", "Lcom/facebook/react/bridge/WritableMap;", "cleanAndroidRam", "(Lcom/facebook/react/bridge/ReadableArray;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "LTi2;", "getAndroidInstalledApps", "(Lcom/facebook/react/bridge/Promise;)V", "Companion", "x61", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NativeRamCleanerModule extends NativeRamCleanerSpec {
    public static final int $stable = 8;
    public static final C13828x61 Companion = new C13828x61();
    private static final int ICON_SIZE_PX = 96;
    public static final String NAME = "NativeRamCleaner";
    private static final String TAG = "NativeRamCleaner";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeRamCleanerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
    }

    private static final Ti2 cleanAndroidRam$lambda$5(long j, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putDouble("value", j);
        return Ti2.f14964a;
    }

    private final Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                AbstractC10379bz0.m10864p(bitmap, "getBitmap(...)");
                return bitmap;
            }
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth < 1) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight >= 1 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        AbstractC10379bz0.m10864p(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    private final String encodeIconToBase64(Drawable drawable) {
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(drawableToBitmap(drawable), ICON_SIZE_PX, ICON_SIZE_PX, true);
        AbstractC10379bz0.m10864p(createScaledBitmap, "createScaledBitmap(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        createScaledBitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return AbstractC8323vk.m35202m("data:image/png;base64,", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAndroidInstalledApps$lambda$11(NativeRamCleanerModule nativeRamCleanerModule, Promise promise) {
        try {
            PackageManager packageManager = nativeRamCleanerModule.getReactApplicationContext().getPackageManager();
            String packageName = nativeRamCleanerModule.getReactApplicationContext().getPackageName();
            Intent addCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
            AbstractC10379bz0.m10864p(addCategory, "addCategory(...)");
            WritableArray createArray = Arguments.createArray();
            AbstractC10379bz0.m10864p(createArray, "createArray(...)");
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(addCategory, 128);
            AbstractC10379bz0.m10864p(queryIntentActivities, "queryIntentActivities(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : queryIntentActivities) {
                if (!AbstractC10379bz0.m10859k(((ResolveInfo) obj).activityInfo.packageName, packageName)) {
                    arrayList.add(obj);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (hashSet.add(((ResolveInfo) next).activityInfo.packageName)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ResolveInfo resolveInfo = (ResolveInfo) it2.next();
                try {
                    WritableMap createMap = Arguments.createMap();
                    createMap.putString("packageName", resolveInfo.activityInfo.packageName);
                    createMap.putString("appName", resolveInfo.loadLabel(packageManager).toString());
                    Drawable loadIcon = resolveInfo.loadIcon(packageManager);
                    AbstractC10379bz0.m10864p(loadIcon, "loadIcon(...)");
                    createMap.putString(C5126m4.i.f35933K0, nativeRamCleanerModule.encodeIconToBase64(loadIcon));
                    createArray.pushMap(createMap);
                } catch (Throwable unused) {
                }
            }
            Log.d("NativeRamCleaner", "getAndroidInstalledApps — returned " + createArray.size() + " apps");
            WritableMap createMap2 = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
            getAndroidInstalledApps$lambda$11$lambda$10(createArray, createMap2);
            promise.resolve(createMap2);
        } catch (Throwable th) {
            AbstractC6925S.m30752i("NativeRamCleaner", "getAndroidInstalledApps — unexpected error: " + th.getMessage(), th);
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to get installed apps.";
            }
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "GET_INSTALLED_APPS_FAILED");
            m34589g.putString("message", message);
            createMap3.putMap("error", m34589g);
            promise.resolve(createMap3);
        }
    }

    private static final Ti2 getAndroidInstalledApps$lambda$11$lambda$10(WritableArray writableArray, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putArray("value", writableArray);
        return Ti2.f14964a;
    }

    @Override // com.app.gamebooster.turbomodule.NativeRamCleanerSpec
    public WritableMap cleanAndroidRam(ReadableArray protectedApps) {
        AbstractC10379bz0.m10865q(protectedApps, "protectedApps");
        Object systemService = getReactApplicationContext().getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            WritableMap createMap = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, "RAM_CLEAN_FAILED");
            m34589g.putString("message", "ActivityManager not available.");
            createMap.putMap("error", m34589g);
            return createMap;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j = memoryInfo.availMem;
        C10126aS1 c10126aS1 = new C10126aS1();
        int size = protectedApps.size();
        for (int i = 0; i < size; i++) {
            String string = protectedApps.getString(i);
            if (string != null) {
                c10126aS1.add(string);
            }
        }
        C10126aS1 m34104k = AbstractC13019s81.m34104k(c10126aS1);
        ArrayList arrayList = new ArrayList();
        List<PackageInfo> installedPackages = getReactApplicationContext().getPackageManager().getInstalledPackages(0);
        AbstractC10379bz0.m10864p(installedPackages, "getInstalledPackages(...)");
        List<PackageInfo> list = installedPackages;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((PackageInfo) it.next()).packageName);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str = (String) next;
            if (!AbstractC10379bz0.m10859k(str, getReactApplicationContext().getPackageName()) && !m34104k.f20063a.containsKey(str)) {
                arrayList3.add(next);
            }
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            try {
                activityManager.killBackgroundProcesses(str2);
                AbstractC10379bz0.m10862n(str2);
                arrayList.add(str2);
            } catch (Throwable th) {
                AbstractC6925S.m30769z("NativeRamCleaner", "cleanAndroidRam — failed to kill " + str2 + ": " + th.getMessage());
            }
        }
        System.gc();
        Runtime.getRuntime().gc();
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo2);
        long max = Math.max(0L, memoryInfo2.availMem - j);
        StringBuilder m2533o = GD0.m2533o(arrayList.size(), "cleanAndroidRam — killed ", m34104k.mo3213a(), " processes | protected ", " | freed ");
        m2533o.append(max);
        m2533o.append("B");
        Log.d("NativeRamCleaner", m2533o.toString());
        WritableMap createMap2 = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
        cleanAndroidRam$lambda$5(max, createMap2);
        return createMap2;
    }

    @Override // com.app.gamebooster.turbomodule.NativeRamCleanerSpec
    public void getAndroidInstalledApps(Promise promise) {
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        new Thread(new RunnableC10383c01(10, this, promise)).start();
    }
}
