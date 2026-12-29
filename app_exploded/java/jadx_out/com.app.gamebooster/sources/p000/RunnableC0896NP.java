package p000;

import android.util.Log;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.C1806E;
import androidx.fragment.app.C1814g;

/* renamed from: NP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0896NP implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f10115a;

    /* renamed from: b */
    public final /* synthetic */ C1806E f10116b;

    /* renamed from: c */
    public final /* synthetic */ C1814g f10117c;

    public /* synthetic */ RunnableC0896NP(C1806E c1806e, C1814g c1814g, int i) {
        this.f10115a = i;
        this.f10116b = c1806e;
        this.f10117c = c1814g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10115a) {
            case 0:
                C1806E c1806e = this.f10116b;
                AbstractC10379bz0.m10865q(c1806e, "$operation");
                C1814g c1814g = this.f10117c;
                AbstractC10379bz0.m10865q(c1814g, "this$0");
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "Transition for operation " + c1806e + " has completed");
                }
                c1806e.m9795c(c1814g);
                break;
            default:
                C1806E c1806e2 = this.f10116b;
                AbstractC10379bz0.m10865q(c1806e2, "$operation");
                C1814g c1814g2 = this.f10117c;
                AbstractC10379bz0.m10865q(c1814g2, "this$0");
                if (AbstractC1831x.m9841M(2)) {
                    Log.v("FragmentManager", "Transition for operation " + c1806e2 + " has completed");
                }
                c1806e2.m9795c(c1814g2);
                break;
        }
    }
}
