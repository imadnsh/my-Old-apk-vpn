package p000;

import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;

/* renamed from: cX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC10461cX0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f22577a;

    /* renamed from: b */
    public final /* synthetic */ MaxFullscreenAdImpl f22578b;

    /* renamed from: c */
    public final /* synthetic */ String f22579c;

    public /* synthetic */ RunnableC10461cX0(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, int i) {
        this.f22577a = i;
        this.f22578b = maxFullscreenAdImpl;
        this.f22579c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22577a) {
            case 0:
                this.f22578b.m13189c(this.f22579c);
                break;
            case 1:
                this.f22578b.m13175a(this.f22579c);
                break;
            default:
                this.f22578b.m13184b(this.f22579c);
                break;
        }
    }
}
