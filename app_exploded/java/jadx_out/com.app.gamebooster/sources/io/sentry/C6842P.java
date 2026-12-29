package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import p000.C11753kQ1;

/* renamed from: io.sentry.P */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6842P implements InterfaceC6881Z {

    /* renamed from: a */
    public final C6828L1 f47516a;

    public C6842P(C6828L1 c6828l1) {
        this.f47516a = c6828l1;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: A */
    public final InterfaceC6877Y mo30545A() {
        return this.f47516a.f47481h;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: B */
    public final C7307w mo30546B(ExceptionMechanismException exceptionMechanismException, C6826L c6826l) {
        return this.f47516a.m30550F(exceptionMechanismException, c6826l, null);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: C */
    public final C7307w mo30547C(C7276F c7276f, C7254n3 c7254n3, C6826L c6826l, C7420x1 c7420x1) {
        return this.f47516a.mo30547C(c7276f, c7254n3, c6826l, c7420x1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: D */
    public final InterfaceC7182h0 mo30548D(String str) {
        return this.f47516a.mo30548D("getCurrentScopes");
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: a */
    public final void mo30551a(long j) {
        this.f47516a.mo30551a(j);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: b */
    public final void mo30552b(boolean z) {
        this.f47516a.mo30552b(z);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30553c() {
        return this.f47516a.mo30553c();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: clone */
    public final InterfaceC6881Z m36869clone() {
        return this.f47516a.m36869clone();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: d */
    public final boolean mo30554d() {
        return this.f47516a.mo30554d();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: e */
    public final void mo30555e(C7176g c7176g) {
        this.f47516a.mo30555e(c7176g);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: f */
    public final C7377p mo30556f() {
        return this.f47516a.mo30556f();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: g */
    public final void mo30557g(String str, Boolean bool) {
        this.f47516a.mo30557g(str, bool);
    }

    @Override // io.sentry.InterfaceC7182h0
    public final InterfaceC7168f0 getScope() {
        return this.f47516a.f47474a;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: h */
    public final void mo30558h(C7176g c7176g, C6826L c6826l) {
        this.f47516a.mo30558h(c7176g, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: i */
    public final C7307w mo30559i(C7213c c7213c, C6826L c6826l) {
        return this.f47516a.mo30559i(c7213c, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    public final boolean isEnabled() {
        return this.f47516a.isEnabled();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: j */
    public final C6864U2 mo30560j() {
        return this.f47516a.mo30560j();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: k */
    public final C7307w mo30561k(C7383u1 c7383u1) {
        return this.f47516a.mo30561k(c7383u1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30562l() {
        return this.f47516a.mo30562l();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: m */
    public final C7307w mo30563m(Throwable th, C6826L c6826l, InterfaceC6816I1 interfaceC6816I1) {
        return this.f47516a.m30550F(th, c6826l, interfaceC6816I1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: n */
    public final void mo30564n() {
        this.f47516a.mo30564n();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: o */
    public final void mo30565o(Throwable th, C7180g3 c7180g3, String str) {
        this.f47516a.mo30565o(th, c7180g3, str);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: q */
    public final void mo30566q(EnumC6824K1 enumC6824K1, InterfaceC6816I1 interfaceC6816I1) {
        this.f47516a.mo30566q(enumC6824K1, interfaceC6816I1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: r */
    public final InterfaceC7237a mo30567r() {
        return this.f47516a.f47480g;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: s */
    public final void mo30568s() {
        this.f47516a.mo30568s();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: t */
    public final C7307w mo30569t(C6872W2 c6872w2, C6826L c6826l) {
        return this.f47516a.mo30569t(c6872w2, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: u */
    public final C7307w mo30570u(EnumC7361t2 enumC7361t2, C11753kQ1 c11753kQ1) {
        return this.f47516a.mo30570u(enumC7361t2, c11753kQ1);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: v */
    public final boolean mo30571v(InterfaceC7182h0 interfaceC7182h0) {
        return this.f47516a.mo30571v(interfaceC7182h0);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: w */
    public final C7307w mo30572w(C7230k2 c7230k2, C6826L c6826l) {
        return this.f47516a.mo30572w(c7230k2, c6826l);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: x */
    public final InterfaceC7317r0 mo30573x(C7265p3 c7265p3, C7315q3 c7315q3) {
        return this.f47516a.mo30573x(c7265p3, c7315q3);
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: y */
    public final InterfaceC7182h0 mo30574y() {
        return this.f47516a.f47477d;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: z */
    public final Boolean mo30575z() {
        return this.f47516a.mo30575z();
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m36871clone() {
        return this.f47516a.m36869clone();
    }
}
