package p000;

import com.applovin.impl.mediation.ads.MaxAdViewImpl;

/* renamed from: aX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC10135aX0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f20115a;

    /* renamed from: b */
    public final /* synthetic */ MaxAdViewImpl f20116b;

    public /* synthetic */ RunnableC10135aX0(MaxAdViewImpl maxAdViewImpl, int i) {
        this.f20115a = i;
        this.f20116b = maxAdViewImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20115a) {
            case 0:
                this.f20116b.m13153g();
                break;
            default:
                this.f20116b.m13142c();
                break;
        }
    }
}
