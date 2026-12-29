package com.unity3d.ads.core.domain.work;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.events.UniversalRequestEventSender;
import com.unity3d.services.core.p020di.IServiceComponent;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/work/DiagnosticEventJob;", "Lcom/unity3d/ads/core/domain/work/UniversalRequestJob;", "Lcom/unity3d/services/core/di/IServiceComponent;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "LAP0;", "doWork", "(LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getDiagnosticRequestPolicy$delegate", "Lkotlin/Lazy;", "getGetDiagnosticRequestPolicy", "()Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getDiagnosticRequestPolicy", "Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;", "diagnosticEventRequestWorkModifier$delegate", "getDiagnosticEventRequestWorkModifier", "()Lcom/unity3d/ads/core/domain/work/DiagnosticEventRequestWorkModifier;", "diagnosticEventRequestWorkModifier", "Lcom/unity3d/ads/core/domain/events/UniversalRequestEventSender;", "universalRequestEventSender$delegate", "getUniversalRequestEventSender", "()Lcom/unity3d/ads/core/domain/events/UniversalRequestEventSender;", "universalRequestEventSender", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DiagnosticEventJob extends UniversalRequestJob implements IServiceComponent {

    /* renamed from: diagnosticEventRequestWorkModifier$delegate, reason: from kotlin metadata */
    private final Lazy diagnosticEventRequestWorkModifier;

    /* renamed from: getDiagnosticRequestPolicy$delegate, reason: from kotlin metadata */
    private final Lazy getDiagnosticRequestPolicy;

    /* renamed from: universalRequestEventSender$delegate, reason: from kotlin metadata */
    private final Lazy universalRequestEventSender;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticEventJob(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(workerParameters, "workerParams");
        OM0 om0 = OM0.f10863c;
        final String str = ServiceProvider.NAMED_OTHER_REQ;
        this.getDiagnosticRequestPolicy = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetRequestPolicy, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final GetRequestPolicy invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(GetRequestPolicy.class));
            }
        });
        final String str2 = "";
        this.diagnosticEventRequestWorkModifier = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final DiagnosticEventRequestWorkModifier invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, IF1.f6249a.mo3768b(DiagnosticEventRequestWorkModifier.class));
            }
        });
        final String str3 = ServiceProvider.DIAGNOSTICS_EVENT_SENDER;
        this.universalRequestEventSender = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.ads.core.domain.work.DiagnosticEventJob$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.events.UniversalRequestEventSender, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final UniversalRequestEventSender invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str3, IF1.f6249a.mo3768b(UniversalRequestEventSender.class));
            }
        });
    }

    private final DiagnosticEventRequestWorkModifier getDiagnosticEventRequestWorkModifier() {
        return (DiagnosticEventRequestWorkModifier) this.diagnosticEventRequestWorkModifier.getValue();
    }

    private final GetRequestPolicy getGetDiagnosticRequestPolicy() {
        return (GetRequestPolicy) this.getDiagnosticRequestPolicy.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:3|(7:5|6|7|(1:(1:(1:(3:12|13|14)(2:16|17))(2:18|19))(2:22|23))(3:33|34|(2:36|37)(2:38|(2:40|21)))|24|25|(3:27|(2:29|21)|19)(2:30|31)))|7|(0)(0)|24|25|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bb, code lost:
    
        if (r8 != r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0045, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        r8 = p000.AbstractC13426uh0.m34972o(r8);
        r2 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:12:0x0029, B:13:0x00be, B:18:0x0039, B:19:0x00aa, B:25:0x007a, B:27:0x0080, B:30:0x00c1, B:42:0x0076, B:34:0x004d, B:36:0x005b, B:23:0x0041, B:24:0x006f, B:38:0x0060), top: B:7:0x0021, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c1 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #1 {all -> 0x002e, blocks: (B:12:0x0029, B:13:0x00be, B:18:0x0039, B:19:0x00aa, B:25:0x007a, B:27:0x0080, B:30:0x00c1, B:42:0x0076, B:34:0x004d, B:36:0x005b, B:23:0x0041, B:24:0x006f, B:38:0x0060), top: B:7:0x0021, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.unity3d.ads.core.domain.work.UniversalRequestJob, androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object doWork(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1 r0 = (com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1 r0 = new com.unity3d.ads.core.domain.work.DiagnosticEventJob$doWork$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L2e
            goto Lbe
        L2e:
            r8 = move-exception
            goto Lc6
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L2e
            goto Laa
        L3d:
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L45
            goto L6f
        L45:
            r8 = move-exception
            goto L76
        L47:
            p000.AbstractC13426uh0.m34954S(r8)
            r7.ensureApplicationContextSet()
            androidx.work.WorkerParameters r8 = r7.getWorkerParams()     // Catch: java.lang.Throwable -> L2e
            sJ r8 = r8.f21497b     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = "universalRequestId"
            java.lang.String r2 = r8.m34215d(r2)     // Catch: java.lang.Throwable -> L2e
            if (r2 != 0) goto L60
            zP0 r8 = p000.AP0.m171a()     // Catch: java.lang.Throwable -> L2e
            return r8
        L60:
            com.unity3d.ads.core.data.datasource.UniversalRequestDataSource r8 = r7.getUniversalRequestDataSource()     // Catch: java.lang.Throwable -> L45
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L45
            r0.label = r5     // Catch: java.lang.Throwable -> L45
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Throwable -> L45
            if (r8 != r1) goto L6f
            goto Lbd
        L6f:
            com.unity3d.ads.datastore.UniversalRequestStoreOuterClass$UniversalRequestStore r8 = (com.unity3d.ads.datastore.UniversalRequestStoreOuterClass.UniversalRequestStore) r8     // Catch: java.lang.Throwable -> L45
            us r8 = r8.getUniversalRequestMapOrThrow(r2)     // Catch: java.lang.Throwable -> L45
            goto L7a
        L76:
            iI1 r8 = p000.AbstractC13426uh0.m34972o(r8)     // Catch: java.lang.Throwable -> L2e
        L7a:
            java.lang.Throwable r5 = p000.C11574jI1.m31478a(r8)     // Catch: java.lang.Throwable -> L2e
            if (r5 != 0) goto Lc1
            us r8 = (p000.AbstractC8264us) r8     // Catch: java.lang.Throwable -> L2e
            nj2 r8 = p000.C12290nj2.m32804k(r8)     // Catch: java.lang.Throwable -> L2e
            com.unity3d.ads.core.domain.work.DiagnosticEventRequestWorkModifier r5 = r7.getDiagnosticEventRequestWorkModifier()     // Catch: java.lang.Throwable -> L2e
            p000.AbstractC10379bz0.m10862n(r8)     // Catch: java.lang.Throwable -> L2e
            nj2 r8 = r5.invoke(r8)     // Catch: java.lang.Throwable -> L2e
            com.unity3d.ads.core.data.datasource.UniversalRequestDataSource r5 = r7.getUniversalRequestDataSource()     // Catch: java.lang.Throwable -> L2e
            us r8 = r8.toByteString()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r6 = "toByteString(...)"
            p000.AbstractC10379bz0.m10864p(r8, r6)     // Catch: java.lang.Throwable -> L2e
            r6 = 0
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L2e
            r0.label = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = r5.set(r2, r8, r0)     // Catch: java.lang.Throwable -> L2e
            if (r8 != r1) goto Laa
            goto Lbd
        Laa:
            com.unity3d.ads.core.domain.GetRequestPolicy r8 = r7.getGetDiagnosticRequestPolicy()     // Catch: java.lang.Throwable -> L2e
            com.unity3d.ads.gatewayclient.RequestPolicy r8 = r8.invoke()     // Catch: java.lang.Throwable -> L2e
            r7.setRequestPolicy(r8)     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = super.doWork(r0)     // Catch: java.lang.Throwable -> L2e
            if (r8 != r1) goto Lbe
        Lbd:
            return r1
        Lbe:
            AP0 r8 = (p000.AP0) r8     // Catch: java.lang.Throwable -> L2e
            return r8
        Lc1:
            zP0 r8 = p000.AP0.m171a()     // Catch: java.lang.Throwable -> L2e
            return r8
        Lc6:
            com.unity3d.ads.core.log.Logger r0 = r7.getLogger()
            java.lang.String r1 = "DiagnosticEventJob failed to process work"
            r0.trace(r1, r8)
            yP0 r8 = new yP0
            r8.<init>()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.work.DiagnosticEventJob.doWork(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.core.domain.work.UniversalRequestJob
    public UniversalRequestEventSender getUniversalRequestEventSender() {
        return (UniversalRequestEventSender) this.universalRequestEventSender.getValue();
    }
}
