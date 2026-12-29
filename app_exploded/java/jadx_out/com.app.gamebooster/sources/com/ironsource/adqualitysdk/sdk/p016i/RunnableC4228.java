package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.concurrent.CountDownLatch;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ܐ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC4228 implements Runnable {

    /* renamed from: ﾒ */
    public final /* synthetic */ CountDownLatch f32200;

    public RunnableC4228(CountDownLatch countDownLatch) {
        this.f32200 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32200.countDown();
    }
}
