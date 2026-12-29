package p000;

import android.util.SparseArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G41 extends B41 {

    /* renamed from: b */
    public final /* synthetic */ int f4766b;

    /* renamed from: c */
    public final /* synthetic */ int f4767c;

    public /* synthetic */ G41(int i, int i2) {
        this.f4766b = i2;
        this.f4767c = i;
    }

    @Override // p000.B41
    /* renamed from: a */
    public final void mo439a(L41 l41) {
        switch (this.f4766b) {
            case 0:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                SparseArray sparseArray = l41.f8412b;
                int i = this.f4767c;
                sparseArray.remove(i);
                l41.f8414d.remove(i);
                break;
            case 1:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4248g(this.f4767c);
                break;
            case 2:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4249h(this.f4767c);
                break;
            case 3:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4254m(this.f4767c);
                break;
            case 4:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4260s(this.f4767c);
                break;
            default:
                AbstractC10379bz0.m10865q(l41, "animatedNodesManager");
                l41.m4262u(this.f4767c);
                break;
        }
    }
}
