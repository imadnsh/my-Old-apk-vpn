package p000;

import androidx.media3.common.util.Util;

/* renamed from: Sj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1247Sj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f14089a;

    /* renamed from: b */
    public final /* synthetic */ String f14090b;

    /* renamed from: c */
    public final /* synthetic */ long f14091c;

    /* renamed from: d */
    public final /* synthetic */ long f14092d;

    /* renamed from: e */
    public final /* synthetic */ Object f14093e;

    public /* synthetic */ RunnableC1247Sj(long j, String str, int i, long j2, Object obj) {
        this.f14089a = i;
        this.f14093e = obj;
        this.f14090b = str;
        this.f14091c = j;
        this.f14092d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14089a) {
            case 0:
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) ((C10251bA2) this.f14093e).f21692b)).onAudioDecoderInitialized(this.f14090b, this.f14091c, this.f14092d);
                break;
            default:
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) ((C11250hJ1) this.f14093e).f46216b)).onVideoDecoderInitialized(this.f14090b, this.f14091c, this.f14092d);
                break;
        }
    }
}
