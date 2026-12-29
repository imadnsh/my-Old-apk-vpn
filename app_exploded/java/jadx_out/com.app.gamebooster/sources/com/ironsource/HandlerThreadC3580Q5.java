package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Q5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class HandlerThreadC3580Q5 extends HandlerThread {

    /* renamed from: a */
    private Handler f29606a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerThreadC3580Q5(String str) {
        super(str);
        AbstractC10379bz0.m10865q(str, "name");
    }

    /* renamed from: a */
    public final void m19380a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "task");
        Handler handler = this.f29606a;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* renamed from: a */
    public final void m19379a() {
        this.f29606a = new Handler(getLooper());
    }
}
