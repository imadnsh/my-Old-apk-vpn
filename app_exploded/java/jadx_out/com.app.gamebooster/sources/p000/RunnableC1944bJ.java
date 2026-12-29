package p000;

import com.ironsource.C3347D6;

/* renamed from: bJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC1944bJ implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f21740a;

    /* renamed from: b */
    public final /* synthetic */ C3347D6 f21741b;

    public /* synthetic */ RunnableC1944bJ(C3347D6 c3347d6, int i) {
        this.f21740a = i;
        this.f21741b = c3347d6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21740a) {
            case 0:
                C3347D6.m18105a(this.f21741b);
                break;
            default:
                C3347D6.m18106b(this.f21741b);
                break;
        }
    }
}
