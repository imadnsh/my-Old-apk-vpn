package p000;

import com.applovin.impl.AbstractC2850x2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class TA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f14528a;

    /* renamed from: b */
    public final /* synthetic */ boolean f14529b;

    /* renamed from: c */
    public final /* synthetic */ MaxAdListener f14530c;

    /* renamed from: d */
    public final /* synthetic */ MaxAd f14531d;

    public /* synthetic */ TA2(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, int i) {
        this.f14528a = i;
        this.f14529b = z;
        this.f14530c = maxAdListener;
        this.f14531d = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14528a) {
            case 0:
                AbstractC2850x2.m15627e(this.f14529b, this.f14530c, this.f14531d);
                break;
            case 1:
                AbstractC2850x2.m15632f(this.f14529b, this.f14530c, this.f14531d);
                break;
            case 2:
                AbstractC2850x2.m15572a(this.f14529b, this.f14530c, this.f14531d);
                break;
            case 3:
                AbstractC2850x2.m15612c(this.f14529b, this.f14530c, this.f14531d);
                break;
            case 4:
                AbstractC2850x2.m15602b(this.f14529b, this.f14530c, this.f14531d);
                break;
            default:
                AbstractC2850x2.m15620d(this.f14529b, this.f14530c, this.f14531d);
                break;
        }
    }
}
