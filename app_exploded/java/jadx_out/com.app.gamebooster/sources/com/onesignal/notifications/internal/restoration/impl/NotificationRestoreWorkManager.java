package com.onesignal.notifications.internal.restoration.impl;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C9307Mc1;
import p000.InterfaceC9598Rn0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class NotificationRestoreWorkManager implements InterfaceC9598Rn0 {

    /* renamed from: c */
    public static final String f38497c;

    /* renamed from: a */
    public boolean f38498a;

    /* renamed from: b */
    public final Object f38499b = new Object();

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/onesignal/notifications/internal/restoration/impl/NotificationRestoreWorkManager$NotificationRestoreWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class NotificationRestoreWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationRestoreWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(workerParameters, "workerParams");
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
        
            if (((p000.C9844Wb1) r6).m7971a(r0) == r1) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
        
            return r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        
            if (r6 == r1) goto L29;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // androidx.work.CoroutineWorker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object doWork(p000.InterfaceC8489yF r6) {
            /*
                r5 = this;
                boolean r0 = r6 instanceof com.onesignal.notifications.internal.restoration.impl.C5483a
                if (r0 == 0) goto L13
                r0 = r6
                com.onesignal.notifications.internal.restoration.impl.a r0 = (com.onesignal.notifications.internal.restoration.impl.C5483a) r0
                int r1 = r0.f38503i
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f38503i = r1
                goto L18
            L13:
                com.onesignal.notifications.internal.restoration.impl.a r0 = new com.onesignal.notifications.internal.restoration.impl.a
                r0.<init>(r5, r6)
            L18:
                java.lang.Object r6 = r0.f38501g
                TG r1 = p000.EnumC1281TG.f14601a
                int r2 = r0.f38503i
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L38
                if (r2 == r3) goto L32
                if (r2 != r4) goto L2a
                p000.AbstractC13426uh0.m34954S(r6)
                goto L97
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L32:
                android.content.Context r2 = r0.f38500f
                p000.AbstractC13426uh0.m34954S(r6)
                goto L4f
            L38:
                p000.AbstractC13426uh0.m34954S(r6)
                android.content.Context r2 = r5.getApplicationContext()
                java.lang.String r6 = "getApplicationContext(...)"
                p000.AbstractC10379bz0.m10864p(r2, r6)
                r0.f38500f = r2
                r0.f38503i = r3
                java.lang.Object r6 = p000.C12929re1.m33861h(r2, r0)
                if (r6 != r1) goto L4f
                goto L96
            L4f:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                r3 = 0
                if (r6 != 0) goto L62
                java.lang.String r6 = "NotificationRestoreWorker skipped due to failed OneSignal init"
                p000.PS0.m5640g(r6, r3)
                zP0 r6 = p000.AP0.m171a()
                return r6
            L62:
                ta1 r6 = p000.C13243ta1.f57823a
                r6.getClass()
                r6 = 0
                boolean r6 = p000.C13243ta1.m34654a(r2, r6)
                if (r6 != 0) goto L79
                java.lang.String r6 = "NotificationRestoreWorker failed: Notifications disabled"
                p000.PS0.m5634a(r6, r3)
                xP0 r6 = new xP0
                r6.<init>()
                return r6
            L79:
                re1 r6 = p000.C12929re1.f56291a
                r6.getClass()
                Yo0 r6 = p000.C12929re1.m33858e()
                java.lang.Class<Qn0> r2 = p000.InterfaceC9544Qn0.class
                java.lang.Object r6 = r6.mo3855a(r2)
                Qn0 r6 = (p000.InterfaceC9544Qn0) r6
                r0.f38500f = r3
                r0.f38503i = r4
                Wb1 r6 = (p000.C9844Wb1) r6
                java.lang.Object r6 = r6.m7971a(r0)
                if (r6 != r1) goto L97
            L96:
                return r1
            L97:
                zP0 r6 = p000.AP0.m171a()
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager.NotificationRestoreWorker.doWork(yF):java.lang.Object");
        }
    }

    /* renamed from: com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager$a */
    public static final class C5482a {
        public /* synthetic */ C5482a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C5482a() {
        }
    }

    static {
        new C5482a(null);
        f38497c = NotificationRestoreWorker.class.getCanonicalName();
    }

    /* renamed from: a */
    public final void m25006a(Context context, boolean z) {
        AbstractC10379bz0.m10865q(context, "context");
        synchronized (this.f38499b) {
            if (this.f38498a) {
                return;
            }
            this.f38498a = true;
            C9307Mc1.f9437a.m4756a(context).m10458b(f38497c, 2, (C10810ef1) ((C10647df1) new C10647df1(NotificationRestoreWorker.class).m7866g(z ? 15 : 0, TimeUnit.SECONDS)).m7862b());
        }
    }
}
