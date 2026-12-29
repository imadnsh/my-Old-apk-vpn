package io.sentry.android.core.internal.util;

import android.os.Process;
import io.sentry.android.ndk.SentryNdk;

/* renamed from: io.sentry.android.core.internal.util.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC6980d implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48073a;

    public /* synthetic */ RunnableC6980d(int i) {
        this.f48073a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48073a) {
            case 0:
                C6981e.f48075b = Process.myTid();
                break;
            default:
                SentryNdk.lambda$static$0();
                break;
        }
    }
}
