package p000;

import com.ironsource.C5442yb;

/* renamed from: fB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC10907fB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f44741a;

    /* renamed from: b */
    public final /* synthetic */ C5442yb f44742b;

    /* renamed from: c */
    public final /* synthetic */ C12400oN0 f44743c;

    public /* synthetic */ RunnableC10907fB2(C5442yb c5442yb, C12400oN0 c12400oN0, int i) {
        this.f44741a = i;
        this.f44742b = c5442yb;
        this.f44743c = c12400oN0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f44741a) {
            case 0:
                C5442yb.m24809a(this.f44742b, this.f44743c);
                break;
            default:
                C5442yb.m24811b(this.f44742b, this.f44743c);
                break;
        }
    }
}
