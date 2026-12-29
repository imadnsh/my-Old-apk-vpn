package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import p000.C11753kQ1;

/* renamed from: io.sentry.h0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC7182h0 {
    /* renamed from: A */
    InterfaceC6877Y mo30545A();

    /* renamed from: B */
    C7307w mo30546B(ExceptionMechanismException exceptionMechanismException, C6826L c6826l);

    /* renamed from: C */
    C7307w mo30547C(C7276F c7276f, C7254n3 c7254n3, C6826L c6826l, C7420x1 c7420x1);

    /* renamed from: D */
    InterfaceC7182h0 mo30548D(String str);

    /* renamed from: a */
    void mo30551a(long j);

    /* renamed from: b */
    void mo30552b(boolean z);

    /* renamed from: c */
    InterfaceC7262p0 mo30553c();

    InterfaceC6881Z clone();

    /* renamed from: d */
    boolean mo30554d();

    /* renamed from: e */
    void mo30555e(C7176g c7176g);

    /* renamed from: f */
    C7377p mo30556f();

    /* renamed from: g */
    void mo30557g(String str, Boolean bool);

    InterfaceC7168f0 getScope();

    /* renamed from: h */
    void mo30558h(C7176g c7176g, C6826L c6826l);

    /* renamed from: i */
    C7307w mo30559i(C7213c c7213c, C6826L c6826l);

    boolean isEnabled();

    /* renamed from: j */
    C6864U2 mo30560j();

    /* renamed from: k */
    C7307w mo30561k(C7383u1 c7383u1);

    /* renamed from: l */
    InterfaceC7317r0 mo30562l();

    /* renamed from: m */
    C7307w mo30563m(Throwable th, C6826L c6826l, InterfaceC6816I1 interfaceC6816I1);

    /* renamed from: n */
    void mo30564n();

    /* renamed from: o */
    void mo30565o(Throwable th, C7180g3 c7180g3, String str);

    /* renamed from: p */
    default boolean mo30652p() {
        return false;
    }

    /* renamed from: q */
    void mo30566q(EnumC6824K1 enumC6824K1, InterfaceC6816I1 interfaceC6816I1);

    /* renamed from: r */
    InterfaceC7237a mo30567r();

    /* renamed from: s */
    void mo30568s();

    /* renamed from: t */
    C7307w mo30569t(C6872W2 c6872w2, C6826L c6826l);

    /* renamed from: u */
    C7307w mo30570u(EnumC7361t2 enumC7361t2, C11753kQ1 c11753kQ1);

    /* renamed from: v */
    boolean mo30571v(InterfaceC7182h0 interfaceC7182h0);

    /* renamed from: w */
    C7307w mo30572w(C7230k2 c7230k2, C6826L c6826l);

    /* renamed from: x */
    InterfaceC7317r0 mo30573x(C7265p3 c7265p3, C7315q3 c7315q3);

    /* renamed from: y */
    InterfaceC7182h0 mo30574y();

    /* renamed from: z */
    Boolean mo30575z();
}
