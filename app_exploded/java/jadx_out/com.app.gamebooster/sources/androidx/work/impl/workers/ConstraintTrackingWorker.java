package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC7594lE;
import p000.AbstractC8355wE;
import p000.BP0;
import p000.C12246nS1;
import p000.C12655pv2;
import p000.C13996y80;
import p000.C8289vE;
import p000.InterfaceC9957Yd1;
import p000.RunnableC7512k5;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "LBP0;", "LYd1;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ConstraintTrackingWorker extends BP0 implements InterfaceC9957Yd1 {

    /* renamed from: a */
    public final WorkerParameters f21524a;

    /* renamed from: b */
    public final Object f21525b;

    /* renamed from: c */
    public volatile boolean f21526c;

    /* renamed from: d */
    public final C12246nS1 f21527d;

    /* renamed from: e */
    public BP0 f21528e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC10379bz0.m10865q(context, "appContext");
        AbstractC10379bz0.m10865q(workerParameters, "workerParameters");
        this.f21524a = workerParameters;
        this.f21525b = new Object();
        this.f21527d = new C12246nS1();
    }

    @Override // p000.InterfaceC9957Yd1
    /* renamed from: d */
    public final void mo1948d(C12655pv2 c12655pv2, AbstractC8355wE abstractC8355wE) {
        AbstractC10379bz0.m10865q(abstractC8355wE, "state");
        C13996y80.m35989h().m35991e(AbstractC7594lE.f51417a, "Constraints changed for " + c12655pv2);
        if (abstractC8355wE instanceof C8289vE) {
            synchronized (this.f21525b) {
                this.f21526c = true;
            }
        }
    }

    @Override // p000.BP0
    public final void onStopped() {
        super.onStopped();
        BP0 bp0 = this.f21528e;
        if (bp0 == null || bp0.isStopped()) {
            return;
        }
        bp0.stop(Build.VERSION.SDK_INT >= 31 ? getStopReason() : 0);
    }

    @Override // p000.BP0
    public final ListenableFuture startWork() {
        getBackgroundExecutor().execute(new RunnableC7512k5(this, 19));
        C12246nS1 c12246nS1 = this.f21527d;
        AbstractC10379bz0.m10864p(c12246nS1, "future");
        return c12246nS1;
    }
}
