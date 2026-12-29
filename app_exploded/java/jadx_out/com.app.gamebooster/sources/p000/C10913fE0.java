package p000;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: fE0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10913fE0 extends AbstractC12872rE0 implements XD0, InterfaceC11891lE0, EF0 {

    /* renamed from: d */
    public static final HashSet f44835d;

    /* renamed from: b */
    public final Class f44836b;

    /* renamed from: c */
    public final Object f44837c;

    static {
        LinkedHashSet linkedHashSet = AbstractC10791eY1.f44216a;
        HashSet hashSet = new HashSet();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            hashSet.add(((C7576kx) it.next()).m32095a().f13237a.toString());
        }
        f44835d = hashSet;
    }

    public C10913fE0(Class cls) {
        AbstractC10379bz0.m10865q(cls, "jClass");
        this.f44836b = cls;
        this.f44837c = AbstractC13019s81.m34079V(OM0.f10862b, new ZD0(this, 0));
    }

    /* renamed from: z */
    public static C6662gx m29403z(C7576kx c7576kx, C12885rK1 c12885rK1) {
        C0834MR c0834mr = c12885rK1.f56068a;
        C13320u00 c13320u00 = new C13320u00((InterfaceC12998s11) c0834mr.f9335b, c7576kx.f51275a, 0);
        C12352o41 m32099f = c7576kx.m32099f();
        N01 n01 = N01.f9825b;
        EnumC7707mx enumC7707mx = EnumC7707mx.f52833a;
        List m7483R = Uv2.m7483R(((InterfaceC12998s11) c0834mr.f9335b).mo3720e().m30015k("Any").mo2810h());
        C14038yR0 c14038yR0 = (C14038yR0) c0834mr.f9334a;
        C6662gx c6662gx = new C6662gx(c13320u00, m32099f, n01, enumC7707mx, m7483R, c14038yR0);
        c6662gx.m29923l0(new C10750eE0(c14038yR0, c6662gx), C13972y00.f60869a, null);
        return c6662gx;
    }

    /* renamed from: A */
    public final C7576kx m29404A() {
        EnumC9931Xr1 m32651d;
        C7576kx c7576kx = AbstractC13211tK1.f57663a;
        Class cls = this.f44836b;
        AbstractC10379bz0.m10865q(cls, "klass");
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            AbstractC10379bz0.m10864p(componentType, "getComponentType(...)");
            m32651d = componentType.isPrimitive() ? EnumC12215nD0.m32649b(componentType.getSimpleName()).m32651d() : null;
            if (m32651d != null) {
                return new C7576kx(GZ1.f5082l, m32651d.f18035b);
            }
            C9576Rc0 m6763g = FZ1.f4351g.m6763g();
            return new C7576kx(m6763g.m6439b(), m6763g.f13237a.m6762f());
        }
        if (cls.equals(Void.TYPE)) {
            return AbstractC13211tK1.f57663a;
        }
        m32651d = cls.isPrimitive() ? EnumC12215nD0.m32649b(cls.getSimpleName()).m32651d() : null;
        if (m32651d != null) {
            return new C7576kx(GZ1.f5082l, m32651d.f18034a);
        }
        C7576kx m11011a = AbstractC10426cF1.m11011a(cls);
        if (!m11011a.f51277c) {
            String str = JA0.f6870a;
            C9576Rc0 m32095a = m11011a.m32095a();
            AbstractC10379bz0.m10865q(m32095a, "fqName");
            C7576kx c7576kx2 = (C7576kx) JA0.f6877h.get(m32095a.f13237a);
            if (c7576kx2 != null) {
                return c7576kx2;
            }
        }
        return m11011a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC11891lE0
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public final InterfaceC6464dx getDescriptor() {
        return ((C10423cE0) this.f44837c.getValue()).m11010b();
    }

    @Override // p000.InterfaceC1387Uw
    /* renamed from: a */
    public final Class mo6978a() {
        return this.f44836b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.XD0
    /* renamed from: b */
    public final List mo8164b() {
        HF1 hf1 = ((C10423cE0) this.f44837c.getValue()).f22336j;
        InterfaceC12711qF0 interfaceC12711qF0 = C10423cE0.f22328q[7];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (List) invoke;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.XD0
    /* renamed from: d */
    public final Collection mo8165d() {
        HF1 hf1 = ((C10423cE0) this.f44837c.getValue()).f22334h;
        InterfaceC12711qF0 interfaceC12711qF0 = C10423cE0.f22328q[4];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (Collection) invoke;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10913fE0) && AbstractC13019s81.m34066I(this).equals(AbstractC13019s81.m34066I((XD0) obj));
    }

    @Override // p000.XD0
    /* renamed from: g */
    public final boolean mo8166g(Object obj) {
        List list = AbstractC10426cF1.f22345a;
        Class cls = this.f44836b;
        AbstractC10379bz0.m10865q(cls, "<this>");
        Integer num = (Integer) AbstractC10426cF1.f22348d.get(cls);
        if (num != null) {
            return Cg2.m1312a0(num.intValue(), obj);
        }
        Class cls2 = (Class) AbstractC10426cF1.f22347c.get(cls);
        if (cls2 != null) {
            cls = cls2;
        }
        return cls.isInstance(obj);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.RD0
    public final List getAnnotations() {
        HF1 hf1 = ((C10423cE0) this.f44837c.getValue()).f22331e;
        InterfaceC12711qF0 interfaceC12711qF0 = C10423cE0.f22328q[1];
        Object invoke = hf1.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (List) invoke;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.XD0
    /* renamed from: h */
    public final String mo8167h() {
        HF1 hf1 = ((C10423cE0) this.f44837c.getValue()).f22333g;
        InterfaceC12711qF0 interfaceC12711qF0 = C10423cE0.f22328q[3];
        return (String) hf1.invoke();
    }

    @Override // p000.XD0
    public final int hashCode() {
        return AbstractC13019s81.m34066I(this).hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.XD0
    /* renamed from: i */
    public final String mo8168i() {
        HF1 hf1 = ((C10423cE0) this.f44837c.getValue()).f22332f;
        InterfaceC12711qF0 interfaceC12711qF0 = C10423cE0.f22328q[2];
        return (String) hf1.invoke();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.XD0
    /* renamed from: l */
    public final boolean mo8169l() {
        C13856xH0 c13856xH0 = (C13856xH0) ((C10423cE0) this.f44837c.getValue()).f22329c.getValue();
        if (c13856xH0 == null) {
            return false;
        }
        C11197gz2 c11197gz2 = AbstractC8190tj.f57954c;
        InterfaceC12711qF0 interfaceC12711qF0 = AbstractC8190tj.f57952a[14];
        c11197gz2.getClass();
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
        C8343w2 c8343w2 = (C8343w2) c11197gz2.f45980c;
        return ((((Number) ((L31) c11197gz2.f45979b).get(c13856xH0)).intValue() >>> c8343w2.f59473a) & ((1 << c8343w2.f59474b) - 1)) == c8343w2.f59475c;
    }

    @Override // p000.AbstractC12872rE0
    /* renamed from: o */
    public final Collection mo6979o() {
        InterfaceC6464dx descriptor = getDescriptor();
        if (descriptor.mo4957b() == EnumC7707mx.f52834b || descriptor.mo4957b() == EnumC7707mx.f52838f) {
            return C12994s00.f56619a;
        }
        Collection mo4958d = descriptor.mo4958d();
        AbstractC10379bz0.m10864p(mo4958d, "getConstructors(...)");
        return mo4958d;
    }

    @Override // p000.AbstractC12872rE0
    /* renamed from: p */
    public final Collection mo6980p(C12352o41 c12352o41) {
        InterfaceC10139aZ0 mo367y = getDescriptor().mo2810h().mo367y();
        T81 t81 = T81.f14492b;
        Collection mo1497c = mo367y.mo1497c(c12352o41, t81);
        InterfaceC10139aZ0 mo4956a0 = getDescriptor().mo4956a0();
        AbstractC10379bz0.m10864p(mo4956a0, "getStaticScope(...)");
        return AbstractC8207tz.m34810f1(mo4956a0.mo1497c(c12352o41, t81), mo1497c);
    }

    @Override // p000.AbstractC12872rE0
    /* renamed from: q */
    public final InterfaceC14276zt1 mo6981q(int i) {
        Class<?> declaringClass;
        Class cls = this.f44836b;
        if (cls.getSimpleName().equals("DefaultImpls") && (declaringClass = cls.getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((C10913fE0) AbstractC13019s81.m34068K(declaringClass)).mo6981q(i);
        }
        InterfaceC6464dx descriptor = getDescriptor();
        C1553XR c1553xr = descriptor instanceof C1553XR ? (C1553XR) descriptor : null;
        if (c1553xr != null) {
            C9773Ut1 c9773Ut1 = c1553xr.f17652e;
            C9582Rf0 c9582Rf0 = ED0.f3242j;
            AbstractC10379bz0.m10864p(c9582Rf0, "classLocalVariable");
            C13140su1 c13140su1 = (C13140su1) C90.m1061M(c9773Ut1, c9582Rf0, i);
            if (c13140su1 != null) {
                BL0 bl0 = c1553xr.f17659l;
                return (InterfaceC14276zt1) AbstractC11481il2.m30377f(this.f44836b, c13140su1, (InterfaceC12681q41) bl0.f988b, (QU1) bl0.f990d, c1553xr.f17653f, C0529I.f6131e);
            }
        }
        return null;
    }

    @Override // p000.AbstractC12872rE0
    /* renamed from: t */
    public final Collection mo6983t(C12352o41 c12352o41) {
        InterfaceC10139aZ0 mo367y = getDescriptor().mo2810h().mo367y();
        T81 t81 = T81.f14492b;
        Collection mo1496b = mo367y.mo1496b(c12352o41, t81);
        InterfaceC10139aZ0 mo4956a0 = getDescriptor().mo4956a0();
        AbstractC10379bz0.m10864p(mo4956a0, "getStaticScope(...)");
        return AbstractC8207tz.m34810f1(mo4956a0.mo1496b(c12352o41, t81), mo1496b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("class ");
        C7576kx m29404A = m29404A();
        C9576Rc0 c9576Rc0 = m29404A.f51275a;
        String m2531m = c9576Rc0.f13237a.m6760c() ? "" : GD0.m2531m(new StringBuilder(), c9576Rc0.f13237a.f14001a, FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(m2531m + E12.m1731r0(m29404A.f51276b.f13237a.f14001a, FilenameUtils.EXTENSION_SEPARATOR, '$'));
        return sb.toString();
    }
}
