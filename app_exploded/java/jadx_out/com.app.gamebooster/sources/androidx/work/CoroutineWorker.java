package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import p000.AbstractC0624JU;
import p000.AbstractC0685KG;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.BP0;
import p000.C0199D0;
import p000.C10089aB0;
import p000.C10415cB0;
import p000.C10859ev2;
import p000.C12209nB0;
import p000.C12246nS1;
import p000.C13546vP0;
import p000.C13574vc0;
import p000.C1477WG;
import p000.C1542XG;
import p000.C7770nu;
import p000.C8093sJ;
import p000.C8224uF;
import p000.EnumC1281TG;
import p000.EnumC1358UT;
import p000.InterfaceC1147RA;
import p000.InterfaceC7607lR;
import p000.InterfaceC8489yF;
import p000.RunnableC13709wP0;
import p000.RunnableC7512k5;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010%\u001a\u00020$8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010\u0019\u001a\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, m32050d2 = {"Landroidx/work/CoroutineWorker;", "LBP0;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/ListenableFuture;", "LAP0;", "startWork", "()Lcom/google/common/util/concurrent/ListenableFuture;", "Lvc0;", "getForegroundInfo", "(LyF;)Ljava/lang/Object;", "LsJ;", "data", "LTi2;", "setProgress", "(LsJ;LyF;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Lvc0;LyF;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "()V", "LRA;", "job", "LRA;", "getJob$work_runtime_release", "()LRA;", "LnS1;", "future", "LnS1;", "getFuture$work_runtime_release", "()LnS1;", "LKG;", "coroutineContext", "LKG;", "getCoroutineContext", "()LKG;", "getCoroutineContext$annotations", "work-runtime_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class CoroutineWorker extends BP0 {
    private final AbstractC0685KG coroutineContext;
    private final C12246nS1 future;
    private final InterfaceC1147RA job;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC10379bz0.m10865q(context, "appContext");
        AbstractC10379bz0.m10865q(workerParameters, "params");
        this.job = AbstractC13426uh0.m34962c();
        C12246nS1 c12246nS1 = new C12246nS1();
        this.future = c12246nS1;
        c12246nS1.addListener(new RunnableC7512k5(this, 22), ((C10859ev2) getTaskExecutor()).f44476a);
        this.coroutineContext = AbstractC0624JU.f7176a;
    }

    /* renamed from: a */
    public static void m10456a(CoroutineWorker coroutineWorker) {
        if (coroutineWorker.future.f19765a instanceof C0199D0) {
            ((C12209nB0) coroutineWorker.job).mo8854c(null);
        }
    }

    @InterfaceC7607lR
    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, InterfaceC8489yF interfaceC8489yF) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(InterfaceC8489yF interfaceC8489yF);

    /* renamed from: getCoroutineContext, reason: from getter */
    public AbstractC0685KG getF21148d() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(InterfaceC8489yF interfaceC8489yF) {
        return getForegroundInfo$suspendImpl(this, interfaceC8489yF);
    }

    @Override // p000.BP0
    public final ListenableFuture getForegroundInfoAsync() {
        C10089aB0 m34962c = AbstractC13426uh0.m34962c();
        C8224uF m8923b = AbstractC1676ZI.m8923b(getF21148d().plus(m34962c));
        C10415cB0 c10415cB0 = new C10415cB0(m34962c);
        AbstractC13263th0.m34687G(m8923b, null, null, new C1477WG(c10415cB0, this, null), 3);
        return c10415cB0;
    }

    /* renamed from: getFuture$work_runtime_release, reason: from getter */
    public final C12246nS1 getFuture() {
        return this.future;
    }

    /* renamed from: getJob$work_runtime_release, reason: from getter */
    public final InterfaceC1147RA getJob() {
        return this.job;
    }

    @Override // p000.BP0
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(C13574vc0 c13574vc0, InterfaceC8489yF interfaceC8489yF) {
        ListenableFuture foregroundAsync = setForegroundAsync(c13574vc0);
        AbstractC10379bz0.m10864p(foregroundAsync, "setForegroundAsync(foregroundInfo)");
        if (foregroundAsync.isDone()) {
            try {
                foregroundAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
            c7770nu.m32863t();
            foregroundAsync.addListener(new RunnableC13709wP0(c7770nu, foregroundAsync), EnumC1358UT.f15458a);
            c7770nu.m32865v(new C13546vP0(1, foregroundAsync));
            Object m32862s = c7770nu.m32862s();
            if (m32862s == EnumC1281TG.f14601a) {
                return m32862s;
            }
        }
        return Ti2.f14964a;
    }

    public final Object setProgress(C8093sJ c8093sJ, InterfaceC8489yF interfaceC8489yF) {
        ListenableFuture progressAsync = setProgressAsync(c8093sJ);
        AbstractC10379bz0.m10864p(progressAsync, "setProgressAsync(data)");
        if (progressAsync.isDone()) {
            try {
                progressAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
            c7770nu.m32863t();
            progressAsync.addListener(new RunnableC13709wP0(c7770nu, progressAsync), EnumC1358UT.f15458a);
            c7770nu.m32865v(new C13546vP0(1, progressAsync));
            Object m32862s = c7770nu.m32862s();
            if (m32862s == EnumC1281TG.f14601a) {
                return m32862s;
            }
        }
        return Ti2.f14964a;
    }

    @Override // p000.BP0
    public final ListenableFuture startWork() {
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getF21148d().plus(this.job)), null, null, new C1542XG(this, null), 3);
        return this.future;
    }
}
