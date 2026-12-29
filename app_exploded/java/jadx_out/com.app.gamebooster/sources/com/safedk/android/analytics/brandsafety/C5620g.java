package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.InterfaceC5522b;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.safedk.android.analytics.brandsafety.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5620g implements AppLovinCommunicatorPublisher {

    /* renamed from: a */
    private static final String f40345a = "BrandSafetyReporter";

    /* renamed from: b */
    private static final ExecutorService f40346b = Executors.newSingleThreadExecutor();

    /* renamed from: c */
    private static C5620g f40347c = null;

    private C5620g() {
        m26485d();
    }

    /* renamed from: a */
    public static C5620g m26478a() {
        if (f40347c == null) {
            f40347c = new C5620g();
        }
        return f40347c;
    }

    /* renamed from: d */
    private void m26485d() {
        InterfaceC5522b interfaceC5522b = new InterfaceC5522b() { // from class: com.safedk.android.analytics.brandsafety.g.1
            @Override // com.safedk.android.analytics.InterfaceC5522b
            /* renamed from: a */
            public void mo25234a(String str, Bundle bundle) {
                Logger.m26788d(C5620g.f40345a, "Response received, response=", bundle.toString());
            }
        };
        AppLovinBridge.registerListener(AppLovinBridge.f38619c, interfaceC5522b);
        AppLovinBridge.registerListener(AppLovinBridge.f38620d, interfaceC5522b);
        AppLovinBridge.registerListener(AppLovinBridge.f38622f, interfaceC5522b);
    }

    /* renamed from: a */
    public static void m26479a(final Bundle bundle) {
        Logger.m26788d(f40345a, "report image uploaded to server started");
        try {
            f40346b.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.g.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bundle != null) {
                            if (bundle.size() > 0) {
                                Logger.m26788d(C5620g.f40345a, "Starting image upload report event.");
                                AppLovinBridge.reportImageUploadEvent(bundle, C5620g.f40347c);
                                String string = bundle.getString("image_id");
                                C5573c m25689k = AbstractC5572b.m25689k(string);
                                if (m25689k != null) {
                                    for (C5625l c5625l : m25689k.m25745g()) {
                                        if (string.contains(c5625l.f40407a)) {
                                            C5620g.m26482b(c5625l, m25689k.f39161p);
                                        }
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        Logger.m26788d(C5620g.f40345a, "Data argument is null, which means that the upload failed or that the validation check has failed. Nothing to report to the server.");
                    } catch (Throwable th) {
                        Logger.m26790e(C5620g.f40345a, "Caught exception while creating json data", th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m26790e(f40345a, "failed during reportImageUploadedToServer. data: ", bundle.toString(), th);
            new CrashReporter().caughtException(th);
        }
    }

    /* renamed from: b */
    public static void m26481b(final Bundle bundle) {
        Logger.m26788d(f40345a, "report file uploaded to server started");
        try {
            f40346b.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.g.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bundle != null && bundle.size() > 0) {
                            Logger.m26788d(C5620g.f40345a, "Starting file upload report event.");
                            AppLovinBridge.reportFileUploadEvent(bundle, C5620g.f40347c);
                        } else {
                            Logger.m26788d(C5620g.f40345a, "Data argument is null, which means that the upload failed or that the validation check has failed. Nothing to report to the server.");
                        }
                    } catch (Throwable th) {
                        Logger.m26790e(C5620g.f40345a, "Caught exception while creating json data", th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m26790e(f40345a, "failed during reportFileUploadedToServer. data: ", bundle, th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m26482b(C5625l c5625l, BrandSafetyUtils.AdType adType) {
        if (c5625l != null) {
            InterfaceC5571a m25114a = SafeDK.getInstance().m25114a(adType);
            if (m25114a != null) {
                Logger.m26788d(f40345a, "Executing image cleanup request");
                m25114a.mo25326b(c5625l);
            } else {
                Logger.m26788d(f40345a, "Upload: finder not found for image cleanup request");
            }
        }
    }

    /* renamed from: c */
    public static void m26484c(final Bundle bundle) {
        try {
            f40346b.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.g.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bundle != null) {
                            if (bundle.size() > 0) {
                                Logger.m26788d(C5620g.f40345a, "Starting url resolution report event.");
                                AppLovinBridge.reportClickUrlResolvedEvent(bundle, C5620g.f40347c);
                            }
                        } else {
                            Logger.m26788d(C5620g.f40345a, "Data argument is null, which means reporting a resolved click url is not possible. ");
                        }
                    } catch (Throwable th) {
                        Logger.m26790e(C5620g.f40345a, "Caught exception while creating json data", th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m26790e(f40345a, "failed during reportImageUploadedToServer. data: ", bundle.toString(), th);
            new CrashReporter().caughtException(th);
        }
    }

    /* renamed from: b */
    public String m26486b() {
        return AppLovinBridge.f38617a;
    }
}
