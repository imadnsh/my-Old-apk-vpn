package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import p000.C11753kQ1;

/* renamed from: io.sentry.M1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6832M1 implements InterfaceC7182h0 {

    /* renamed from: a */
    public static final C6832M1 f47488a = new C6832M1();

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: A */
    public final InterfaceC6877Y mo30545A() {
        return AbstractC6855S1.m30601d().mo30545A();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: B */
    public final C7307w mo30546B(ExceptionMechanismException exceptionMechanismException, C6826L c6826l) {
        return AbstractC6855S1.m30601d().mo30546B(exceptionMechanismException, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: C */
    public final C7307w mo30547C(C7276F c7276f, C7254n3 c7254n3, C6826L c6826l, C7420x1 c7420x1) {
        return AbstractC6855S1.m30601d().mo30547C(c7276f, c7254n3, c6826l, c7420x1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: D */
    public final InterfaceC7182h0 mo30548D(String str) {
        return AbstractC6855S1.m30601d().mo30548D("getCurrentScopes");
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: a */
    public final void mo30551a(long j) {
        AbstractC6855S1.m30601d().mo30551a(j);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: b */
    public final void mo30552b(boolean z) {
        AbstractC6855S1.m30599b();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30553c() {
        return AbstractC6855S1.m30601d().mo30553c();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: d */
    public final boolean mo30554d() {
        return AbstractC6855S1.m30601d().mo30554d();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: e */
    public final void mo30555e(C7176g c7176g) {
        mo30558h(c7176g, new C6826L());
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: f */
    public final C7377p mo30556f() {
        return AbstractC6855S1.m30601d().mo30556f();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: g */
    public final void mo30557g(String str, Boolean bool) {
        AbstractC6855S1.m30601d().mo30557g(str, bool);
    }

    @Override // io.sentry.InterfaceC7182h0
    public final InterfaceC7168f0 getScope() {
        return AbstractC6855S1.m30601d().getScope();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: h */
    public final void mo30558h(C7176g c7176g, C6826L c6826l) {
        AbstractC6855S1.m30601d().mo30558h(c7176g, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: i */
    public final C7307w mo30559i(C7213c c7213c, C6826L c6826l) {
        return AbstractC6855S1.m30601d().mo30559i(c7213c, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    public final boolean isEnabled() {
        return AbstractC6855S1.m30606i();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: j */
    public final C6864U2 mo30560j() {
        return AbstractC6855S1.m30601d().mo30560j();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: k */
    public final C7307w mo30561k(C7383u1 c7383u1) {
        return AbstractC6855S1.m30601d().mo30561k(c7383u1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30562l() {
        return AbstractC6855S1.m30601d().mo30562l();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: m */
    public final C7307w mo30563m(Throwable th, C6826L c6826l, InterfaceC6816I1 interfaceC6816I1) {
        return AbstractC6855S1.m30601d().mo30563m(th, c6826l, interfaceC6816I1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: n */
    public final void mo30564n() {
        AbstractC6855S1.m30601d().mo30564n();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: o */
    public final void mo30565o(Throwable th, C7180g3 c7180g3, String str) {
        AbstractC6855S1.m30601d().mo30565o(th, c7180g3, str);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: q */
    public final void mo30566q(EnumC6824K1 enumC6824K1, InterfaceC6816I1 interfaceC6816I1) {
        AbstractC6855S1.m30600c(enumC6824K1, interfaceC6816I1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: r */
    public final InterfaceC7237a mo30567r() {
        return AbstractC6855S1.m30601d().mo30567r();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: s */
    public final void mo30568s() {
        AbstractC6855S1.m30601d().mo30568s();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: t */
    public final C7307w mo30569t(C6872W2 c6872w2, C6826L c6826l) {
        return AbstractC6855S1.m30601d().mo30569t(c6872w2, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: u */
    public final C7307w mo30570u(EnumC7361t2 enumC7361t2, C11753kQ1 c11753kQ1) {
        return AbstractC6855S1.m30598a(enumC7361t2, c11753kQ1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: v */
    public final boolean mo30571v(InterfaceC7182h0 interfaceC7182h0) {
        return AbstractC6855S1.m30601d().mo30571v(interfaceC7182h0);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: w */
    public final C7307w mo30572w(C7230k2 c7230k2, C6826L c6826l) {
        return AbstractC6855S1.m30601d().mo30572w(c7230k2, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: x */
    public final InterfaceC7317r0 mo30573x(C7265p3 c7265p3, C7315q3 c7315q3) {
        return AbstractC6855S1.m30601d().mo30573x(c7265p3, c7315q3);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: y */
    public final InterfaceC7182h0 mo30574y() {
        return AbstractC6855S1.m30601d().mo30574y();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: z */
    public final Boolean mo30575z() {
        return AbstractC6855S1.m30601d().mo30575z();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final InterfaceC6881Z m36870clone() {
        return AbstractC6855S1.m30601d().m36870clone();
    }
}
