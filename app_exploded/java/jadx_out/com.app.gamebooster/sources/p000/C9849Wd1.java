package p000;

import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1808a;

/* renamed from: Wd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9849Wd1 extends AbstractC12925rd0 {

    /* renamed from: a */
    public final /* synthetic */ int f17070a;

    /* renamed from: b */
    public final Object f17071b;

    public /* synthetic */ C9849Wd1(Object obj, int i) {
        this.f17070a = i;
        this.f17071b = obj;
    }

    @Override // p000.AbstractC12925rd0
    /* renamed from: a */
    public final void mo7973a(AbstractC1831x abstractC1831x, Y81 y81) {
        switch (this.f17070a) {
            case 0:
                AbstractC10379bz0.m10865q(y81, "executor");
                C1808a c1808a = new C1808a(abstractC1831x);
                c1808a.f60490p = true;
                c1808a.m35813d(false, (RunnableC10740eA1) this.f17071b);
                c1808a.m9806h(true, true);
                break;
            default:
                AbstractC10379bz0.m10865q(y81, "executor");
                abstractC1831x.m9896x(new C12107md0(abstractC1831x, ((C11934lZ1) this.f17071b).f51645a.getScreenKey(), -1), false);
                break;
        }
    }
}
