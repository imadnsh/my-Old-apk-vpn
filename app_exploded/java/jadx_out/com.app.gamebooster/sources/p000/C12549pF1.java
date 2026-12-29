package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: pF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12549pF1 extends AF1 implements MA0 {

    /* renamed from: a */
    public final Type f54682a;

    /* renamed from: b */
    public final AbstractC12875rF1 f54683b;

    public C12549pF1(Type type) {
        AbstractC12875rF1 c12220nF1;
        AbstractC10379bz0.m10865q(type, "reflectType");
        this.f54682a = type;
        if (type instanceof Class) {
            c12220nF1 = new C12220nF1((Class) type);
        } else if (type instanceof TypeVariable) {
            c12220nF1 = new BF1((TypeVariable) type);
        } else {
            if (!(type instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + type.getClass() + "): " + type);
            }
            Type rawType = ((ParameterizedType) type).getRawType();
            AbstractC10379bz0.m10863o(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            c12220nF1 = new C12220nF1((Class) rawType);
        }
        this.f54683b = c12220nF1;
    }

    @Override // p000.AF1, p000.InterfaceC10249bA0
    /* renamed from: a */
    public final C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return null;
    }

    @Override // p000.AF1
    /* renamed from: b */
    public final Type mo133b() {
        return this.f54682a;
    }

    /* renamed from: c */
    public final ArrayList m33192c() {
        InterfaceC10249bA0 c11242hF1;
        List<Type> m11013c = AbstractC10426cF1.m11013c(this.f54682a);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m11013c, 10));
        for (Type type : m11013c) {
            AbstractC10379bz0.m10865q(type, "type");
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    c11242hF1 = new C14015yF1(cls);
                    arrayList.add(c11242hF1);
                }
            }
            c11242hF1 = ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) ? new C11242hF1(type) : type instanceof WildcardType ? new DF1((WildcardType) type) : new C12549pF1(type);
            arrayList.add(c11242hF1);
        }
        return arrayList;
    }

    /* renamed from: d */
    public final boolean m33193d() {
        Type type = this.f54682a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            AbstractC10379bz0.m10864p(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        return C12994s00.f56619a;
    }
}
