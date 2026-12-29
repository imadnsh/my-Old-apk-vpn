package com.onesignal.notifications.internal.receivereceipt.impl;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C7875pD;
import p000.InterfaceC11491ip0;
import p000.InterfaceC9654So0;
import p000.InterfaceC9864Wl0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ReceiveReceiptWorkManager implements InterfaceC9654So0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f38490a;

    /* renamed from: b */
    public final C7875pD f38491b;

    /* renamed from: c */
    public final InterfaceC11491ip0 f38492c;

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/onesignal/notifications/internal/receivereceipt/impl/ReceiveReceiptWorkManager$ReceiveReceiptWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "com.onesignal.notifications"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ReceiveReceiptWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveReceiptWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(workerParameters, "workerParams");
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
        
            if (((p000.CD1) r6).m1135a(r5, r2, r9, r0) == r1) goto L38;
         */
        /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        @Override // androidx.work.CoroutineWorker
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object doWork(p000.InterfaceC8489yF r9) {
            /*
                r8 = this;
                boolean r0 = r9 instanceof com.onesignal.notifications.internal.receivereceipt.impl.C5481a
                if (r0 == 0) goto L13
                r0 = r9
                com.onesignal.notifications.internal.receivereceipt.impl.a r0 = (com.onesignal.notifications.internal.receivereceipt.impl.C5481a) r0
                int r1 = r0.f38496i
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f38496i = r1
                goto L18
            L13:
                com.onesignal.notifications.internal.receivereceipt.impl.a r0 = new com.onesignal.notifications.internal.receivereceipt.impl.a
                r0.<init>(r8, r9)
            L18:
                java.lang.Object r9 = r0.f38494g
                TG r1 = p000.EnumC1281TG.f14601a
                int r2 = r0.f38496i
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L39
                if (r2 == r3) goto L33
                if (r2 != r4) goto L2b
                p000.AbstractC13426uh0.m34954S(r9)
                goto Lb8
            L2b:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L33:
                com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager$ReceiveReceiptWorker r2 = r0.f38493f
                p000.AbstractC13426uh0.m34954S(r9)
                goto L51
            L39:
                p000.AbstractC13426uh0.m34954S(r9)
                android.content.Context r9 = r8.getApplicationContext()
                java.lang.String r2 = "getApplicationContext(...)"
                p000.AbstractC10379bz0.m10864p(r9, r2)
                r0.f38493f = r8
                r0.f38496i = r3
                java.lang.Object r9 = p000.C12929re1.m33861h(r9, r0)
                if (r9 != r1) goto L50
                goto Lb7
            L50:
                r2 = r8
            L51:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                r3 = 0
                if (r9 != 0) goto L64
                java.lang.String r9 = "ReceiveReceiptWorker skipped due to failed OneSignal initialization"
                p000.PS0.m5640g(r9, r3)
                zP0 r9 = p000.AP0.m171a()
                return r9
            L64:
                sJ r9 = r2.getInputData()
                java.lang.String r5 = "os_notification_id"
                java.lang.String r9 = r9.m34215d(r5)
                if (r9 != 0) goto L76
                xP0 r9 = new xP0
                r9.<init>()
                return r9
            L76:
                sJ r5 = r2.getInputData()
                java.lang.String r6 = "os_app_id"
                java.lang.String r5 = r5.m34215d(r6)
                if (r5 != 0) goto L88
                xP0 r9 = new xP0
                r9.<init>()
                return r9
            L88:
                sJ r2 = r2.getInputData()
                java.lang.String r6 = "os_subscription_id"
                java.lang.String r2 = r2.m34215d(r6)
                if (r2 != 0) goto L9a
                xP0 r9 = new xP0
                r9.<init>()
                return r9
            L9a:
                re1 r6 = p000.C12929re1.f56291a
                r6.getClass()
                Yo0 r6 = p000.C12929re1.m33858e()
                java.lang.Class<Ro0> r7 = p000.InterfaceC9600Ro0.class
                java.lang.Object r6 = r6.mo3855a(r7)
                Ro0 r6 = (p000.InterfaceC9600Ro0) r6
                r0.f38493f = r3
                r0.f38496i = r4
                CD1 r6 = (p000.CD1) r6
                java.lang.Object r9 = r6.m1135a(r5, r2, r9, r0)
                if (r9 != r1) goto Lb8
            Lb7:
                return r1
            Lb8:
                zP0 r9 = p000.AP0.m171a()
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager.ReceiveReceiptWorker.doWork(yF):java.lang.Object");
        }
    }

    /* renamed from: com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager$a */
    public static final class C5480a {
        public /* synthetic */ C5480a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C5480a() {
        }
    }

    static {
        new C5480a(null);
    }

    public ReceiveReceiptWorkManager(InterfaceC9864Wl0 interfaceC9864Wl0, C7875pD c7875pD, InterfaceC11491ip0 interfaceC11491ip0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        this.f38490a = interfaceC9864Wl0;
        this.f38491b = c7875pD;
        this.f38492c = interfaceC11491ip0;
    }
}
