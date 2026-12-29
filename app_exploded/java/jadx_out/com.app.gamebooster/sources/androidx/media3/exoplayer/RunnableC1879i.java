package androidx.media3.exoplayer;

import androidx.media3.exoplayer.ExoPlayerImplInternal;
import p000.C13940xp1;

/* renamed from: androidx.media3.exoplayer.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC1879i implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21227a;

    /* renamed from: b */
    public final /* synthetic */ Object f21228b;

    /* renamed from: c */
    public final /* synthetic */ Object f21229c;

    public /* synthetic */ RunnableC1879i(int i, Object obj, Object obj2) {
        this.f21227a = i;
        this.f21228b = obj;
        this.f21229c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21227a) {
            case 0:
                ((ExoPlayerImpl) this.f21228b).lambda$new$1((ExoPlayerImplInternal.PlaybackInfoUpdate) this.f21229c);
                break;
            default:
                ((ExoPlayerImplInternal) this.f21228b).lambda$sendMessageToTargetThread$1((C13940xp1) this.f21229c);
                break;
        }
    }
}
