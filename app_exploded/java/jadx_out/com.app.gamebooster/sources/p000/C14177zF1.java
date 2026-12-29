package p000;

import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* renamed from: zF1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14177zF1 extends AbstractC13527vF1 {

    /* renamed from: a */
    public final Object f61724a;

    public C14177zF1(Object obj) {
        AbstractC10379bz0.m10865q(obj, "recordComponent");
        this.f61724a = obj;
    }

    @Override // p000.AbstractC13527vF1
    /* renamed from: b */
    public final Member mo33517b() {
        Object obj = this.f61724a;
        AbstractC10379bz0.m10865q(obj, "recordComponent");
        C11197gz2 c11197gz2 = AbstractC6490eM.f44035k;
        Method method = null;
        if (c11197gz2 == null) {
            Class<?> cls = obj.getClass();
            try {
                c11197gz2 = new C11197gz2(18, cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c11197gz2 = new C11197gz2(18, method, method);
            }
            AbstractC6490eM.f44035k = c11197gz2;
        }
        Method method2 = (Method) c11197gz2.f45980c;
        if (method2 != null) {
            Object invoke = method2.invoke(obj, null);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type java.lang.reflect.Method");
            method = (Method) invoke;
        }
        if (method != null) {
            return method;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    /* renamed from: f */
    public final MA0 m36300f() {
        Object obj = this.f61724a;
        AbstractC10379bz0.m10865q(obj, "recordComponent");
        C11197gz2 c11197gz2 = AbstractC6490eM.f44035k;
        Class cls = null;
        if (c11197gz2 == null) {
            Class<?> cls2 = obj.getClass();
            try {
                c11197gz2 = new C11197gz2(18, cls2.getMethod("getType", null), cls2.getMethod("getAccessor", null));
            } catch (NoSuchMethodException unused) {
                c11197gz2 = new C11197gz2(18, cls, cls);
            }
            AbstractC6490eM.f44035k = c11197gz2;
        }
        Method method = (Method) c11197gz2.f45979b;
        if (method != null) {
            Object invoke = method.invoke(obj, null);
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type java.lang.Class<*>");
            cls = (Class) invoke;
        }
        if (cls != null) {
            return new C12549pF1(cls);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
