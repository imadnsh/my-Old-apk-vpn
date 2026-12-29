package p000;

import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;

/* renamed from: dX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC10625dX0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43413a;

    /* renamed from: b */
    public final /* synthetic */ MaxFullscreenAdImpl f43414b;

    public /* synthetic */ RunnableC10625dX0(MaxFullscreenAdImpl maxFullscreenAdImpl, int i) {
        this.f43413a = i;
        this.f43414b = maxFullscreenAdImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43413a) {
            case 0:
                this.f43414b.m13186c();
                break;
            default:
                this.f43414b.m13191d();
                break;
        }
    }
}
