package p000;

import com.ironsource.C3612S2;

/* renamed from: vK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC13537vK1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f58979a;

    /* renamed from: b */
    public final /* synthetic */ C3612S2 f58980b;

    public /* synthetic */ RunnableC13537vK1(C3612S2 c3612s2, int i) {
        this.f58979a = i;
        this.f58980b = c3612s2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f58979a) {
            case 0:
                C3612S2.m19556d(this.f58980b);
                break;
            case 1:
                C3612S2.m19558f(this.f58980b);
                break;
            case 2:
                C3612S2.m19555c(this.f58980b);
                break;
            case 3:
                C3612S2.m19557e(this.f58980b);
                break;
            default:
                C3612S2.m19549a(this.f58980b);
                break;
        }
    }
}
