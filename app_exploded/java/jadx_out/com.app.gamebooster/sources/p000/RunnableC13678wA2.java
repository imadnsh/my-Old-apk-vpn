package p000;

import com.ironsource.C5188n0;

/* renamed from: wA2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC13678wA2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59569a;

    /* renamed from: b */
    public final /* synthetic */ C5188n0 f59570b;

    public /* synthetic */ RunnableC13678wA2(C5188n0 c5188n0, int i) {
        this.f59569a = i;
        this.f59570b = c5188n0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59569a) {
            case 0:
                C5188n0.m23084b(this.f59570b);
                break;
            default:
                C5188n0.m23083a(this.f59570b);
                break;
        }
    }
}
