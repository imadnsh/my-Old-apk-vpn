package p000;

import androidx.media3.common.util.Util;

/* renamed from: dn2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC10672dn2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43637a;

    /* renamed from: b */
    public final /* synthetic */ C11250hJ1 f43638b;

    /* renamed from: c */
    public final /* synthetic */ C0552IM f43639c;

    public /* synthetic */ RunnableC10672dn2(C11250hJ1 c11250hJ1, C0552IM c0552im, int i) {
        this.f43637a = i;
        this.f43638b = c11250hJ1;
        this.f43639c = c0552im;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43637a) {
            case 0:
                C11250hJ1 c11250hJ1 = this.f43638b;
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) c11250hJ1.f46216b)).onVideoEnabled(this.f43639c);
                break;
            default:
                C11250hJ1 c11250hJ12 = this.f43638b;
                C0552IM c0552im = this.f43639c;
                c11250hJ12.getClass();
                synchronized (c0552im) {
                }
                ((InterfaceC10835en2) Util.castNonNull((InterfaceC10835en2) c11250hJ12.f46216b)).onVideoDisabled(c0552im);
                break;
        }
    }
}
