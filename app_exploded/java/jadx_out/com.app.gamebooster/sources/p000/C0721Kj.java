package p000;

import android.media.AudioManager;
import android.os.Handler;

/* renamed from: Kj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0721Kj implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a */
    public final Handler f8145a;

    /* renamed from: b */
    public final /* synthetic */ C0852Mj f8146b;

    public C0721Kj(C0852Mj c0852Mj, Handler handler) {
        this.f8146b = c0852Mj;
        this.f8145a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f8145a.post(new RunnableC0042Ae(this, i, 2));
    }
}
