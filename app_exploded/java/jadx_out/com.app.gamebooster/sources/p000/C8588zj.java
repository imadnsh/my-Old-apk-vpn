package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: zj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8588zj {

    /* renamed from: a */
    public final Context f61974a;

    /* renamed from: b */
    public final RunnableC8455xj f61975b;

    /* renamed from: c */
    public boolean f61976c;

    public C8588zj(Context context, Handler handler, InterfaceC8523yj interfaceC8523yj) {
        this.f61974a = context.getApplicationContext();
        this.f61975b = new RunnableC8455xj(this, handler, interfaceC8523yj);
    }

    /* renamed from: a */
    public final void m36347a(boolean z) {
        RunnableC8455xj runnableC8455xj = this.f61975b;
        Context context = this.f61974a;
        if (z && !this.f61976c) {
            context.registerReceiver(runnableC8455xj, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f61976c = true;
        } else {
            if (z || !this.f61976c) {
                return;
            }
            context.unregisterReceiver(runnableC8455xj);
            this.f61976c = false;
        }
    }
}
