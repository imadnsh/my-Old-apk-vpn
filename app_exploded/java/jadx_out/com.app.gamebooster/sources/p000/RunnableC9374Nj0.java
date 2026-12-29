package p000;

import java.util.Iterator;

/* renamed from: Nj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC9374Nj0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f10403a;

    /* renamed from: b */
    public final /* synthetic */ C9428Oj0 f10404b;

    /* renamed from: c */
    public final /* synthetic */ int f10405c;

    public /* synthetic */ RunnableC9374Nj0(C9428Oj0 c9428Oj0, int i, int i2) {
        this.f10403a = i2;
        this.f10404b = c9428Oj0;
        this.f10405c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10403a) {
            case 0:
                Iterator it = this.f10404b.f11075b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC9482Pj0) it.next()).mo5681b(this.f10405c);
                }
                break;
            default:
                this.f10404b.m5319b(this.f10405c);
                break;
        }
    }
}
