package io.sentry;

import io.sentry.android.core.internal.util.C6982f;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: io.sentry.M */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class CallableC6830M implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f47487a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f47487a) {
            case 0:
                return InetAddress.getLocalHost();
            case 1:
                return new ArrayList();
            default:
                return C6982f.f48076c.m30840a();
        }
    }
}
