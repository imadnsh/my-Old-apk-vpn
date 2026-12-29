package p000;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* renamed from: xy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13966xy0 implements InterfaceC0059At {

    /* renamed from: a */
    public final Method f60844a;

    /* renamed from: b */
    public final List f60845b;

    /* renamed from: c */
    public final Class f60846c;

    public AbstractC13966xy0(Method method, List list) {
        this.f60844a = method;
        this.f60845b = list;
        Class<?> returnType = method.getReturnType();
        AbstractC10379bz0.m10864p(returnType, "getReturnType(...)");
        this.f60846c = returnType;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: a */
    public final List mo348a() {
        return this.f60845b;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ Member mo349b() {
        return null;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: c */
    public final boolean mo350c() {
        return false;
    }

    /* renamed from: d */
    public final void m35951d(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        if (AbstractC13032sC2.m34147A(this) == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(AbstractC13032sC2.m34147A(this));
        sb.append(" arguments, but ");
        throw new IllegalArgumentException(AbstractC0804Lz.m4590g(objArr.length, " were provided.", sb));
    }

    @Override // p000.InterfaceC0059At
    public final Type getReturnType() {
        return this.f60846c;
    }
}
