package com.onesignal.core.services;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12929re1;
import p000.C13008s42;
import p000.C14217zZ1;
import p000.C8590zl;
import p000.C8663Ae1;
import p000.InterfaceC9918Xl0;
import p000.LV1;
import p000.PS0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/onesignal/core/services/SyncJobService;", "Landroid/app/job/JobService;", "<init>", "()V", "com.onesignal.core"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SyncJobService extends JobService {
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        AbstractC10379bz0.m10865q(jobParameters, "jobParameters");
        C8663Ae1.f381a.getClass();
        C8663Ae1.m260d();
        LV1.m4384h0(new C13008s42(this, jobParameters, null), true);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean z;
        AbstractC10379bz0.m10865q(jobParameters, "jobParameters");
        try {
            C12929re1.f56291a.getClass();
            C8590zl c8590zl = (C8590zl) ((InterfaceC9918Xl0) C12929re1.m33858e().mo3855a(InterfaceC9918Xl0.class));
            C14217zZ1 c14217zZ1 = c8590zl.f62013f;
            if (c14217zZ1 != null && c14217zZ1.isActive()) {
                C14217zZ1 c14217zZ12 = c8590zl.f62013f;
                AbstractC10379bz0.m10862n(c14217zZ12);
                c14217zZ12.mo8854c(null);
                z = true;
                PS0.m5634a("SyncJobService onStopJob called, system conditions not available reschedule: " + z, null);
                return z;
            }
            z = false;
            PS0.m5634a("SyncJobService onStopJob called, system conditions not available reschedule: " + z, null);
            return z;
        } catch (Exception unused) {
            PS0.m5635b("SyncJobService onStopJob failed, omit and do not reschedule", null);
            return false;
        }
    }
}
