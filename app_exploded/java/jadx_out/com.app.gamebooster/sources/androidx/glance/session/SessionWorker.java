package androidx.glance.session;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC13877xR1;
import p000.C8093sJ;
import p000.C9251Lb2;
import p000.InterfaceC12899rR1;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "LrR1;", "sessionManager", "LLb2;", "timeouts", "LKG;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;LrR1;LLb2;LKG;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "glance_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SessionWorker extends CoroutineWorker {

    /* renamed from: a */
    public final WorkerParameters f21145a;

    /* renamed from: b */
    public final InterfaceC12899rR1 f21146b;

    /* renamed from: c */
    public final C9251Lb2 f21147c;

    /* renamed from: d */
    public final AbstractC0685KG f21148d;

    /* renamed from: e */
    public final String f21149e;

    public SessionWorker(Context context, WorkerParameters workerParameters, InterfaceC12899rR1 interfaceC12899rR1, C9251Lb2 c9251Lb2, AbstractC0685KG abstractC0685KG) {
        super(context, workerParameters);
        this.f21145a = workerParameters;
        this.f21146b = interfaceC12899rR1;
        this.f21147c = c9251Lb2;
        this.f21148d = abstractC0685KG;
        C8093sJ inputData = getInputData();
        interfaceC12899rR1.getClass();
        String m34215d = inputData.m34215d("KEY");
        if (m34215d == null) {
            throw new IllegalStateException("SessionWorker must be started with a key");
        }
        this.f21149e = m34215d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doWork(p000.InterfaceC8489yF r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p000.JR1
            if (r0 == 0) goto L13
            r0 = r6
            JR1 r0 = (p000.JR1) r0
            int r1 = r0.f7140h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7140h = r1
            goto L1a
        L13:
            JR1 r0 = new JR1
            AF r6 = (p000.AbstractC0017AF) r6
            r0.<init>(r5, r6)
        L1a:
            java.lang.Object r6 = r0.f7138f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f7140h
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p000.AbstractC13426uh0.m34954S(r6)
            goto L47
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            p000.AbstractC13426uh0.m34954S(r6)
            Lb2 r6 = r5.f21147c
            qP1 r6 = r6.f8783d
            PR1 r2 = new PR1
            r4 = 0
            r2.<init>(r5, r4)
            r0.f7140h = r3
            java.lang.Object r6 = p000.AbstractC11621je0.m31679g0(r6, r2, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            AP0 r6 = (p000.AP0) r6
            if (r6 != 0) goto L64
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            java.lang.String r0 = "TIMEOUT_EXIT_REASON"
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r6.put(r0, r1)
            sJ r0 = new sJ
            r0.<init>(r6)
            p000.C8093sJ.m34212e(r0)
            zP0 r6 = new zP0
            r6.<init>(r0)
        L64:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.session.SessionWorker.doWork(yF):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final AbstractC0685KG getCoroutineContext() {
        return this.f21148d;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, AbstractC13877xR1.f60376a, null, null, 24, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SessionWorker(android.content.Context r7, androidx.work.WorkerParameters r8, p000.InterfaceC12899rR1 r9, p000.C9251Lb2 r10, p000.AbstractC0685KG r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L6
            wR1 r9 = p000.AbstractC13877xR1.f60376a
        L6:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L10
            Lb2 r10 = new Lb2
            r10.<init>()
        L10:
            r4 = r10
            r9 = r12 & 16
            if (r9 == 0) goto L19
            AP r9 = p000.AbstractC0624JU.f7176a
            qj0 r11 = p000.AbstractC11925lV0.f51611a
        L19:
            r0 = r6
            r1 = r7
            r2 = r8
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.session.SessionWorker.<init>(android.content.Context, androidx.work.WorkerParameters, rR1, Lb2, KG, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
