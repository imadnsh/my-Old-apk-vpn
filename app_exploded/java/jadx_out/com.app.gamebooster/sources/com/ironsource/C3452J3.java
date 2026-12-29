package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.environment.workerthread.WorkerManager;
import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.J3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3452J3 {

    /* renamed from: com.ironsource.J3$a */
    public class a implements WorkerManager.WorkEndedListener<C3470K3> {

        /* renamed from: a */
        final /* synthetic */ b f28758a;

        public a(b bVar) {
            this.f28758a = bVar;
        }

        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkCompleted(List<WorkerResult<C3470K3>> list, long j) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (WorkerResult<C3470K3> workerResult : list) {
                if (workerResult instanceof WorkerResult.Completed) {
                    arrayList2.add((C3470K3) ((WorkerResult.Completed) workerResult).data);
                } else if (workerResult instanceof WorkerResult.Canceled) {
                    arrayList.add(((CallableC3398G3) ((WorkerResult.Canceled) workerResult).callable).m18415c());
                } else if (workerResult instanceof WorkerResult.Failed) {
                    WorkerResult.Failed failed = (WorkerResult.Failed) workerResult;
                    CallableC3398G3 callableC3398G3 = (CallableC3398G3) failed.callable;
                    arrayList2.add(new C3470K3(callableC3398G3.m18416d(), callableC3398G3.m18415c(), null, 0L, failed.exception.getMessage()));
                }
            }
            C3452J3.this.m18687a(arrayList2, arrayList, j);
            this.f28758a.mo18689a(arrayList2, j, arrayList);
        }

        @Override // com.ironsource.environment.workerthread.WorkerManager.WorkEndedListener
        public void onWorkFailed(String str) {
            String m35202m = AbstractC8323vk.m35202m("failed to collect bidding data, error= ", str);
            IronLog.INTERNAL.verbose(m35202m);
            this.f28758a.onFailure(m35202m);
        }
    }

    /* renamed from: com.ironsource.J3$b */
    public interface b {
        /* renamed from: a */
        void mo18689a(List<C3470K3> list, long j, List<String> list2);

        void onFailure(String str);
    }

    /* renamed from: a */
    public void m18688a(List<CallableC3398G3> list, b bVar, long j, TimeUnit timeUnit) {
        try {
            if (list.isEmpty()) {
                IronLog.INTERNAL.verbose("BiddingDataCallable list is empty");
                return;
            }
            WorkerManager workerManager = new WorkerManager(IronSourceThreadManager.INSTANCE.getThreadPoolExecutor());
            Iterator<CallableC3398G3> it = list.iterator();
            while (it.hasNext()) {
                workerManager.addCallable(it.next());
            }
            IronLog.INTERNAL.verbose("instances=" + list.size() + ", timeout=" + j + " millis");
            workerManager.startWork(new a(bVar), j, timeUnit);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String str = "Exception - failed to collect bidding data, error= " + th.getMessage();
            IronLog.INTERNAL.error(str);
            bVar.onFailure(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18687a(List<C3470K3> list, List<String> list2, long j) {
        IronLog.INTERNAL.verbose("tokens received=" + list.size() + ", reached timeout=" + list2.size() + ", total duration=" + j + " millis");
        for (C3470K3 c3470k3 : list) {
            if (c3470k3.m18786a() != null) {
                IronLog.INTERNAL.verbose(c3470k3.m18788c() + " - success (" + c3470k3.m18790e() + " millis)");
            } else {
                IronLog.INTERNAL.verbose(c3470k3.m18788c() + " - failed (" + c3470k3.m18790e() + " millis) error: " + c3470k3.m18787b());
            }
        }
        for (String str : list2) {
            IronLog.INTERNAL.verbose(str + " reached timeout");
        }
    }
}
