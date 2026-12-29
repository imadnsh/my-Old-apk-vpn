package p000;

import androidx.fragment.app.C1806E;
import androidx.fragment.app.C1815h;
import java.util.ArrayList;

/* renamed from: IP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class RunnableC0555IP implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f6350a;

    /* renamed from: b */
    public final /* synthetic */ C1815h f6351b;

    /* renamed from: c */
    public final /* synthetic */ C1806E f6352c;

    public /* synthetic */ RunnableC0555IP(C1815h c1815h, C1806E c1806e, int i) {
        this.f6350a = i;
        this.f6351b = c1815h;
        this.f6352c = c1806e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6350a) {
            case 0:
                C1815h c1815h = this.f6351b;
                AbstractC10379bz0.m10865q(c1815h, "this$0");
                C1806E c1806e = this.f6352c;
                AbstractC10379bz0.m10865q(c1806e, "$operation");
                c1815h.m9820a(c1806e);
                break;
            default:
                C1815h c1815h2 = this.f6351b;
                ArrayList arrayList = c1815h2.f21005b;
                C1806E c1806e2 = this.f6352c;
                arrayList.remove(c1806e2);
                c1815h2.f21006c.remove(c1806e2);
                break;
        }
    }
}
