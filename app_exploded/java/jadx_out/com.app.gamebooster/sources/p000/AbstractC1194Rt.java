package p000;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Rt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1194Rt implements InterfaceC0059At {

    /* renamed from: a */
    public final Member f13420a;

    /* renamed from: b */
    public final Type f13421b;

    /* renamed from: c */
    public final Class f13422c;

    /* renamed from: d */
    public final List f13423d;

    public AbstractC1194Rt(Member member, Type type, Class cls, Type[] typeArr) {
        List m32278P0;
        this.f13420a = member;
        this.f13421b = type;
        this.f13422c = cls;
        if (cls != null) {
            EH0 eh0 = new EH0(2);
            eh0.m1848a(cls);
            eh0.m1849b(typeArr);
            ArrayList arrayList = eh0.f3269a;
            m32278P0 = Uv2.m7484S(arrayList.toArray(new Type[arrayList.size()]));
        } else {
            m32278P0 = AbstractC7626li.m32278P0(typeArr);
        }
        this.f13423d = m32278P0;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: a */
    public final List mo348a() {
        return this.f13423d;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: b */
    public final Member mo349b() {
        return this.f13420a;
    }

    @Override // p000.InterfaceC0059At
    /* renamed from: c */
    public final boolean mo350c() {
        return false;
    }

    /* renamed from: d */
    public void mo2436d(Object[] objArr) {
        AbstractC10379bz0.m10865q(objArr, "args");
        if (AbstractC13032sC2.m34147A(this) == objArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Callable expects ");
        sb.append(AbstractC13032sC2.m34147A(this));
        sb.append(" arguments, but ");
        throw new IllegalArgumentException(AbstractC0804Lz.m4590g(objArr.length, " were provided.", sb));
    }

    /* renamed from: e */
    public final void m6487e(Object obj) {
        if (obj == null || !this.f13420a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // p000.InterfaceC0059At
    public final Type getReturnType() {
        return this.f13421b;
    }
}
