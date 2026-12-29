package p000;

/* renamed from: EQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0290EQ implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f3342a;

    /* renamed from: b */
    public final /* synthetic */ C0355FQ f3343b;

    public /* synthetic */ RunnableC0290EQ(C0355FQ c0355fq, int i) {
        this.f3342a = i;
        this.f3343b = c0355fq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3342a) {
            case 0:
                C0355FQ.m2275a(this.f3343b);
                break;
            default:
                C0355FQ.m2276b(this.f3343b);
                break;
        }
    }
}
