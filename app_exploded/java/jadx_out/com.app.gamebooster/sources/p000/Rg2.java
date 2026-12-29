package p000;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Rg2<T> {
    private final int hashCode;
    private final Class<? super T> rawType;
    private final Type type;

    public Rg2() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == Rg2.class) {
                Type m4042q = AbstractC0677K8.m4042q(parameterizedType.getActualTypeArguments()[0]);
                if (!Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true")) {
                    m6458b(m4042q);
                }
                this.type = m4042q;
                this.rawType = AbstractC0677K8.m4018M(m4042q);
                this.hashCode = m4042q.hashCode();
                return;
            }
        } else if (genericSuperclass == Rg2.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("type-token-raw"));
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    /* renamed from: a */
    public static boolean m6457a(Type type, ParameterizedType parameterizedType, HashMap hashMap) {
        int i;
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class m4018M = AbstractC0677K8.m4018M(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<T>>[] typeParameters = m4018M.getTypeParameters();
            for (int i2 = 0; i2 < actualTypeArguments.length; i2++) {
                Type type2 = actualTypeArguments[i2];
                TypeVariable<Class<T>> typeVariable = typeParameters[i2];
                while (type2 instanceof TypeVariable) {
                    type2 = (Type) hashMap.get(((TypeVariable) type2).getName());
                }
                hashMap.put(typeVariable.getName(), type2);
            }
            if (parameterizedType2.getRawType().equals(parameterizedType.getRawType())) {
                Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                Type[] actualTypeArguments3 = parameterizedType.getActualTypeArguments();
                for (0; i < actualTypeArguments2.length; i + 1) {
                    Type type3 = actualTypeArguments2[i];
                    Type type4 = actualTypeArguments3[i];
                    i = (type4.equals(type3) || ((type3 instanceof TypeVariable) && type4.equals(hashMap.get(((TypeVariable) type3).getName())))) ? i + 1 : 0;
                }
                return true;
            }
        }
        for (Type type5 : m4018M.getGenericInterfaces()) {
            if (m6457a(type5, parameterizedType, new HashMap(hashMap))) {
                return true;
            }
        }
        return m6457a(m4018M.getGenericSuperclass(), parameterizedType, new HashMap(hashMap));
    }

    /* renamed from: b */
    public static void m6458b(Type type) {
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + typeVariable.getName() + " declared by " + typeVariable.getGenericDeclaration() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("typetoken-type-variable"));
        }
        if (type instanceof GenericArrayType) {
            m6458b(((GenericArrayType) type).getGenericComponentType());
            return;
        }
        int i = 0;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type ownerType = parameterizedType.getOwnerType();
            if (ownerType != null) {
                m6458b(ownerType);
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            int length = actualTypeArguments.length;
            while (i < length) {
                m6458b(actualTypeArguments[i]);
                i++;
            }
            return;
        }
        if (!(type instanceof WildcardType)) {
            if (type == null) {
                throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
            }
            return;
        }
        WildcardType wildcardType = (WildcardType) type;
        for (Type type2 : wildcardType.getLowerBounds()) {
            m6458b(type2);
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        int length2 = upperBounds.length;
        while (i < length2) {
            m6458b(upperBounds[i]);
            i++;
        }
    }

    public static Rg2<?> get(Type type) {
        return new Rg2<>(type);
    }

    public static Rg2<?> getArray(Type type) {
        return new Rg2<>(new C1722a(type));
    }

    public static Rg2<?> getParameterized(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        boolean z = type instanceof Class;
        if (!z) {
            throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
        }
        Class cls = (Class) type;
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        if (typeArr.length == 0) {
            return get(cls);
        }
        if (z) {
            Class cls2 = (Class) type;
            if (!Modifier.isStatic(cls2.getModifiers()) && cls2.getDeclaringClass() != null) {
                throw new IllegalArgumentException("Raw type " + cls.getName() + " is not supported because it requires specifying an owner type");
            }
        }
        for (int i = 0; i < length; i++) {
            Type type2 = typeArr[i];
            Objects.requireNonNull(type2, "Type argument must not be null");
            Type type3 = type2;
            Class<?> m4018M = AbstractC0677K8.m4018M(type3);
            TypeVariable<Class<T>> typeVariable = typeParameters[i];
            for (Type type4 : typeVariable.getBounds()) {
                if (!AbstractC0677K8.m4018M(type4).isAssignableFrom(m4018M)) {
                    throw new IllegalArgumentException("Type argument " + type3 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                }
            }
        }
        return new Rg2<>(new C1923b(null, type, typeArr));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Rg2) && AbstractC0677K8.m4003B(this.type, ((Rg2) obj).type);
    }

    public final Class<? super T> getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Class<?> cls) {
        return isAssignableFrom((Type) cls);
    }

    public final String toString() {
        return AbstractC0677K8.m4004B0(this.type);
    }

    public static <T> Rg2<T> get(Class<T> cls) {
        return new Rg2<>(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    @Deprecated
    public boolean isAssignableFrom(Type type) {
        boolean z;
        if (type != 0) {
            if (!this.type.equals(type)) {
                Type type2 = this.type;
                if (type2 instanceof Class) {
                    return this.rawType.isAssignableFrom(AbstractC0677K8.m4018M(type));
                }
                if (type2 instanceof ParameterizedType) {
                    return m6457a(type, (ParameterizedType) type2, new HashMap());
                }
                if (!(type2 instanceof GenericArrayType)) {
                    Class[] clsArr = {Class.class, ParameterizedType.class, GenericArrayType.class};
                    StringBuilder sb = new StringBuilder("Unsupported type, expected one of: ");
                    for (int i = 0; i < 3; i++) {
                        sb.append(clsArr[i].getName());
                        sb.append(", ");
                    }
                    sb.append("but got: ");
                    sb.append(type2.getClass().getName());
                    sb.append(", for type token: ");
                    sb.append(type2.toString());
                    throw new IllegalArgumentException(sb.toString());
                }
                if (this.rawType.isAssignableFrom(AbstractC0677K8.m4018M(type))) {
                    Type genericComponentType = ((GenericArrayType) this.type).getGenericComponentType();
                    if (genericComponentType instanceof ParameterizedType) {
                        if (type instanceof GenericArrayType) {
                            type = ((GenericArrayType) type).getGenericComponentType();
                        } else if (type instanceof Class) {
                            type = (Class) type;
                            while (type.isArray()) {
                                type = type.getComponentType();
                            }
                        }
                        z = m6457a(type, (ParameterizedType) genericComponentType, new HashMap());
                    } else {
                        z = true;
                    }
                    if (z) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public Rg2(Type type) {
        Objects.requireNonNull(type);
        Type m4042q = AbstractC0677K8.m4042q(type);
        this.type = m4042q;
        this.rawType = AbstractC0677K8.m4018M(m4042q);
        this.hashCode = m4042q.hashCode();
    }

    @Deprecated
    public boolean isAssignableFrom(Rg2<?> rg2) {
        return isAssignableFrom(rg2.getType());
    }
}
