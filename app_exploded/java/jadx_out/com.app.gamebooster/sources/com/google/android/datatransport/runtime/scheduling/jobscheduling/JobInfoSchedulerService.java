package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import p000.AbstractC10686ds1;
import p000.C0495HS;
import p000.C13908xe2;
import p000.C14250zk2;
import p000.C1572Xk;
import p000.RunnableC1614YN;
import p000.RunnableC6535f;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class JobInfoSchedulerService extends JobService {

    /* renamed from: a */
    public static final /* synthetic */ int f26907a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int i = jobParameters.getExtras().getInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        C13908xe2.m35816b(getApplicationContext());
        C0495HS m8248a = C1572Xk.m8248a();
        m8248a.m3168R(string);
        m8248a.f5795c = AbstractC10686ds1.m28931b(i);
        if (string2 != null) {
            m8248a.f5794b = Base64.decode(string2, 0);
        }
        C14250zk2 c14250zk2 = C13908xe2.m35815a().f60502d;
        c14250zk2.f62003e.execute(new RunnableC6535f(i2, 3, c14250zk2, m8248a.m3183l(), new RunnableC1614YN(22, this, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
