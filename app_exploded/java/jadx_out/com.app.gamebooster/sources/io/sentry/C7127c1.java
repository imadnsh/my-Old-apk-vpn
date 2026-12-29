package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.logger.C7241e;
import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7307w;
import io.sentry.transport.C7377p;
import io.sentry.util.C7390f;
import p000.C11753kQ1;

/* renamed from: io.sentry.c1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7127c1 implements InterfaceC7182h0 {

    /* renamed from: b */
    public static final C7127c1 f48594b = new C7127c1();

    /* renamed from: a */
    public final C7390f f48595a = new C7390f(new C6787B0(2));

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: A */
    public final InterfaceC6877Y mo30545A() {
        return C6854S0.f47529c;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: B */
    public final C7307w mo30546B(ExceptionMechanismException exceptionMechanismException, C6826L c6826l) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: C */
    public final C7307w mo30547C(C7276F c7276f, C7254n3 c7254n3, C6826L c6826l, C7420x1 c7420x1) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: D */
    public final InterfaceC7182h0 mo30548D(String str) {
        return f48594b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: a */
    public final void mo30551a(long j) {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: b */
    public final void mo30552b(boolean z) {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30553c() {
        return null;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: clone */
    public final InterfaceC6881Z m36870clone() {
        return C6874X0.f47579b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: d */
    public final boolean mo30554d() {
        return true;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: e */
    public final void mo30555e(C7176g c7176g) {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: f */
    public final C7377p mo30556f() {
        return null;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: g */
    public final void mo30557g(String str, Boolean bool) {
    }

    @Override // io.sentry.InterfaceC7182h0
    public final InterfaceC7168f0 getScope() {
        return C7119b1.f48575b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: h */
    public final void mo30558h(C7176g c7176g, C6826L c6826l) {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: i */
    public final C7307w mo30559i(C7213c c7213c, C6826L c6826l) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    public final boolean isEnabled() {
        return false;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: j */
    public final C6864U2 mo30560j() {
        return (C6864U2) this.f48595a.m31291a();
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: k */
    public final C7307w mo30561k(C7383u1 c7383u1) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30562l() {
        return null;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: m */
    public final C7307w mo30563m(Throwable th, C6826L c6826l, InterfaceC6816I1 interfaceC6816I1) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: n */
    public final void mo30564n() {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: o */
    public final void mo30565o(Throwable th, C7180g3 c7180g3, String str) {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: p */
    public final boolean mo30652p() {
        return true;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: q */
    public final void mo30566q(EnumC6824K1 enumC6824K1, InterfaceC6816I1 interfaceC6816I1) {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: r */
    public final InterfaceC7237a mo30567r() {
        return C7241e.f48872a;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: s */
    public final void mo30568s() {
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: t */
    public final C7307w mo30569t(C6872W2 c6872w2, C6826L c6826l) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: u */
    public final C7307w mo30570u(EnumC7361t2 enumC7361t2, C11753kQ1 c11753kQ1) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: v */
    public final boolean mo30571v(InterfaceC7182h0 interfaceC7182h0) {
        return false;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: w */
    public final C7307w mo30572w(C7230k2 c7230k2, C6826L c6826l) {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: x */
    public final InterfaceC7317r0 mo30573x(C7265p3 c7265p3, C7315q3 c7315q3) {
        return C7234l1.f48862a;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: y */
    public final InterfaceC7182h0 mo30574y() {
        return null;
    }

    @Override // io.sentry.InterfaceC7182h0
    /* renamed from: z */
    public final Boolean mo30575z() {
        return null;
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m36874clone() {
        return C6874X0.f47579b;
    }
}
