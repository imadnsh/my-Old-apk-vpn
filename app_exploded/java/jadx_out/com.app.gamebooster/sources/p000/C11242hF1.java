package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* renamed from: hF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11242hF1 extends AF1 implements MA0 {

    /* renamed from: a */
    public final Type f46195a;

    /* renamed from: b */
    public final AF1 f46196b;

    /* renamed from: c */
    public final C12994s00 f46197c;

    /* JADX WARN: Multi-variable type inference failed */
    public C11242hF1(Type type) {
        AF1 c14015yF1;
        AF1 af1;
        this.f46195a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    AbstractC10379bz0.m10864p(componentType, "getComponentType(...)");
                    c14015yF1 = componentType.isPrimitive() ? new C14015yF1(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new C11242hF1(componentType) : componentType instanceof WildcardType ? new DF1((WildcardType) componentType) : new C12549pF1(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + type.getClass() + "): " + type);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        AbstractC10379bz0.m10864p(genericComponentType, "getGenericComponentType(...)");
        boolean z = genericComponentType instanceof Class;
        if (z) {
            Class cls2 = (Class) genericComponentType;
            if (cls2.isPrimitive()) {
                af1 = new C14015yF1(cls2);
                this.f46196b = af1;
                this.f46197c = C12994s00.f56619a;
            }
        }
        c14015yF1 = ((genericComponentType instanceof GenericArrayType) || (z && ((Class) genericComponentType).isArray())) ? new C11242hF1(genericComponentType) : genericComponentType instanceof WildcardType ? new DF1((WildcardType) genericComponentType) : new C12549pF1(genericComponentType);
        af1 = c14015yF1;
        this.f46196b = af1;
        this.f46197c = C12994s00.f56619a;
    }

    @Override // p000.AF1
    /* renamed from: b */
    public final Type mo133b() {
        return this.f46195a;
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        return this.f46197c;
    }
}
