package com.app.gamebooster.turbomodule.apkupdater;

import android.app.Activity;
import android.app.DownloadManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.media3.common.C1848C;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.app.gamebooster.turbomodule.NativeApkUpdaterSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5087k6;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0507He;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC13814x12;
import p000.C10987fk0;
import p000.C6748iG;
import p000.FB1;
import p000.M41;
import p000.N41;
import p000.RunnableC0400G7;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 82\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010&J\u001f\u0010*\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b,\u0010+J\u000f\u0010-\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\b/\u0010.R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u0004\u0018\u00010\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;", "Lcom/app/gamebooster/turbomodule/NativeApkUpdaterSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", C5087k6.c.f35394c, "Lcom/facebook/react/bridge/WritableMap;", "performApkInstall", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "Landroid/net/Uri;", "uri", "Landroid/app/DownloadManager$Request;", "buildRequest", "(Landroid/net/Uri;)Landroid/app/DownloadManager$Request;", "Ljava/io/File;", "targetFile", "()Ljava/io/File;", "Landroid/app/DownloadManager;", "manager", "", "downloadId", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Ljava/util/concurrent/ScheduledFuture;", "schedulePoll", "(Landroid/app/DownloadManager;JLcom/facebook/react/bridge/Promise;)Ljava/util/concurrent/ScheduledFuture;", "bytesDownloaded", "totalBytes", "LTi2;", "emitProgress", "(JJ)V", "Landroid/content/Intent;", "intent", "startActivitySafely", "(Landroid/content/Intent;)V", "canRequestPackageInstallsAndroid", "()Lcom/facebook/react/bridge/WritableMap;", "getInstallerPackageNameAndroid", "openInstallUnknownAppsSettingsAndroid", "url", "downloadApkAndroid", "(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V", "installApkAndroid", "cancelApkDownloadAndroid", "()V", "invalidate", "Ljava/util/concurrent/ScheduledExecutorService;", "pollExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "activeDownloadId", "Ljava/lang/Long;", "getDownloadManager", "()Landroid/app/DownloadManager;", "downloadManager", "Companion", "N41", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativeApkUpdaterModule extends NativeApkUpdaterSpec {
    public static final int $stable = 8;
    private static final String APK_FILE_NAME = "app-update.apk";
    private static final String APK_MIME_TYPE = "application/vnd.android.package-archive";
    public static final N41 Companion = new N41();
    public static final String NAME = "NativeApkUpdater";
    private static final long POLL_INTERVAL_MS = 400;
    private static final String REQUIRED_SCHEME = "https";
    private static final String TAG = "NativeApkUpdater";
    private volatile Long activeDownloadId;
    private final ScheduledExecutorService pollExecutor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeApkUpdaterModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        AbstractC10379bz0.m10864p(newSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor(...)");
        this.pollExecutor = newSingleThreadScheduledExecutor;
        int i = AbstractC0507He.f5919a;
    }

    private static final Ti2 _init_$lambda$1(NativeApkUpdaterModule nativeApkUpdaterModule, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "status");
        WritableMap createMap = Arguments.createMap();
        createMap.putString("status", str);
        createMap.putString("message", str2);
        nativeApkUpdaterModule.emitOnApkInstallStatus(createMap);
        return Ti2.f14964a;
    }

    private final DownloadManager.Request buildRequest(Uri uri) {
        DownloadManager.Request destinationInExternalFilesDir = new DownloadManager.Request(uri).setTitle(APK_FILE_NAME).setMimeType(APK_MIME_TYPE).setAllowedOverMetered(true).setAllowedOverRoaming(true).setNotificationVisibility(0).setDestinationInExternalFilesDir(getReactApplicationContext(), Environment.DIRECTORY_DOWNLOADS, APK_FILE_NAME);
        AbstractC10379bz0.m10864p(destinationInExternalFilesDir, "setDestinationInExternalFilesDir(...)");
        return destinationInExternalFilesDir;
    }

    private static final Ti2 canRequestPackageInstallsAndroid$lambda$2(NativeApkUpdaterModule nativeApkUpdaterModule, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", nativeApkUpdaterModule.getReactApplicationContext().getPackageManager().canRequestPackageInstalls());
        return Ti2.f14964a;
    }

    private final void emitProgress(long bytesDownloaded, long totalBytes) {
        double m29583p = totalBytes > 0 ? C10987fk0.m29583p(bytesDownloaded / totalBytes, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("bytesDownloaded", bytesDownloaded);
        createMap.putDouble("totalBytes", totalBytes);
        createMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, m29583p);
        emitOnApkDownloadProgress(createMap);
    }

    private final DownloadManager getDownloadManager() {
        Object systemService = getReactApplicationContext().getSystemService("download");
        if (systemService instanceof DownloadManager) {
            return (DownloadManager) systemService;
        }
        return null;
    }

    private static final Ti2 getInstallerPackageNameAndroid$lambda$3(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installApkAndroid$lambda$8(Promise promise, NativeApkUpdaterModule nativeApkUpdaterModule, String str) {
        promise.resolve(nativeApkUpdaterModule.performApkInstall(str));
    }

    private static final Ti2 openInstallUnknownAppsSettingsAndroid$lambda$4(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    private final WritableMap performApkInstall(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                String str = "No APK found at " + filePath + ".";
                AbstractC10379bz0.m10865q(str, "message");
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putString(BackendInternalErrorDeserializer.CODE, "APK_FILE_NOT_FOUND");
                createMap2.putString("message", str);
                createMap.putMap("error", createMap2);
                return createMap;
            }
            if (!getReactApplicationContext().getPackageManager().canRequestPackageInstalls()) {
                WritableMap createMap3 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
                WritableMap createMap4 = Arguments.createMap();
                createMap4.putString(BackendInternalErrorDeserializer.CODE, "APK_INSTALL_PERMISSION_DENIED");
                createMap4.putString("message", "The install unknown apps permission has not been granted.");
                createMap3.putMap("error", createMap4);
                return createMap3;
            }
            PackageInstaller packageInstaller = getReactApplicationContext().getPackageManager().getPackageInstaller();
            AbstractC10379bz0.m10864p(packageInstaller, "getPackageInstaller(...)");
            PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
            sessionParams.setAppPackageName(getReactApplicationContext().getPackageName());
            int createSession = packageInstaller.createSession(sessionParams);
            PackageInstaller.Session openSession = packageInstaller.openSession(createSession);
            try {
                OutputStream openWrite = openSession.openWrite(APK_FILE_NAME, 0L, file.length());
                try {
                    FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file), file);
                    try {
                        AbstractC10379bz0.m10862n(openWrite);
                        FB1.m2148T(m31037g, openWrite, 8192);
                        m31037g.close();
                        openSession.fsync(openWrite);
                        openWrite.close();
                        Intent intent = new Intent(getReactApplicationContext(), (Class<?>) AbstractC0507He.class).setAction("com.app.gamebooster.APK_INSTALL_STATUS").setPackage(getReactApplicationContext().getPackageName());
                        AbstractC10379bz0.m10864p(intent, "setPackage(...)");
                        openSession.commit(PendingIntent.getBroadcast(getReactApplicationContext(), createSession, intent, Build.VERSION.SDK_INT >= 31 ? 167772160 : C1848C.BUFFER_FLAG_FIRST_SAMPLE).getIntentSender());
                        openSession.close();
                        WritableMap createMap5 = Arguments.createMap();
                        AbstractC10379bz0.m10864p(createMap5, "createMap(...)");
                        performApkInstall$lambda$13(createMap5);
                        return createMap5;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to commit the package installer session.";
            }
            WritableMap createMap6 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap6, "createMap(...)", BackendInternalErrorDeserializer.CODE, "APK_INSTALL_FAILED");
            m34589g.putString("message", message);
            createMap6.putMap("error", m34589g);
            return createMap6;
        }
    }

    private static final Ti2 performApkInstall$lambda$13(WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putBoolean("value", true);
        return Ti2.f14964a;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivity(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.react");
        p0.startActivity(p1);
    }

    private final ScheduledFuture<?> schedulePoll(DownloadManager manager, long downloadId, Promise promise) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicReference atomicReference = new AtomicReference(null);
        ScheduledFuture<?> scheduleWithFixedDelay = this.pollExecutor.scheduleWithFixedDelay(new M41(atomicBoolean, atomicReference, manager, downloadId, new C6748iG(atomicBoolean, this, atomicReference, promise, 5), this), POLL_INTERVAL_MS, POLL_INTERVAL_MS, TimeUnit.MILLISECONDS);
        atomicReference.set(scheduleWithFixedDelay);
        AbstractC10379bz0.m10862n(scheduleWithFixedDelay);
        return scheduleWithFixedDelay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 schedulePoll$lambda$17(AtomicBoolean atomicBoolean, NativeApkUpdaterModule nativeApkUpdaterModule, AtomicReference atomicReference, Promise promise, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "result");
        if (atomicBoolean.compareAndSet(false, true)) {
            synchronized (nativeApkUpdaterModule) {
                nativeApkUpdaterModule.activeDownloadId = null;
            }
            ScheduledFuture scheduledFuture = (ScheduledFuture) atomicReference.get();
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            promise.resolve(writableMap);
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void schedulePoll$lambda$22(AtomicBoolean atomicBoolean, AtomicReference atomicReference, DownloadManager downloadManager, long j, Function1 function1, NativeApkUpdaterModule nativeApkUpdaterModule) {
        if (atomicBoolean.get()) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) atomicReference.get();
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                return;
            }
            return;
        }
        try {
            Cursor query = downloadManager.query(new DownloadManager.Query().setFilterById(j));
            if (query == null) {
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                WritableMap createMap2 = Arguments.createMap();
                createMap2.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_CANCELLED");
                createMap2.putString("message", "The APK download was cancelled.");
                createMap.putMap("error", createMap2);
                function1.invoke(createMap);
                return;
            }
            try {
                if (!query.moveToFirst()) {
                    WritableMap createMap3 = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
                    WritableMap createMap4 = Arguments.createMap();
                    createMap4.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_CANCELLED");
                    createMap4.putString("message", "The APK download was cancelled.");
                    createMap3.putMap("error", createMap4);
                    function1.invoke(createMap3);
                    query.close();
                    return;
                }
                int i = query.getInt(query.getColumnIndexOrThrow("status"));
                nativeApkUpdaterModule.emitProgress(query.getLong(query.getColumnIndexOrThrow("bytes_so_far")), query.getLong(query.getColumnIndexOrThrow("total_size")));
                if (i == 8) {
                    String string = query.getString(query.getColumnIndexOrThrow("local_uri"));
                    String path = string != null ? Uri.parse(string).getPath() : null;
                    if (path == null) {
                        WritableMap createMap5 = Arguments.createMap();
                        AbstractC10379bz0.m10864p(createMap5, "createMap(...)");
                        WritableMap createMap6 = Arguments.createMap();
                        createMap6.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_FAILED");
                        createMap6.putString("message", "The download finished without a local file path.");
                        createMap5.putMap("error", createMap6);
                        function1.invoke(createMap5);
                    } else {
                        WritableMap createMap7 = Arguments.createMap();
                        AbstractC10379bz0.m10864p(createMap7, "createMap(...)");
                        schedulePoll$lambda$22$lambda$21$lambda$19(path, createMap7);
                        function1.invoke(createMap7);
                    }
                } else if (i == 16) {
                    int i2 = query.getInt(query.getColumnIndexOrThrow("reason"));
                    String str = "The APK download failed (reason " + i2 + ").";
                    AbstractC10379bz0.m10865q(str, "message");
                    WritableMap createMap8 = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap8, "createMap(...)");
                    schedulePoll$lambda$22$lambda$21$lambda$20(i2, createMap8);
                    WritableMap createMap9 = Arguments.createMap();
                    AbstractC10379bz0.m10864p(createMap9, "createMap(...)");
                    WritableMap createMap10 = Arguments.createMap();
                    createMap10.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_FAILED");
                    createMap10.putString("message", str);
                    createMap10.putMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, createMap8);
                    createMap9.putMap("error", createMap10);
                    function1.invoke(createMap9);
                }
                query.close();
            } finally {
            }
        } catch (Throwable th) {
            AbstractC6925S.m30769z("NativeApkUpdater", "schedulePoll — query failed: " + th.getMessage());
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read the APK download status.";
            }
            WritableMap createMap11 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap11, "createMap(...)", BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_FAILED");
            m34589g.putString("message", message);
            createMap11.putMap("error", m34589g);
            function1.invoke(createMap11);
        }
    }

    private static final Ti2 schedulePoll$lambda$22$lambda$21$lambda$19(String str, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$ok");
        writableMap.putString("value", str);
        return Ti2.f14964a;
    }

    private static final Ti2 schedulePoll$lambda$22$lambda$21$lambda$20(int i, WritableMap writableMap) {
        AbstractC10379bz0.m10865q(writableMap, "$this$err");
        writableMap.putInt("reason", i);
        return Ti2.f14964a;
    }

    private final void startActivitySafely(Intent intent) {
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(currentActivity, intent);
        } else {
            intent.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getReactApplicationContext(), intent);
        }
    }

    private final File targetFile() {
        File externalFilesDir = getReactApplicationContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            return new File(externalFilesDir, APK_FILE_NAME);
        }
        return null;
    }

    @Override // com.app.gamebooster.turbomodule.NativeApkUpdaterSpec
    public WritableMap canRequestPackageInstallsAndroid() {
        try {
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            canRequestPackageInstallsAndroid$lambda$2(this, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to check the install unknown apps permission.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "INSTALL_PERMISSION_CHECK_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeApkUpdaterSpec
    public void cancelApkDownloadAndroid() {
        synchronized (this) {
            Long l = this.activeDownloadId;
            if (l != null) {
                long longValue = l.longValue();
                try {
                    DownloadManager downloadManager = getDownloadManager();
                    if (downloadManager != null) {
                        downloadManager.remove(longValue);
                    }
                } catch (Throwable th) {
                    AbstractC6925S.m30769z("NativeApkUpdater", "cancelApkDownloadAndroid — failed to remove download: " + th.getMessage());
                }
            }
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeApkUpdaterSpec
    public void downloadApkAndroid(String url, Promise promise) {
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String obj = AbstractC13814x12.m35628n1(url).toString();
        if (obj.length() <= 0) {
            obj = null;
        }
        Uri parse = obj != null ? Uri.parse(obj) : null;
        if (parse == null || !"https".equalsIgnoreCase(parse.getScheme())) {
            String concat = "Expected an https URL, received: ".concat(url);
            AbstractC10379bz0.m10865q(concat, "message");
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_INVALID_URL");
            createMap2.putString("message", concat);
            createMap.putMap("error", createMap2);
            promise.resolve(createMap);
            return;
        }
        DownloadManager downloadManager = getDownloadManager();
        if (downloadManager == null) {
            WritableMap createMap3 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap3, "createMap(...)", BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_MANAGER_UNAVAILABLE");
            m34589g.putString("message", "DownloadManager is not available on this device.");
            createMap3.putMap("error", m34589g);
            promise.resolve(createMap3);
            return;
        }
        synchronized (this) {
            if (this.activeDownloadId != null) {
                WritableMap createMap4 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap4, "createMap(...)");
                WritableMap createMap5 = Arguments.createMap();
                createMap5.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_ALREADY_RUNNING");
                createMap5.putString("message", "Another APK download is already in flight.");
                createMap4.putMap("error", createMap5);
                promise.resolve(createMap4);
                return;
            }
            try {
                File targetFile = targetFile();
                if (targetFile != null) {
                    File file = targetFile.exists() ? targetFile : null;
                    if (file != null) {
                        file.delete();
                    }
                }
                long enqueue = downloadManager.enqueue(buildRequest(parse));
                this.activeDownloadId = Long.valueOf(enqueue);
                schedulePoll(downloadManager, enqueue, promise);
            } catch (Throwable th) {
                String message = th.getMessage();
                if (message == null) {
                    message = "Failed to enqueue the APK download.";
                }
                WritableMap createMap6 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap6, "createMap(...)");
                WritableMap createMap7 = Arguments.createMap();
                createMap7.putString(BackendInternalErrorDeserializer.CODE, "APK_DOWNLOAD_START_FAILED");
                createMap7.putString("message", message);
                createMap6.putMap("error", createMap7);
                promise.resolve(createMap6);
            }
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeApkUpdaterSpec
    public WritableMap getInstallerPackageNameAndroid() {
        String installerPackageName;
        InstallSourceInfo installSourceInfo;
        try {
            PackageManager packageManager = getReactApplicationContext().getPackageManager();
            String packageName = getReactApplicationContext().getPackageName();
            if (Build.VERSION.SDK_INT >= 30) {
                installSourceInfo = packageManager.getInstallSourceInfo(packageName);
                installerPackageName = installSourceInfo.getInstallingPackageName();
            } else {
                installerPackageName = packageManager.getInstallerPackageName(packageName);
            }
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            getInstallerPackageNameAndroid$lambda$3(installerPackageName, createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to read the app install source.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "APK_INSTALL_SOURCE_READ_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }

    @Override // com.app.gamebooster.turbomodule.NativeApkUpdaterSpec
    public void installApkAndroid(String filePath, Promise promise) {
        AbstractC10379bz0.m10865q(filePath, C5087k6.c.f35394c);
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        this.pollExecutor.execute(new RunnableC0400G7(promise, this, filePath));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        int i = AbstractC0507He.f5919a;
        cancelApkDownloadAndroid();
        this.pollExecutor.shutdownNow();
        super.invalidate();
    }

    @Override // com.app.gamebooster.turbomodule.NativeApkUpdaterSpec
    public WritableMap openInstallUnknownAppsSettingsAndroid() {
        try {
            startActivitySafely(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + getReactApplicationContext().getPackageName())));
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            openInstallUnknownAppsSettingsAndroid$lambda$4(createMap);
            return createMap;
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Failed to open the install unknown apps settings.";
            }
            WritableMap createMap2 = Arguments.createMap();
            WritableMap m34589g = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, "INSTALL_SETTINGS_OPEN_FAILED");
            m34589g.putString("message", message);
            createMap2.putMap("error", m34589g);
            return createMap2;
        }
    }
}
