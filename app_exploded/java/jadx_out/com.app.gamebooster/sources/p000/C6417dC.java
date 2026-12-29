package p000;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* renamed from: dC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6417dC extends AbstractC0340FC {

    /* renamed from: a */
    public final long f43230a;

    /* renamed from: b */
    public final boolean f43231b;

    /* renamed from: c */
    public final boolean f43232c;

    /* renamed from: d */
    public HashSet f43233d;

    /* renamed from: e */
    public final LinkedHashSet f43234e = new LinkedHashSet();

    /* renamed from: f */
    public final C9433Ol1 f43235f = new C9433Ol1(C12956rn1.f56457d, C6505eZ.f44224h);

    /* renamed from: g */
    public final /* synthetic */ C6548fC f43236g;

    public C6417dC(C6548fC c6548fC, long j, boolean z, boolean z2, Ow2 ow2) {
        this.f43236g = c6548fC;
        this.f43230a = j;
        this.f43231b = z;
        this.f43232c = z2;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: a */
    public final void mo2210a(C0752LC c0752lc, Function2 function2) {
        this.f43236g.f44766b.mo2210a(c0752lc, function2);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: b */
    public final P31 mo2211b(C0752LC c0752lc, C0496HT c0496ht, Function2 function2) {
        return this.f43236g.f44766b.mo2211b(c0752lc, c0496ht, function2);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: c */
    public final void mo2212c() {
        C6548fC c6548fC = this.f43236g;
        c6548fC.f44744A--;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: d */
    public final boolean mo2213d() {
        return this.f43236g.f44766b.mo2213d();
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: e */
    public final boolean mo2214e() {
        return this.f43231b;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: f */
    public final boolean mo2215f() {
        return this.f43232c;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: g */
    public final long mo2216g() {
        return this.f43230a;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: h */
    public final InterfaceC0276EC mo2217h() {
        return this.f43236g.f44772h;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: i */
    public final InterfaceC13119sn1 mo2218i() {
        return (InterfaceC13119sn1) this.f43235f.getValue();
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: j */
    public final InterfaceC0481HG mo2219j() {
        return this.f43236g.f44766b.mo2219j();
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: k */
    public final boolean mo2220k() {
        return this.f43236g.f44766b.mo2220k();
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: l */
    public final void mo2221l(C0752LC c0752lc) {
        C6548fC c6548fC = this.f43236g;
        c6548fC.f44766b.mo2221l(c6548fC.f44772h);
        c6548fC.f44766b.mo2221l(c0752lc);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: m */
    public final AbstractC13164t21 mo2222m(AbstractC13327u21 abstractC13327u21) {
        return this.f43236g.f44766b.mo2222m(abstractC13327u21);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: n */
    public final P31 mo2223n(C0752LC c0752lc, C0496HT c0496ht, P31 p31) {
        return this.f43236g.f44766b.mo2223n(c0752lc, c0496ht, p31);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: o */
    public final void mo2224o(Set set) {
        HashSet hashSet = this.f43233d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f43233d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: p */
    public final void mo2225p(C6548fC c6548fC) {
        this.f43234e.add(c6548fC);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: q */
    public final void mo2226q(ND1 nd1) {
        this.f43236g.f44766b.mo2226q(nd1);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: r */
    public final void mo2227r(C0752LC c0752lc) {
        this.f43236g.f44766b.mo2227r(c0752lc);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: s */
    public final InterfaceC7855ou mo2228s(C7684ma c7684ma) {
        return this.f43236g.f44766b.mo2228s(c7684ma);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: t */
    public final void mo2229t() {
        this.f43236g.f44744A++;
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: u */
    public final void mo2230u(InterfaceC1537XB interfaceC1537XB) {
        HashSet hashSet = this.f43233d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                AbstractC10379bz0.m10863o(interfaceC1537XB, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(((C6548fC) interfaceC1537XB).m29374w());
            }
        }
        Cg2.m1330k(this.f43234e).remove(interfaceC1537XB);
    }

    @Override // p000.AbstractC0340FC
    /* renamed from: v */
    public final void mo2231v(C0752LC c0752lc) {
        this.f43236g.f44766b.mo2231v(c0752lc);
    }

    /* renamed from: w */
    public final void m28798w() {
        LinkedHashSet<C6548fC> linkedHashSet = this.f43234e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f43233d;
        if (hashSet != null) {
            for (C6548fC c6548fC : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c6548fC.m29374w());
                }
            }
        }
        linkedHashSet.clear();
    }
}
