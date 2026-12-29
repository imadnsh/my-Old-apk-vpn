package p000;

import com.ironsource.C5442yb;

/* renamed from: eB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC10744eB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f43883a;

    /* renamed from: b */
    public final /* synthetic */ C5442yb f43884b;

    public /* synthetic */ RunnableC10744eB2(C5442yb c5442yb, int i) {
        this.f43883a = i;
        this.f43884b = c5442yb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43883a) {
            case 0:
                C5442yb.m24810b(this.f43884b);
                break;
            case 1:
                C5442yb.m24805a(this.f43884b);
                break;
            default:
                C5442yb.m24812c(this.f43884b);
                break;
        }
    }
}
