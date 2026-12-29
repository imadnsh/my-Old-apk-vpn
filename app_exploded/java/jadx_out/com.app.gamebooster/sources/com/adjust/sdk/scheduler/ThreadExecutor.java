package com.adjust.sdk.scheduler;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface ThreadExecutor {
    void submit(Runnable runnable);

    void teardown();
}
