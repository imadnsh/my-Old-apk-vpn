package p000;

import com.ironsource.C5419x6;
import com.ironsource.C5442yb;
import com.ironsource.InterfaceC3298Ab;

/* renamed from: aB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class RunnableC10091aB2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f19878a;

    /* renamed from: b */
    public final /* synthetic */ Object f19879b;

    /* renamed from: c */
    public final /* synthetic */ Object f19880c;

    public /* synthetic */ RunnableC10091aB2(int i, Object obj, Object obj2) {
        this.f19878a = i;
        this.f19880c = obj;
        this.f19879b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19878a) {
            case 0:
                C5419x6.m24675a((Throwable) this.f19880c, (C5419x6) this.f19879b);
                break;
            case 1:
                C5419x6.m24673a((C5419x6) this.f19879b, (YE1) this.f19880c);
                break;
            case 2:
                C5442yb.m24808a((C5442yb) this.f19880c, (C12235nN0) this.f19879b);
                break;
            case 3:
                C5442yb.m24807a((C5442yb) this.f19880c, (String) this.f19879b);
                break;
            default:
                C5442yb.m24806a((C5442yb) this.f19880c, (InterfaceC3298Ab) this.f19879b);
                break;
        }
    }

    public /* synthetic */ RunnableC10091aB2(C5419x6 c5419x6, YE1 ye1) {
        this.f19878a = 1;
        this.f19879b = c5419x6;
        this.f19880c = ye1;
    }
}
