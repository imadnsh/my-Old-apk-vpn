package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DF1 extends AF1 implements MA0 {

    /* renamed from: a */
    public final WildcardType f2541a;

    public DF1(WildcardType wildcardType) {
        this.f2541a = wildcardType;
    }

    @Override // p000.AF1
    /* renamed from: b */
    public final Type mo133b() {
        return this.f2541a;
    }

    /* renamed from: c */
    public final AF1 m1482c() {
        WildcardType wildcardType = this.f2541a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        if (lowerBounds.length == 1) {
            Object m32272J0 = AbstractC7626li.m32272J0(lowerBounds);
            AbstractC10379bz0.m10864p(m32272J0, "single(...)");
            Type type = (Type) m32272J0;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new C14015yF1(cls);
                }
            }
            return ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) ? new C11242hF1(type) : type instanceof WildcardType ? new DF1((WildcardType) type) : new C12549pF1(type);
        }
        if (upperBounds.length != 1) {
            return null;
        }
        Type type2 = (Type) AbstractC7626li.m32272J0(upperBounds);
        if (AbstractC10379bz0.m10859k(type2, Object.class)) {
            return null;
        }
        AbstractC10379bz0.m10862n(type2);
        boolean z2 = type2 instanceof Class;
        if (z2) {
            Class cls2 = (Class) type2;
            if (cls2.isPrimitive()) {
                return new C14015yF1(cls2);
            }
        }
        return ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) ? new C11242hF1(type2) : type2 instanceof WildcardType ? new DF1((WildcardType) type2) : new C12549pF1(type2);
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        return C12994s00.f56619a;
    }
}
