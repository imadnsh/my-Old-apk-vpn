package p000;

/* renamed from: Wn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1511Wn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f17184a;

    /* renamed from: b */
    public final /* synthetic */ C6587fo f17185b;

    public /* synthetic */ RunnableC1511Wn(C6587fo c6587fo, int i) {
        this.f17184a = i;
        this.f17185b = c6587fo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17184a) {
            case 0:
                C7914po c7914po = this.f17185b.f45209b;
                if (c7914po.f55083b == null) {
                    c7914po.f55083b = new C7698mo();
                }
                c7914po.f55083b.mo4057W();
                break;
            default:
                this.f17185b.f45209b.f55101t = false;
                break;
        }
    }
}
