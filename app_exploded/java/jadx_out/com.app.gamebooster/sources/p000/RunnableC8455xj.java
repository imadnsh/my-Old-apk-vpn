package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* renamed from: xj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8455xj extends BroadcastReceiver implements Runnable {

    /* renamed from: a */
    public final InterfaceC8523yj f60550a;

    /* renamed from: b */
    public final Handler f60551b;

    /* renamed from: c */
    public final /* synthetic */ C8588zj f60552c;

    public RunnableC8455xj(C8588zj c8588zj, Handler handler, InterfaceC8523yj interfaceC8523yj) {
        this.f60552c = c8588zj;
        this.f60551b = handler;
        this.f60550a = interfaceC8523yj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f60551b.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f60552c.f61976c) {
            this.f60550a.onAudioBecomingNoisy();
        }
    }
}
