package p000;

import com.ironsource.C5259qe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class JA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f6945a;

    /* renamed from: b */
    public final /* synthetic */ C5259qe f6946b;

    public /* synthetic */ JA2(C5259qe c5259qe, int i) {
        this.f6945a = i;
        this.f6946b = c5259qe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6945a) {
            case 0:
                C5259qe.m23472b(this.f6946b);
                break;
            case 1:
                C5259qe.m23474d(this.f6946b);
                break;
            case 2:
                C5259qe.m23470a(this.f6946b);
                break;
            case 3:
                C5259qe.m23473c(this.f6946b);
                break;
            default:
                C5259qe.m23475e(this.f6946b);
                break;
        }
    }
}
