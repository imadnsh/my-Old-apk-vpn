package io.sentry.android.ndk;

import io.sentry.ndk.NativeScope;

/* renamed from: io.sentry.android.ndk.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC7038c implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48295a;

    /* renamed from: b */
    public final /* synthetic */ C7039d f48296b;

    /* renamed from: c */
    public final /* synthetic */ String f48297c;

    /* renamed from: d */
    public final /* synthetic */ String f48298d;

    public /* synthetic */ RunnableC7038c(C7039d c7039d, String str, String str2, int i) {
        this.f48295a = i;
        this.f48296b = c7039d;
        this.f48297c = str;
        this.f48298d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48295a) {
            case 0:
                this.f48296b.f48300b.getClass();
                NativeScope.nativeSetTag(this.f48297c, this.f48298d);
                break;
            default:
                this.f48296b.f48300b.getClass();
                NativeScope.nativeSetExtra(this.f48297c, this.f48298d);
                break;
        }
    }
}
