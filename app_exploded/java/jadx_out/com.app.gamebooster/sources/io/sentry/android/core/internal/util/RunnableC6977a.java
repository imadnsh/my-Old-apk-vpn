package io.sentry.android.core.internal.util;

import android.net.ConnectivityManager;
import io.sentry.EnumC6853S;
import io.sentry.InterfaceC6857T;
import io.sentry.android.core.C6906I;
import io.sentry.util.C7385a;
import java.util.Iterator;

/* renamed from: io.sentry.android.core.internal.util.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC6977a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f48053a;

    /* renamed from: b */
    public final /* synthetic */ C6978b f48054b;

    public /* synthetic */ RunnableC6977a(C6978b c6978b, int i) {
        this.f48053a = i;
        this.f48054b = c6978b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7385a c7385a;
        switch (this.f48053a) {
            case 0:
                C6978b c6978b = this.f48054b;
                c6978b.m30833G(true);
                c7385a = C6978b.f48057n;
                c7385a.m31259c();
                try {
                    C6978b.f48058o.clear();
                    c7385a.close();
                    C7385a c7385a2 = C6978b.f48055l;
                    c7385a2.m31259c();
                    try {
                        C6978b.f48056m = null;
                        c7385a2.close();
                        C6906I.f47714e.m30719h(c6978b);
                        return;
                    } catch (Throwable th) {
                        try {
                            c7385a2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } finally {
                    try {
                        c7385a.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
            case 1:
                this.f48054b.m30835h();
                return;
            case 2:
                this.f48054b.m30833G(false);
                return;
            default:
                C6978b c6978b2 = this.f48054b;
                c6978b2.m30834H(null);
                EnumC6853S m30836i = c6978b2.m30836i();
                if (m30836i == EnumC6853S.DISCONNECTED) {
                    c6978b2.f48071k.set(false);
                    c7385a = C6978b.f48057n;
                    c7385a.m31259c();
                    try {
                        Iterator it = C6978b.f48058o.iterator();
                        while (it.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it.next()).onLost(null);
                        }
                        c7385a.close();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                C7385a c7385a3 = c6978b2.f48066f;
                c7385a3.m31259c();
                try {
                    Iterator it2 = c6978b2.f48065e.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC6857T) it2.next()).mo30609e(m30836i);
                    }
                    c7385a3.close();
                    c6978b2.m30835h();
                    return;
                } catch (Throwable th5) {
                    try {
                        c7385a3.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
        }
    }
}
