package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Collection;

/* renamed from: vF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC13527vF1 extends AbstractC12875rF1 implements InterfaceC10249bA0, InterfaceC11880lA0 {
    @Override // p000.InterfaceC10249bA0
    /* renamed from: a */
    public final C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        Member mo33517b = mo33517b();
        AbstractC10379bz0.m10863o(mo33517b, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) mo33517b).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return AbstractC14007yB2.m36042s(declaredAnnotations, c9576Rc0);
        }
        return null;
    }

    /* renamed from: b */
    public abstract Member mo33517b();

    /* renamed from: c */
    public final C12352o41 m35104c() {
        String name = mo33517b().getName();
        return name != null ? C12352o41.m32908e(name) : AbstractC10954fY1.f45042a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList m35105d(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13527vF1.m35105d(java.lang.reflect.Type[], java.lang.annotation.Annotation[][], boolean):java.util.ArrayList");
    }

    /* renamed from: e */
    public final AbstractC0939O3 m35106e() {
        int modifiers = mo33517b().getModifiers();
        return Modifier.isPublic(modifiers) ? Fp2.f4538d : Modifier.isPrivate(modifiers) ? Cp2.f2233d : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? YA0.f18320d : XA0.f17492d : WA0.f16778d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC13527vF1) && AbstractC10379bz0.m10859k(mo33517b(), ((AbstractC13527vF1) obj).mo33517b());
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        Member mo33517b = mo33517b();
        AbstractC10379bz0.m10863o(mo33517b, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) mo33517b).getDeclaredAnnotations();
        return declaredAnnotations != null ? AbstractC14007yB2.m36043t(declaredAnnotations) : C12994s00.f56619a;
    }

    public final int hashCode() {
        return mo33517b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + mo33517b();
    }
}
