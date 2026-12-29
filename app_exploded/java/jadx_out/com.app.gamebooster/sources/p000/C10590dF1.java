package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: dF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10590dF1 extends AbstractC12875rF1 {

    /* renamed from: a */
    public final Annotation f43258a;

    public C10590dF1(Annotation annotation) {
        AbstractC10379bz0.m10865q(annotation, "annotation");
        this.f43258a = annotation;
    }

    /* renamed from: b */
    public final ArrayList m28801b() {
        Annotation annotation = this.f43258a;
        Method[] declaredMethods = AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation)).getDeclaredMethods();
        AbstractC10379bz0.m10864p(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            Object invoke = method.invoke(annotation, null);
            AbstractC10379bz0.m10864p(invoke, "invoke(...)");
            C12352o41 m32908e = C12352o41.m32908e(method.getName());
            Class<?> cls = invoke.getClass();
            List list = AbstractC10426cF1.f22345a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new C13038sF1(m32908e, (Enum) invoke) : invoke instanceof Annotation ? new C10916fF1(m32908e, (Annotation) invoke) : invoke instanceof Object[] ? new C11079gF1(m32908e, (Object[]) invoke) : invoke instanceof Class ? new C12385oF1(m32908e, (Class) invoke) : new C13364uF1(m32908e, invoke));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10590dF1) {
            return this.f43258a == ((C10590dF1) obj).f43258a;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f43258a);
    }

    public final String toString() {
        return C10590dF1.class.getName() + ": " + this.f43258a;
    }
}
