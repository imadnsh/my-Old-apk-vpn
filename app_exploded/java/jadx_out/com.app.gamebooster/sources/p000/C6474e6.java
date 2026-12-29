package p000;

import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1808a;

/* renamed from: e6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6474e6 extends AbstractC12925rd0 {

    /* renamed from: a */
    public final C11934lZ1 f43824a;

    /* renamed from: b */
    public final int f43825b;

    /* renamed from: c */
    public final boolean f43826c;

    public C6474e6(C11934lZ1 c11934lZ1, int i, boolean z) {
        this.f43824a = c11934lZ1;
        this.f43825b = i;
        this.f43826c = z;
    }

    @Override // p000.AbstractC12925rd0
    /* renamed from: a */
    public final void mo7973a(AbstractC1831x abstractC1831x, Y81 y81) {
        AbstractC10379bz0.m10865q(y81, "executor");
        C1808a c1808a = new C1808a(abstractC1831x);
        c1808a.f60490p = true;
        boolean z = this.f43826c;
        C11934lZ1 c11934lZ1 = this.f43824a;
        if (z) {
            String screenKey = c11934lZ1.f51645a.getScreenKey();
            if (!c1808a.f60482h) {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
            c1808a.f60481g = true;
            c1808a.f60483i = screenKey;
        }
        c1808a.mo9803c(this.f43825b, c11934lZ1, null, 1);
        c1808a.m9810l(c11934lZ1);
        c1808a.m9806h(true, true);
    }
}
