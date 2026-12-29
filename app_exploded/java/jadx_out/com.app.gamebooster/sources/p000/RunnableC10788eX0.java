package p000;

import com.applovin.impl.C2586g3;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;

/* renamed from: eX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class RunnableC10788eX0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f44170a;

    /* renamed from: b */
    public final /* synthetic */ MaxFullscreenAdImpl f44171b;

    /* renamed from: c */
    public final /* synthetic */ C2586g3 f44172c;

    public /* synthetic */ RunnableC10788eX0(MaxFullscreenAdImpl maxFullscreenAdImpl, C2586g3 c2586g3, int i) {
        this.f44170a = i;
        this.f44171b = maxFullscreenAdImpl;
        this.f44172c = c2586g3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44170a) {
            case 0:
                this.f44171b.m13182b(this.f44172c);
                break;
            default:
                this.f44171b.m13168a(this.f44172c);
                break;
        }
    }
}
