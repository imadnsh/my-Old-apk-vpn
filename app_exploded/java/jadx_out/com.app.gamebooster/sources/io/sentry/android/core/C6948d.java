package io.sentry.android.core;

import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6804F1;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7317r0;

/* renamed from: io.sentry.android.core.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C6948d implements InterfaceC6804F1 {

    /* renamed from: a */
    public final /* synthetic */ Object f47922a;

    /* renamed from: b */
    public final /* synthetic */ Object f47923b;

    /* renamed from: c */
    public final /* synthetic */ Object f47924c;

    public /* synthetic */ C6948d(Object obj, Object obj2, Object obj3) {
        this.f47922a = obj;
        this.f47923b = obj2;
        this.f47924c = obj3;
    }

    @Override // io.sentry.InterfaceC6804F1
    /* renamed from: f */
    public void mo8131f(InterfaceC7317r0 interfaceC7317r0) {
        ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) this.f47922a;
        InterfaceC7168f0 interfaceC7168f0 = (InterfaceC7168f0) this.f47923b;
        InterfaceC7317r0 interfaceC7317r02 = (InterfaceC7317r0) this.f47924c;
        if (interfaceC7317r0 == null) {
            int i = ActivityLifecycleIntegration.f47641v;
            interfaceC7168f0.mo30454A(interfaceC7317r02);
        } else {
            SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f47645d;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", interfaceC7317r02.getName());
            }
        }
    }
}
