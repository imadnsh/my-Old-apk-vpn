package p000;

import java.util.Collection;

/* renamed from: hM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11255hM0 implements InterfaceC13701wL0 {

    /* renamed from: a */
    public final C13866xM0 f46236a;

    public C11255hM0(C13866xM0 c13866xM0) {
        this.f46236a = c13866xM0;
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: a */
    public final int mo30045a() {
        return this.f46236a.m35743h().f53944n;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC13701wL0
    /* renamed from: b */
    public final int mo30046b() {
        int i;
        C13866xM0 c13866xM0 = this.f46236a;
        if (c13866xM0.m35743h().f53941k.isEmpty()) {
            return 0;
        }
        int m35999C = AbstractC14007yB2.m35999C(c13866xM0.m35743h());
        int m29903g0 = AbstractC11188gw2.m29903g0(c13866xM0.m35743h());
        if (m29903g0 != 0 && (i = m35999C / m29903g0) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: c */
    public final boolean mo30047c() {
        return !((Collection) this.f46236a.m35743h().f53941k).isEmpty();
    }

    @Override // p000.InterfaceC13701wL0
    /* renamed from: d */
    public final int mo30048d() {
        return Math.max(0, this.f46236a.f60304e.f61775b.m4510h());
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.List] */
    @Override // p000.InterfaceC13701wL0
    /* renamed from: e */
    public final int mo30049e() {
        return Math.min(mo30045a() - 1, ((C12562pM0) AbstractC8207tz.m34804Z0(this.f46236a.m35743h().f53941k)).f54745a);
    }
}
