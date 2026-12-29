package p000;

import androidx.media3.common.util.Util;

/* renamed from: Pj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1049Pj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f11810a;

    /* renamed from: b */
    public final /* synthetic */ C10251bA2 f11811b;

    /* renamed from: c */
    public final /* synthetic */ C0552IM f11812c;

    public /* synthetic */ RunnableC1049Pj(C10251bA2 c10251bA2, C0552IM c0552im, int i) {
        this.f11810a = i;
        this.f11811b = c10251bA2;
        this.f11812c = c0552im;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11810a) {
            case 0:
                C10251bA2 c10251bA2 = this.f11811b;
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) c10251bA2.f21692b)).onAudioEnabled(this.f11812c);
                break;
            default:
                C10251bA2 c10251bA22 = this.f11811b;
                C0552IM c0552im = this.f11812c;
                c10251bA22.getClass();
                synchronized (c0552im) {
                }
                ((InterfaceC1440Vj) Util.castNonNull((InterfaceC1440Vj) c10251bA22.f21692b)).onAudioDisabled(c0552im);
                break;
        }
    }
}
