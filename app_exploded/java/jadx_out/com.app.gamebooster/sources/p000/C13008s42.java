package p000;

import android.app.job.JobParameters;
import com.onesignal.core.services.SyncJobService;
import kotlin.jvm.functions.Function1;

/* renamed from: s42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13008s42 extends P32 implements Function1 {

    /* renamed from: f */
    public int f56691f;

    /* renamed from: g */
    public InterfaceC9918Xl0 f56692g;

    /* renamed from: h */
    public int f56693h;

    /* renamed from: i */
    public final /* synthetic */ SyncJobService f56694i;

    /* renamed from: j */
    public final /* synthetic */ JobParameters f56695j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13008s42(SyncJobService syncJobService, JobParameters jobParameters, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f56694i = syncJobService;
        this.f56695j = jobParameters;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C13008s42(this.f56694i, this.f56695j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C13008s42) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a5  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.app.job.JobService, android.content.Context, com.onesignal.core.services.SyncJobService] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.String r0 = "LollipopSyncRunnable:JobFinished needsJobReschedule: "
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r11.f56693h
            r3 = 0
            android.app.job.JobParameters r4 = r11.f56695j
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 2
            com.onesignal.core.services.SyncJobService r7 = r11.f56694i
            r8 = 0
            r9 = 1
            if (r2 == 0) goto L33
            if (r2 == r9) goto L29
            if (r2 != r6) goto L21
            int r1 = r11.f56691f
            Xl0 r2 = r11.f56692g
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L1e
            goto L80
        L1e:
            r12 = move-exception
            goto La3
        L21:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L29:
            int r2 = r11.f56691f
            p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L2f
            goto L42
        L2f:
            r12 = move-exception
            r1 = r2
            goto La3
        L33:
            p000.AbstractC13426uh0.m34954S(r12)
            r11.f56691f = r8     // Catch: java.lang.Throwable -> La1
            r11.f56693h = r9     // Catch: java.lang.Throwable -> La1
            java.lang.Object r12 = p000.C12929re1.m33861h(r7, r11)     // Catch: java.lang.Throwable -> La1
            if (r12 != r1) goto L41
            goto L7d
        L41:
            r2 = r8
        L42:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L2f
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L2f
            if (r12 != 0) goto L51
            if (r2 == 0) goto L4d
            r8 = r9
        L4d:
            r7.jobFinished(r4, r8)
            return r5
        L51:
            re1 r12 = p000.C12929re1.f56291a     // Catch: java.lang.Throwable -> L2f
            r12.getClass()     // Catch: java.lang.Throwable -> L2f
            Yo0 r12 = p000.C12929re1.m33858e()     // Catch: java.lang.Throwable -> L2f
            java.lang.Class<Xl0> r10 = p000.InterfaceC9918Xl0.class
            java.lang.Object r12 = r12.mo3855a(r10)     // Catch: java.lang.Throwable -> L2f
            Xl0 r12 = (p000.InterfaceC9918Xl0) r12     // Catch: java.lang.Throwable -> L2f
            r11.f56692g = r12     // Catch: java.lang.Throwable -> L2f
            r11.f56691f = r2     // Catch: java.lang.Throwable -> L2f
            r11.f56693h = r6     // Catch: java.lang.Throwable -> L2f
            r6 = r12
            zl r6 = (p000.C8590zl) r6     // Catch: java.lang.Throwable -> L2f
            r6.getClass()     // Catch: java.lang.Throwable -> L2f
            Dl r10 = new Dl     // Catch: java.lang.Throwable -> L2f
            r10.<init>(r6, r3)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r6 = p000.AbstractC1676ZI.m8934m(r10, r11)     // Catch: java.lang.Throwable -> L2f
            if (r6 != r1) goto L7a
            goto L7b
        L7a:
            r6 = r5
        L7b:
            if (r6 != r1) goto L7e
        L7d:
            return r1
        L7e:
            r1 = r2
            r2 = r12
        L80:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1e
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L1e
            r0 = r2
            zl r0 = (p000.C8590zl) r0     // Catch: java.lang.Throwable -> L1e
            boolean r0 = r0.f62010c     // Catch: java.lang.Throwable -> L1e
            r12.append(r0)     // Catch: java.lang.Throwable -> L1e
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L1e
            p000.PS0.m5634a(r12, r3)     // Catch: java.lang.Throwable -> L1e
            r12 = r2
            zl r12 = (p000.C8590zl) r12     // Catch: java.lang.Throwable -> L1e
            boolean r1 = r12.f62010c     // Catch: java.lang.Throwable -> L1e
            zl r2 = (p000.C8590zl) r2     // Catch: java.lang.Throwable -> L1e
            r2.f62010c = r8     // Catch: java.lang.Throwable -> L1e
            r7.jobFinished(r4, r1)
            return r5
        La1:
            r12 = move-exception
            r1 = r8
        La3:
            if (r1 == 0) goto La6
            r8 = r9
        La6:
            r7.jobFinished(r4, r8)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13008s42.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
