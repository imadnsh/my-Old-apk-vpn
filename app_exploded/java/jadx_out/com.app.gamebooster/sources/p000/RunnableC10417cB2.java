package p000;

import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.adview.C2518g;

/* renamed from: cB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC10417cB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22308a;

    /* renamed from: b */
    public final /* synthetic */ C2518g f22309b;

    /* renamed from: c */
    public final /* synthetic */ Runnable f22310c;

    public /* synthetic */ RunnableC10417cB2(C2518g c2518g, Runnable runnable, int i) {
        this.f22308a = i;
        this.f22309b = c2518g;
        this.f22310c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22308a) {
            case 0:
                AbstractC2858y1.m15714b(this.f22309b, this.f22310c);
                break;
            case 1:
                AbstractC2858y1.m15707a(this.f22309b, this.f22310c);
                break;
            default:
                AbstractC2858y1.m15719c(this.f22309b, this.f22310c);
                break;
        }
    }
}
