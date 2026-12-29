package p000;

import com.ironsource.C3316Bb;

/* renamed from: wn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC8390wn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59964a;

    /* renamed from: b */
    public final /* synthetic */ C3316Bb f59965b;

    /* renamed from: c */
    public final /* synthetic */ boolean f59966c;

    public /* synthetic */ RunnableC8390wn(C3316Bb c3316Bb, boolean z, int i) {
        this.f59964a = i;
        this.f59965b = c3316Bb;
        this.f59966c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59964a) {
            case 0:
                C3316Bb.m17851b(this.f59965b, this.f59966c);
                break;
            case 1:
                C3316Bb.m17849a(this.f59965b, this.f59966c);
                break;
            default:
                C3316Bb.m17852c(this.f59965b, this.f59966c);
                break;
        }
    }
}
