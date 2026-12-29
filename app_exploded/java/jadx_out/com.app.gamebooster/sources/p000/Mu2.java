package p000;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Mu2 {
    /* renamed from: a */
    public static WorkDatabase m4839a(Context context, Executor executor, InterfaceC0195Cy interfaceC0195Cy, boolean z) {
        C13046sJ1 m5991w;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(executor, "queryExecutor");
        AbstractC10379bz0.m10865q(interfaceC0195Cy, "clock");
        if (z) {
            m5991w = new C13046sJ1(context, WorkDatabase.class, null);
            m5991w.f56890j = true;
        } else {
            m5991w = QF0.m5991w(context, WorkDatabase.class, "androidx.work.workdb");
            m5991w.f56889i = new BI0(context);
        }
        m5991w.f56887g = executor;
        m5991w.f56884d.add(new C0260Dx(interfaceC0195Cy));
        m5991w.m34216a(C12832r01.f55892h);
        m5991w.m34216a(new BH1(context, 2, 3));
        m5991w.m34216a(C12832r01.f55893i);
        m5991w.m34216a(C12832r01.f55894j);
        m5991w.m34216a(new BH1(context, 5, 6));
        m5991w.m34216a(C12832r01.f55895k);
        m5991w.m34216a(C12832r01.f55896l);
        m5991w.m34216a(C12832r01.f55897m);
        m5991w.m34216a(new BH1(context));
        m5991w.m34216a(new BH1(context, 10, 11));
        m5991w.m34216a(C12832r01.f55888d);
        m5991w.m34216a(C12832r01.f55889e);
        m5991w.m34216a(C12832r01.f55890f);
        m5991w.m34216a(C12832r01.f55891g);
        m5991w.f56893m = false;
        m5991w.f56894n = true;
        return (WorkDatabase) m5991w.m34217b();
    }
}
