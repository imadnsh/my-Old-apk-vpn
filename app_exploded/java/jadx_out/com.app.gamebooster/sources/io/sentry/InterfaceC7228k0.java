package io.sentry;

import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;

/* renamed from: io.sentry.k0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC7228k0 {
    /* renamed from: a */
    void mo31104a(long j);

    /* renamed from: b */
    void mo31105b(boolean z);

    /* renamed from: c */
    C7307w mo31106c(C6872W2 c6872w2, InterfaceC7168f0 interfaceC7168f0, C6826L c6826l);

    /* renamed from: d */
    default boolean mo31149d() {
        return true;
    }

    /* renamed from: e */
    void mo31107e(C7409v2 c7409v2, InterfaceC7168f0 interfaceC7168f0);

    /* renamed from: f */
    C7377p mo31108f();

    /* renamed from: g */
    C7307w mo31109g(C7276F c7276f, C7254n3 c7254n3, InterfaceC7168f0 interfaceC7168f0, C6826L c6826l, C7420x1 c7420x1);

    /* renamed from: h */
    void mo31110h(C7171f3 c7171f3, C6826L c6826l);

    /* renamed from: i */
    C7307w mo31111i(C7213c c7213c, C6826L c6826l);

    boolean isEnabled();

    /* renamed from: j */
    C7307w mo31112j(C7292k c7292k, C6826L c6826l, InterfaceC7168f0 interfaceC7168f0);

    /* renamed from: k */
    C7307w mo31113k(C7383u1 c7383u1);

    /* renamed from: l */
    C7307w mo31114l(C7230k2 c7230k2, InterfaceC7168f0 interfaceC7168f0, C6826L c6826l);
}
