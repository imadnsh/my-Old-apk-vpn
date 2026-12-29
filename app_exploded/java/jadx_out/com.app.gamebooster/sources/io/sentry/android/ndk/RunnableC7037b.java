package io.sentry.android.ndk;

import io.sentry.ndk.NativeScope;

/* renamed from: io.sentry.android.ndk.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC7037b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48292a;

    /* renamed from: b */
    public final /* synthetic */ C7039d f48293b;

    /* renamed from: c */
    public final /* synthetic */ String f48294c;

    public /* synthetic */ RunnableC7037b(C7039d c7039d, String str, int i) {
        this.f48292a = i;
        this.f48293b = c7039d;
        this.f48294c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f48292a) {
            case 0:
                this.f48293b.f48300b.getClass();
                NativeScope.nativeRemoveTag(this.f48294c);
                break;
            default:
                this.f48293b.f48300b.getClass();
                NativeScope.nativeRemoveExtra(this.f48294c);
                break;
        }
    }
}
