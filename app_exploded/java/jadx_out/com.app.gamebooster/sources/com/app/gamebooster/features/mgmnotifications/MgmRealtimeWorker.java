package com.app.gamebooster.features.mgmnotifications;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import kotlin.Metadata;
import p000.AP0;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.C13872xP0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/app/gamebooster/features/mgmnotifications/MgmRealtimeWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MgmRealtimeWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MgmRealtimeWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(workerParameters, "params");
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        String m34215d = getInputData().m34215d(C5126m4.i.f35925G0);
        if (m34215d == null) {
            AbstractC6925S.m30751h("MgmRealtimeWorker", "Missing title — aborting");
            return new C13872xP0();
        }
        String m34215d2 = getInputData().m34215d("body");
        if (m34215d2 == null) {
            AbstractC6925S.m30751h("MgmRealtimeWorker", "Missing body — aborting");
            return new C13872xP0();
        }
        String m34215d3 = getInputData().m34215d("owner_user_id");
        if (m34215d3 == null) {
            AbstractC6925S.m30751h("MgmRealtimeWorker", "Missing owner user id — aborting");
            return new C13872xP0();
        }
        String m34215d4 = getInputData().m34215d("notification_id");
        if (m34215d4 == null) {
            AbstractC6925S.m30751h("MgmRealtimeWorker", "Missing notification id — aborting");
            return new C13872xP0();
        }
        Context applicationContext = getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        return AbstractC10216az0.m10496D(applicationContext, m34215d, m34215d2, "mgm_realtime", m34215d3, m34215d4) ? AP0.m171a() : new C13872xP0();
    }
}
