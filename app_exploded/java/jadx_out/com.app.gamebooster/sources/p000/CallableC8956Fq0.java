package p000;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* renamed from: Fq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class CallableC8956Fq0 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f4544a;

    /* renamed from: b */
    public final /* synthetic */ int f4545b;

    /* renamed from: c */
    public final /* synthetic */ Object f4546c;

    public /* synthetic */ CallableC8956Fq0(Object obj, int i, int i2) {
        this.f4544a = i2;
        this.f4546c = obj;
        this.f4545b = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f4544a) {
            case 0:
                WorkDatabase workDatabase = ((C9010Gq0) this.f4546c).f5298a;
                int m34179d = AbstractC13032sC2.m34179d(workDatabase, "next_job_scheduler_id");
                if (m34179d < 0 || m34179d > this.f4545b) {
                    ((C9568Qz0) workDatabase.preferenceDao()).m6149t(new C9713Tq1("next_job_scheduler_id", Long.valueOf(1)));
                    m34179d = 0;
                }
                return Integer.valueOf(m34179d);
            default:
                C11923lU0 c11923lU0 = (C11923lU0) this.f4546c;
                boolean z = c11923lU0.f51602m;
                int i = this.f4545b;
                if (!z) {
                    return AbstractC14206zU0.m36320f(c11923lU0.getContext(), i, null);
                }
                Context context = c11923lU0.getContext();
                return AbstractC14206zU0.m36320f(context, i, AbstractC14206zU0.m36325k(i, context));
        }
    }
}
