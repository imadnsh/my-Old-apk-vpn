package com.ironsource;

import android.os.Handler;
import com.ironsource.environment.thread.ScheduledExecutorServiceC4984b;
import io.sentry.util.C7391g;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;
import p000.RunnableC7441j;

/* renamed from: com.ironsource.xg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5429xg {
    /* renamed from: a */
    public static final InterfaceC5410wg m24692a(Handler handler) {
        AbstractC10379bz0.m10865q(handler, "<this>");
        return new C7391g(handler, 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24694a(Handler handler, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "it");
        handler.post(new RunnableC7441j(interfaceC13254te0, 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m24698b(InterfaceC13254te0 interfaceC13254te0) {
        interfaceC13254te0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24696a(InterfaceC13254te0 interfaceC13254te0) {
        interfaceC13254te0.invoke();
    }

    /* renamed from: a */
    public static final InterfaceC5410wg m24693a(ScheduledExecutorServiceC4984b scheduledExecutorServiceC4984b) {
        AbstractC10379bz0.m10865q(scheduledExecutorServiceC4984b, "<this>");
        return new C7391g(scheduledExecutorServiceC4984b, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24695a(ScheduledExecutorServiceC4984b scheduledExecutorServiceC4984b, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "it");
        scheduledExecutorServiceC4984b.m21698a(new RunnableC7441j(interfaceC13254te0, 10));
    }
}
