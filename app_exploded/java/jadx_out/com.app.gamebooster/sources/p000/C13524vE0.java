package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: vE0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13524vE0 extends WD0 implements InterfaceC9526Qe0, InterfaceC13198tE0, InterfaceC11624jf0 {

    /* renamed from: m */
    public static final /* synthetic */ InterfaceC12711qF0[] f58922m = {IF1.f6249a.mo3774h(new C8963Ft1(C13524vE0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* renamed from: g */
    public final AbstractC12872rE0 f58923g;

    /* renamed from: h */
    public final String f58924h;

    /* renamed from: i */
    public final Object f58925i;

    /* renamed from: j */
    public final HF1 f58926j;

    /* renamed from: k */
    public final Object f58927k;

    /* renamed from: l */
    public final Object f58928l;

    public C13524vE0(AbstractC12872rE0 abstractC12872rE0, String str, String str2, InterfaceC9850We0 interfaceC9850We0, Object obj) {
        this.f58923g = abstractC12872rE0;
        this.f58924h = str2;
        this.f58925i = obj;
        this.f58926j = AbstractC1609YI.m8541w(interfaceC9850We0, new C7713n2(11, this, str));
        OM0 om0 = OM0.f10862b;
        this.f58927k = AbstractC13019s81.m34079V(om0, new C13361uE0(this, 0));
        this.f58928l = AbstractC13019s81.m34079V(om0, new C13361uE0(this, 1));
    }

    public final boolean equals(Object obj) {
        C13524vE0 m30373b = AbstractC11481il2.m30373b(obj);
        return m30373b != null && AbstractC10379bz0.m10859k(this.f58923g, m30373b.f58923g) && getName().equals(m30373b.getName()) && AbstractC10379bz0.m10859k(this.f58924h, m30373b.f58924h) && AbstractC10379bz0.m10859k(this.f58925i, m30373b.f58925i);
    }

    @Override // p000.InterfaceC9526Qe0
    public final int getArity() {
        return AbstractC13032sC2.m34147A(mo7880m());
    }

    @Override // p000.SD0
    public final String getName() {
        String m32911b = ((AbstractC7670mM) mo7883p()).getName().m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return m32911b;
    }

    public final int hashCode() {
        return this.f58924h.hashCode() + ((getName().hashCode() + (this.f58923g.hashCode() * 31)) * 31);
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return call(new Object[0]);
    }

    @Override // p000.InterfaceC13198tE0
    public final boolean isExternal() {
        return mo7883p().isExternal();
    }

    @Override // p000.InterfaceC13198tE0
    public final boolean isInfix() {
        return mo7883p().isInfix();
    }

    @Override // p000.InterfaceC13198tE0
    public final boolean isInline() {
        return mo7883p().isInline();
    }

    @Override // p000.InterfaceC13198tE0
    public final boolean isOperator() {
        return mo7883p().isOperator();
    }

    @Override // p000.SD0, p000.InterfaceC13198tE0
    public final boolean isSuspend() {
        return mo7883p().isSuspend();
    }

    @Override // p000.InterfaceC9310Me0
    /* renamed from: k */
    public final Object mo4761k(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, C6548fC c6548fC, Integer num) {
        return call(C10713e11.f43760a, obj, bool, obj2, obj3, obj4, c6548fC, num);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.WD0
    /* renamed from: m */
    public final InterfaceC0059At mo7880m() {
        return (InterfaceC0059At) this.f58927k.getValue();
    }

    @Override // p000.WD0
    /* renamed from: n */
    public final AbstractC12872rE0 mo7881n() {
        return this.f58923g;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.WD0
    /* renamed from: o */
    public final InterfaceC0059At mo7882o() {
        return (InterfaceC0059At) this.f58928l.getValue();
    }

    @Override // p000.WD0
    /* renamed from: s */
    public final boolean mo7886s() {
        return this.f58925i != AbstractC7854ot.NO_RECEIVER;
    }

    /* renamed from: t */
    public final AbstractC1194Rt m35099t(Constructor constructor, InterfaceC9850We0 interfaceC9850We0, boolean z) {
        Object obj = this.f58925i;
        Class<?> cls = null;
        if (!z) {
            C1652Yw c1652Yw = interfaceC9850We0 instanceof C1652Yw ? (C1652Yw) interfaceC9850We0 : null;
            if (c1652Yw != null) {
                C1652Yw c1652Yw2 = c1652Yw;
                if (!AbstractC0696KR.m4123e(c1652Yw2.getVisibility())) {
                    InterfaceC6464dx mo8770U = c1652Yw.mo8770U();
                    AbstractC10379bz0.m10864p(mo8770U, "getConstructedClass(...)");
                    if (!AbstractC13960xw0.m35933f(mo8770U) && !AbstractC0420GR.m2614p(c1652Yw.mo8770U())) {
                        List mo1413z = c1652Yw2.mo1413z();
                        AbstractC10379bz0.m10864p(mo1413z, "getValueParameters(...)");
                        List list = mo1413z;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                AbstractC13206tI0 type = ((Ml2) it.next()).getType();
                                AbstractC10379bz0.m10864p(type, "getType(...)");
                                if (C10987fk0.m29570i0(type)) {
                                    if (mo7886s()) {
                                        return new C0123Bt(constructor, AbstractC13019s81.m34118s(obj, mo7883p()), 0);
                                    }
                                    AbstractC10379bz0.m10865q(constructor, "constructor");
                                    Class declaringClass = constructor.getDeclaringClass();
                                    AbstractC10379bz0.m10864p(declaringClass, "getDeclaringClass(...)");
                                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                                    AbstractC10379bz0.m10864p(genericParameterTypes, "getGenericParameterTypes(...)");
                                    return new C0190Ct(constructor, declaringClass, cls, (Type[]) (genericParameterTypes.length <= 1 ? new Type[0] : AbstractC7626li.m32296o0(genericParameterTypes, 0, genericParameterTypes.length - 1)), 0);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (mo7886s()) {
            return new C0123Bt(constructor, AbstractC13019s81.m34118s(obj, mo7883p()), 1);
        }
        AbstractC10379bz0.m10865q(constructor, "constructor");
        Class declaringClass2 = constructor.getDeclaringClass();
        AbstractC10379bz0.m10864p(declaringClass2, "getDeclaringClass(...)");
        Class declaringClass3 = constructor.getDeclaringClass();
        Class<?> declaringClass4 = declaringClass3.getDeclaringClass();
        if (declaringClass4 != null && !Modifier.isStatic(declaringClass3.getModifiers())) {
            cls = declaringClass4;
        }
        Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
        AbstractC10379bz0.m10864p(genericParameterTypes2, "getGenericParameterTypes(...)");
        return new C0190Ct(constructor, declaringClass2, cls, genericParameterTypes2, 1);
    }

    public final String toString() {
        C0095BR c0095br = PF1.f11447a;
        return PF1.m5565b(mo7883p());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        if (r1.isInterface() == true) goto L14;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC1130Qt m35100u(java.lang.reflect.Method r6, boolean r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo7886s()
            if (r0 == 0) goto L43
            Nt r0 = new Nt
            We0 r1 = r5.mo7883p()
            hK0 r1 = r1.mo896E()
            java.lang.Object r2 = r5.f58925i
            if (r1 == 0) goto L37
            tI0 r1 = r1.getType()
            boolean r1 = p000.AbstractC13960xw0.m35930c(r1)
            r3 = 1
            if (r1 != r3) goto L37
            java.lang.Class[] r1 = r6.getParameterTypes()
            java.lang.String r4 = "getParameterTypes(...)"
            p000.AbstractC10379bz0.m10864p(r1, r4)
            java.lang.Object r1 = p000.AbstractC7626li.m32304w0(r1)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L37
            boolean r1 = r1.isInterface()
            if (r1 != r3) goto L37
            goto L3f
        L37:
            We0 r1 = r5.mo7883p()
            java.lang.Object r2 = p000.AbstractC13019s81.m34118s(r2, r1)
        L3f:
            r0.<init>(r6, r7, r2)
            return r0
        L43:
            Pt r7 = new Pt
            r0 = 2
            r7.<init>(r6, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13524vE0.m35100u(java.lang.reflect.Method, boolean):Qt");
    }

    @Override // p000.WD0
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9850We0 mo7883p() {
        InterfaceC12711qF0 interfaceC12711qF0 = f58922m[0];
        Object invoke = this.f58926j.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (InterfaceC9850We0) invoke;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return call(obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return call(obj, obj2);
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return call(obj, obj2, obj3);
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        return call(obj, obj2, obj3, obj4);
    }

    @Override // p000.InterfaceC9148Je0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return call(obj, obj2, obj3, obj4, obj5);
    }

    @Override // p000.InterfaceC9202Ke0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return call(obj, obj2, obj3, obj4, obj5, obj6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C13524vE0(p000.AbstractC12872rE0 r8, p000.InterfaceC9850We0 r9) {
        /*
            r7 = this;
            java.lang.String r0 = "descriptor"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            r0 = r9
            mM r0 = (p000.AbstractC7670mM) r0
            o41 r0 = r0.getName()
            java.lang.String r3 = r0.m32911b()
            java.lang.String r0 = "asString(...)"
            p000.AbstractC10379bz0.m10864p(r3, r0)
            R81 r0 = p000.AbstractC13211tK1.m34639c(r9)
            java.lang.String r4 = r0.mo6250j()
            java.lang.Object r6 = p000.AbstractC7854ot.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13524vE0.<init>(rE0, We0):void");
    }
}
