package io.sentry;

import io.sentry.featureflags.C7175d;
import io.sentry.featureflags.InterfaceC7174c;
import io.sentry.internal.debugmeta.C7213c;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7291j;
import io.sentry.protocol.C7302r;
import io.sentry.protocol.C7307w;
import io.sentry.util.C7390f;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import p000.C8500yQ;

/* renamed from: io.sentry.b1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7119b1 implements InterfaceC7168f0 {

    /* renamed from: b */
    public static final C7119b1 f48575b = new C7119b1();

    /* renamed from: a */
    public final C7390f f48576a = new C7390f(new C6787B0(1));

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: A */
    public final void mo30454A(InterfaceC7317r0 interfaceC7317r0) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: B */
    public final List mo30455B() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: C */
    public final C7279I mo30456C() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: D */
    public final String mo30457D() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: E */
    public final void mo30458E() {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: F */
    public final void mo30459F(String str) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: G */
    public final InterfaceC7174c mo30460G() {
        return C7175d.f48722a;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: H */
    public final void mo30461H(String str) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: I */
    public final C7171f3 mo30462I() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: J */
    public final EnumC7361t2 mo30463J() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: K */
    public final void mo30464K(C8500yQ c8500yQ) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: L */
    public final C8500yQ mo30465L() {
        return new C8500yQ(6);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: M */
    public final void mo30466M(String str) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: N */
    public final InterfaceC7228k0 mo30467N() {
        return C7169f1.f48693a;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: O */
    public final void mo30468O(C6871W1 c6871w1) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: P */
    public final void mo30469P(Object obj, String str) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: Q */
    public final List mo30470Q() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: R */
    public final void mo30471R(C7230k2 c7230k2) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: S */
    public final void mo30472S() {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: T */
    public final C8500yQ mo30473T(InterfaceC6796D1 interfaceC6796D1) {
        return new C8500yQ(6);
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: U */
    public final void mo30474U(InterfaceC6804F1 interfaceC6804F1) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: V */
    public final void mo30475V(C7307w c7307w) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: W */
    public final List mo30476W() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: a */
    public final C7302r mo30477a() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: c */
    public final InterfaceC7262p0 mo30478c() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    public final void clear() {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: clone */
    public final InterfaceC7168f0 m36878clone() {
        return f48575b;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: e */
    public final void mo30479e(C7176g c7176g) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: g */
    public final void mo30480g(String str, Boolean bool) {
    }

    @Override // io.sentry.InterfaceC7168f0
    public final Map getAttributes() {
        return new HashMap();
    }

    @Override // io.sentry.InterfaceC7168f0
    public final Map getExtras() {
        return new HashMap();
    }

    @Override // io.sentry.InterfaceC7168f0
    public final C7291j getFeatureFlags() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    public final String getScreen() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: h */
    public final void mo30481h(C7176g c7176g, C6826L c6826l) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: i */
    public final void mo30482i(List list) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: j */
    public final C6864U2 mo30483j() {
        return (C6864U2) this.f48576a.m31291a();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: k */
    public final void mo30484k(C7279I c7279i) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: l */
    public final InterfaceC7317r0 mo30485l() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: m */
    public final void mo30486m(String str, String str2) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: n */
    public final C7171f3 mo30487n() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: o */
    public final void mo30488o(Throwable th, C7180g3 c7180g3, String str) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: p */
    public final C7307w mo30489p() {
        return C7307w.f49159b;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: q */
    public final void mo30490q(String str, String str2) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: r */
    public final void mo30491r(C7307w c7307w) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: s */
    public final C7213c mo30492s() {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: t */
    public final Queue mo30493t() {
        return new ArrayDeque();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: u */
    public final void mo30494u(Object obj, String str) {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: v */
    public final C7171f3 mo30495v(InterfaceC6800E1 interfaceC6800E1) {
        return null;
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: w */
    public final Map mo30496w() {
        return new HashMap();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: x */
    public final void mo30497x() {
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: y */
    public final List mo30498y() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7168f0
    /* renamed from: z */
    public final C7286e mo30499z() {
        return new C7286e();
    }

    /* renamed from: clone, reason: collision with other method in class */
    public final Object m36873clone() {
        return f48575b;
    }
}
