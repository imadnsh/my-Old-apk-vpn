package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: nF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12220nF1 extends AbstractC12875rF1 implements InterfaceC10249bA0, QA0 {

    /* renamed from: a */
    public final Class f53079a;

    public C12220nF1(Class cls) {
        AbstractC10379bz0.m10865q(cls, "klass");
        this.f53079a = cls;
    }

    @Override // p000.InterfaceC10249bA0
    /* renamed from: a */
    public final C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        Annotation[] declaredAnnotations;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        Class cls = this.f53079a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC14007yB2.m36042s(declaredAnnotations, c9576Rc0);
    }

    /* renamed from: b */
    public final Collection m32658b() {
        Field[] declaredFields = this.f53079a.getDeclaredFields();
        AbstractC10379bz0.m10864p(declaredFields, "getDeclaredFields(...)");
        return AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34898o0(new U70(AbstractC7626li.m32283b0(declaredFields), false, C11731kF1.f50715b), C11894lF1.f51429b));
    }

    /* renamed from: c */
    public final C9576Rc0 m32659c() {
        return AbstractC10426cF1.m11011a(this.f53079a).m32095a();
    }

    /* renamed from: d */
    public final Collection m32660d() {
        Method[] declaredMethods = this.f53079a.getDeclaredMethods();
        AbstractC10379bz0.m10864p(declaredMethods, "getDeclaredMethods(...)");
        return AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34898o0(AbstractC13386uQ1.m34892i0(AbstractC7626li.m32283b0(declaredMethods), new C0463H(this, 27)), C12057mF1.f52288b));
    }

    /* renamed from: e */
    public final C12352o41 m32661e() {
        Class cls = this.f53079a;
        return cls.isAnonymousClass() ? C12352o41.m32908e(AbstractC13814x12.m35619e1(cls.getName(), ".")) : C12352o41.m32908e(cls.getSimpleName());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C12220nF1) {
            return AbstractC10379bz0.m10859k(this.f53079a, ((C12220nF1) obj).f53079a);
        }
        return false;
    }

    /* renamed from: f */
    public final ArrayList m32662f() {
        Class cls = this.f53079a;
        AbstractC10379bz0.m10865q(cls, "clazz");
        C1320Ts c1320Ts = AbstractC0492HP.f5753m;
        if (c1320Ts == null) {
            try {
                c1320Ts = new C1320Ts(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 16);
            } catch (NoSuchMethodException unused) {
                c1320Ts = new C1320Ts(r3, r3, r3, r3, 16);
            }
            AbstractC0492HP.f5753m = c1320Ts;
        }
        Method method = (Method) c1320Ts.f15041e;
        r3 = method != null ? (Object[]) method.invoke(cls, null) : null;
        if (r3 == null) {
            r3 = new Object[0];
        }
        ArrayList arrayList = new ArrayList(r3.length);
        for (Object obj : r3) {
            arrayList.add(new C14177zF1(obj));
        }
        return arrayList;
    }

    /* renamed from: g */
    public final boolean m32663g() {
        Class cls = this.f53079a;
        AbstractC10379bz0.m10865q(cls, "clazz");
        C1320Ts c1320Ts = AbstractC0492HP.f5753m;
        Boolean bool = null;
        if (c1320Ts == null) {
            try {
                c1320Ts = new C1320Ts(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null), 16);
            } catch (NoSuchMethodException unused) {
                c1320Ts = new C1320Ts(bool, bool, bool, bool, 16);
            }
            AbstractC0492HP.f5753m = c1320Ts;
        }
        Method method = (Method) c1320Ts.f15040d;
        if (method != null) {
            Object invoke = method.invoke(cls, null);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) invoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class cls = this.f53079a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? C12994s00.f56619a : AbstractC14007yB2.m36043t(declaredAnnotations);
    }

    @Override // p000.QA0
    public final ArrayList getTypeParameters() {
        TypeVariable[] typeParameters = this.f53079a.getTypeParameters();
        AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable typeVariable : typeParameters) {
            arrayList.add(new BF1(typeVariable));
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.f53079a.hashCode();
    }

    public final String toString() {
        return C12220nF1.class.getName() + ": " + this.f53079a;
    }
}
