package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: hR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11266hR1 extends AbstractC10940fR1 {

    /* renamed from: b */
    public final Class f46294b;

    /* renamed from: c */
    public Object f46295c;

    public C11266hR1(Class<?> cls) {
        AbstractC10379bz0.m10865q(cls, "clazz");
        this.f46294b = cls;
    }

    @Override // p000.AbstractC10940fR1
    /* renamed from: a */
    public final Object mo29427a(C10777eR1 c10777eR1) {
        Object obj = this.f46295c;
        if (obj != null) {
            return obj;
        }
        Constructor<?>[] constructors = this.f46294b.getConstructors();
        AbstractC10379bz0.m10864p(constructors, "getConstructors(...)");
        int length = constructors.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor = constructors[i];
            AbstractC10379bz0.m10862n(constructor);
            Type[] genericParameterTypes = constructor.getGenericParameterTypes();
            AbstractC10379bz0.m10864p(genericParameterTypes, "getGenericParameterTypes(...)");
            for (Type type : genericParameterTypes) {
                if (type instanceof ParameterizedType) {
                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                    AbstractC10379bz0.m10864p(actualTypeArguments, "getActualTypeArguments(...)");
                    Type type2 = (Type) AbstractC7626li.m32304w0(actualTypeArguments);
                    if (type2 instanceof WildcardType) {
                        Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                        AbstractC10379bz0.m10864p(upperBounds, "getUpperBounds(...)");
                        Type type3 = (Type) AbstractC7626li.m32303v0(upperBounds);
                        if ((type3 instanceof Class) && !c10777eR1.m29113d((Class) type3)) {
                            PS0.m5635b("Constructor " + constructor + " could not find service: " + type3, null);
                            i++;
                        }
                    } else {
                        if (!(type2 instanceof Class)) {
                            break;
                        }
                        if (!c10777eR1.m29113d((Class) type2)) {
                            PS0.m5635b("Constructor " + constructor + " could not find service: " + type2, null);
                        }
                        i++;
                    }
                } else {
                    if (!(type instanceof Class)) {
                        PS0.m5635b("Constructor " + constructor + " could not identify param type: " + type, null);
                    } else if (!c10777eR1.m29113d((Class) type)) {
                        PS0.m5635b("Constructor " + constructor + " could not find service: " + type, null);
                    }
                    i++;
                }
            }
            ArrayList arrayList = new ArrayList();
            Type[] genericParameterTypes2 = constructor.getGenericParameterTypes();
            AbstractC10379bz0.m10864p(genericParameterTypes2, "getGenericParameterTypes(...)");
            for (Type type4 : genericParameterTypes2) {
                if (type4 instanceof ParameterizedType) {
                    Type[] actualTypeArguments2 = ((ParameterizedType) type4).getActualTypeArguments();
                    AbstractC10379bz0.m10864p(actualTypeArguments2, "getActualTypeArguments(...)");
                    Type type5 = (Type) AbstractC7626li.m32304w0(actualTypeArguments2);
                    if (type5 instanceof WildcardType) {
                        Type[] upperBounds2 = ((WildcardType) type5).getUpperBounds();
                        AbstractC10379bz0.m10864p(upperBounds2, "getUpperBounds(...)");
                        Type type6 = (Type) AbstractC7626li.m32303v0(upperBounds2);
                        if (type6 instanceof Class) {
                            arrayList.add(c10777eR1.m29111b((Class) type6));
                        } else {
                            arrayList.add(null);
                        }
                    } else if (type5 instanceof Class) {
                        arrayList.add(c10777eR1.m29111b((Class) type5));
                    } else {
                        arrayList.add(null);
                    }
                } else if (type4 instanceof Class) {
                    arrayList.add(c10777eR1.mo3855a((Class) type4));
                } else {
                    arrayList.add(null);
                }
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.f46295c = constructor.newInstance(Arrays.copyOf(array, array.length));
        }
        return this.f46295c;
    }
}
