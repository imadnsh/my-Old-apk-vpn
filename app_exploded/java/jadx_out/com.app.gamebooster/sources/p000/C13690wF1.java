package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

/* renamed from: wF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13690wF1 extends AbstractC13527vF1 implements QA0 {

    /* renamed from: a */
    public final Method f59616a;

    public C13690wF1(Method method) {
        AbstractC10379bz0.m10865q(method, "member");
        this.f59616a = method;
    }

    @Override // p000.AbstractC13527vF1
    /* renamed from: b */
    public final Member mo33517b() {
        return this.f59616a;
    }

    /* renamed from: f */
    public final AF1 m35342f() {
        Type genericReturnType = this.f59616a.getGenericReturnType();
        AbstractC10379bz0.m10864p(genericReturnType, "getGenericReturnType(...)");
        boolean z = genericReturnType instanceof Class;
        if (z) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new C14015yF1(cls);
            }
        }
        return ((genericReturnType instanceof GenericArrayType) || (z && ((Class) genericReturnType).isArray())) ? new C11242hF1(genericReturnType) : genericReturnType instanceof WildcardType ? new DF1((WildcardType) genericReturnType) : new C12549pF1(genericReturnType);
    }

    /* renamed from: g */
    public final List m35343g() {
        Method method = this.f59616a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        AbstractC10379bz0.m10864p(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        AbstractC10379bz0.m10864p(parameterAnnotations, "getParameterAnnotations(...)");
        return m35105d(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    @Override // p000.QA0
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.f59616a.getTypeParameters();
        AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new BF1(typeVariable));
        }
        return arrayList;
    }
}
