package p000;

import com.applovin.impl.C2576f3;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;

/* renamed from: bX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC10298bX0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21850a;

    /* renamed from: b */
    public final /* synthetic */ MaxAdViewImpl f21851b;

    /* renamed from: c */
    public final /* synthetic */ C2576f3 f21852c;

    public /* synthetic */ RunnableC10298bX0(MaxAdViewImpl maxAdViewImpl, C2576f3 c2576f3, int i) {
        this.f21850a = i;
        this.f21851b = maxAdViewImpl;
        this.f21852c = c2576f3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21850a) {
            case 0:
                this.f21851b.m13136b(this.f21852c);
                break;
            default:
                this.f21851b.m13123a(this.f21852c);
                break;
        }
    }
}
