package com.ironsource.environment.workerthread;

import com.ironsource.C3327C4;
import com.ironsource.environment.workerthread.WorkerResult;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class WorkerManager<T> {

    /* renamed from: a */
    List<Callable<T>> f35028a = new ArrayList();

    /* renamed from: b */
    private final ExecutorService f35029b;

    public interface WorkEndedListener<T> {
        void onWorkCompleted(List<WorkerResult<T>> list, long j);

        void onWorkFailed(String str);
    }

    public WorkerManager(ExecutorService executorService) {
        this.f35029b = executorService;
    }

    public void addCallable(Callable<T> callable) {
        this.f35028a.add(callable);
    }

    public void startWork(WorkEndedListener<T> workEndedListener, long j, TimeUnit timeUnit) {
        if (this.f35029b.isShutdown()) {
            workEndedListener.onWorkFailed("can not start work, executor has been shut down");
            return;
        }
        if (this.f35028a.isEmpty()) {
            workEndedListener.onWorkFailed("can not start work, callable list is empty");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            List<Future<T>> invokeAll = this.f35029b.invokeAll(this.f35028a, j, timeUnit);
            for (int i = 0; i < invokeAll.size(); i++) {
                Future<T> future = invokeAll.get(i);
                if (!future.isDone() || future.isCancelled()) {
                    arrayList.add(new WorkerResult.Canceled(this.f35028a.get(i)));
                } else {
                    try {
                        arrayList.add(new WorkerResult.Completed(future.get()));
                    } catch (InterruptedException e) {
                        e = e;
                        C3327C4.m17884d().m17887a(e);
                        arrayList.add(new WorkerResult.Failed(this.f35028a.get(i), e));
                    } catch (CancellationException e2) {
                        C3327C4.m17884d().m17887a(e2);
                        arrayList.add(new WorkerResult.Canceled(this.f35028a.get(i)));
                    } catch (ExecutionException e3) {
                        e = e3;
                        C3327C4.m17884d().m17887a(e);
                        arrayList.add(new WorkerResult.Failed(this.f35028a.get(i), e));
                    }
                }
            }
            workEndedListener.onWorkCompleted(arrayList, System.currentTimeMillis() - currentTimeMillis);
            this.f35029b.shutdownNow();
        } catch (Exception e4) {
            C3327C4.m17884d().m17887a(e4);
            IronLog.INTERNAL.error(e4.toString());
            workEndedListener.onWorkFailed("failed to invoke callables, error= " + e4.getMessage());
            this.f35029b.shutdownNow();
        }
    }
}
