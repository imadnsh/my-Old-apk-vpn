package p000;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* renamed from: av2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C10206av2 extends C10319bf0 implements InterfaceC9202Ke0 {

    /* renamed from: b */
    public static final C10206av2 f21580b = new C10206av2(6, AbstractC10369bv2.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // p000.InterfaceC9202Ke0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        C8087sD c8087sD = (C8087sD) obj2;
        InterfaceC13503v62 interfaceC13503v62 = (InterfaceC13503v62) obj3;
        WorkDatabase workDatabase = (WorkDatabase) obj4;
        C11620jd2 c11620jd2 = (C11620jd2) obj5;
        C12971rs1 c12971rs1 = (C12971rs1) obj6;
        AbstractC10379bz0.m10865q(context, "p0");
        AbstractC10379bz0.m10865q(c8087sD, "p1");
        AbstractC10379bz0.m10865q(interfaceC13503v62, "p2");
        AbstractC10379bz0.m10865q(workDatabase, "p3");
        AbstractC10379bz0.m10865q(c11620jd2, "p4");
        String str = AbstractC12071mM1.f52372a;
        O42 o42 = new O42(context, workDatabase, c8087sD);
        AbstractC10023Zj1.m9042a(context, SystemJobService.class, true);
        C13996y80.m35989h().m35991e(AbstractC12071mM1.f52372a, "Created SystemJobScheduler and enabled SystemJobService");
        return Uv2.m7484S(o42, new C8886Ei0(context, c8087sD, c11620jd2, c12971rs1, new C11254hL1(c12971rs1, interfaceC13503v62), interfaceC13503v62));
    }
}
