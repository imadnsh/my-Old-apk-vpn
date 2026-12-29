package p000;

import android.os.HandlerThread;

/* renamed from: Pi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1048Pi implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f11801a;

    /* renamed from: b */
    public final /* synthetic */ int f11802b;

    public /* synthetic */ C1048Pi(int i, int i2) {
        this.f11801a = i2;
        this.f11802b = i;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        switch (this.f11801a) {
            case 0:
                return new HandlerThread(C1119Qi.m6091o(this.f11802b, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(C1119Qi.m6091o(this.f11802b, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
