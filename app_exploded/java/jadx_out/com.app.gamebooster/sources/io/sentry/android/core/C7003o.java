package io.sentry.android.core;

import android.os.Debug;
import io.sentry.C7318r1;
import io.sentry.InterfaceC7158d0;

/* renamed from: io.sentry.android.core.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7003o implements InterfaceC7158d0 {
    @Override // io.sentry.InterfaceC7158d0
    /* renamed from: a */
    public final void mo30846a() {
    }

    @Override // io.sentry.InterfaceC7158d0
    /* renamed from: b */
    public final void mo30847b(C7318r1 c7318r1) {
        long freeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long nativeHeapSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        c7318r1.f49199c = freeMemory;
        c7318r1.f49200d = true;
        c7318r1.f49201e = nativeHeapSize;
        c7318r1.f49202f = true;
    }
}
