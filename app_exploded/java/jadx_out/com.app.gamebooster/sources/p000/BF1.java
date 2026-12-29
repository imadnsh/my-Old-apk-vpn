package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.TypeVariable;
import java.util.Collection;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BF1 extends AbstractC12875rF1 implements InterfaceC10249bA0 {

    /* renamed from: a */
    public final TypeVariable f932a;

    public BF1(TypeVariable typeVariable) {
        AbstractC10379bz0.m10865q(typeVariable, "typeVariable");
        this.f932a = typeVariable;
    }

    @Override // p000.InterfaceC10249bA0
    /* renamed from: a */
    public final C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        Annotation[] declaredAnnotations;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        TypeVariable typeVariable = this.f932a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        if (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) {
            return null;
        }
        return AbstractC14007yB2.m36042s(declaredAnnotations, c9576Rc0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BF1) {
            return AbstractC10379bz0.m10859k(this.f932a, ((BF1) obj).f932a);
        }
        return false;
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        TypeVariable typeVariable = this.f932a;
        AnnotatedElement annotatedElement = typeVariable instanceof AnnotatedElement ? (AnnotatedElement) typeVariable : null;
        return (annotatedElement == null || (declaredAnnotations = annotatedElement.getDeclaredAnnotations()) == null) ? C12994s00.f56619a : AbstractC14007yB2.m36043t(declaredAnnotations);
    }

    public final int hashCode() {
        return this.f932a.hashCode();
    }

    public final String toString() {
        return BF1.class.getName() + ": " + this.f932a;
    }
}
