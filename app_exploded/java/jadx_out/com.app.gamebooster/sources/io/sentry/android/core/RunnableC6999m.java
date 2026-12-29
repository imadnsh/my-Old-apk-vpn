package io.sentry.android.core;

import androidx.media3.common.C1848C;

/* renamed from: io.sentry.android.core.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC6999m implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48135a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC6900F f48136b;

    public /* synthetic */ RunnableC6999m(InterfaceC6900F interfaceC6900F, int i) {
        this.f48135a = i;
        this.f48136b = interfaceC6900F;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48135a) {
            case 0:
                ((C7001n) this.f48136b).mo31184a(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS);
                break;
            default:
                ((C7005p) this.f48136b).mo8346a(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS);
                break;
        }
    }
}
