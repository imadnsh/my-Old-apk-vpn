package com.safedk.android.utils;

import java.util.concurrent.ExecutorService;

/* renamed from: com.safedk.android.utils.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5670l {

    /* renamed from: a */
    private static final String f41213a = "ThreadingUtils";

    /* renamed from: a */
    public static void m26938a(ExecutorService executorService, Runnable runnable) {
        if (C5672n.m26997c()) {
            Logger.m26788d(f41213a, "currently in main thread. launching runnable in a new BG thread");
            executorService.execute(runnable);
        } else {
            runnable.run();
        }
    }
}
