package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MF1 extends AbstractC6490eM {

    /* renamed from: l */
    public final Method f9255l = Class.class.getMethod("isRecord", null);

    /* renamed from: m */
    public final Method f9256m = Class.class.getMethod("getRecordComponents", null);

    /* renamed from: n */
    public final Method f9257n;

    /* renamed from: o */
    public final Method f9258o;

    public MF1() {
        Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
        this.f9257n = cls.getMethod("getName", null);
        this.f9258o = cls.getMethod("getType", null);
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: G */
    public final Method mo4324G(Class cls, Field field) {
        try {
            return cls.getMethod(field.getName(), null);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: H */
    public final Constructor mo4325H(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f9256m.invoke(cls, null);
            Class<?>[] clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                clsArr[i] = (Class) this.f9258o.invoke(objArr[i], null);
            }
            return cls.getDeclaredConstructor(clsArr);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: P */
    public final String[] mo4326P(Class cls) {
        try {
            Object[] objArr = (Object[]) this.f9256m.invoke(cls, null);
            String[] strArr = new String[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                strArr[i] = (String) this.f9257n.invoke(objArr[i], null);
            }
            return strArr;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }

    @Override // p000.AbstractC6490eM
    /* renamed from: Z */
    public final boolean mo4327Z(Class cls) {
        try {
            return ((Boolean) this.f9255l.invoke(cls, null)).booleanValue();
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", e);
        }
    }
}
