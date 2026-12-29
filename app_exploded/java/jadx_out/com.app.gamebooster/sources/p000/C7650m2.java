package p000;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;

/* renamed from: m2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7650m2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f52031a;

    /* renamed from: b */
    public final Object f52032b;

    /* renamed from: c */
    public final Object f52033c;

    /* renamed from: d */
    public final Object f52034d;

    public /* synthetic */ C7650m2(Object obj, Object obj2, Object obj3, int i) {
        this.f52031a = i;
        this.f52032b = obj;
        this.f52033c = obj2;
        this.f52034d = obj3;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f52031a) {
            case 0:
                return new C7779o2((AbstractC7864p2) this.f52034d, (V02) this.f52032b, (V81) this.f52033c);
            case 1:
                return ((C13196tD0) ((InterfaceC9919Xl1) this.f52032b)).m34610b((ByteArrayInputStream) this.f52033c, (X40) ((C0834MR) ((AbstractC6695hS) this.f52034d).f46297b.f987a).f9349p);
            default:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) this.f52032b;
                C10423cE0 c10423cE0 = (C10423cE0) this.f52033c;
                C10913fE0 c10913fE0 = (C10913fE0) this.f52034d;
                InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
                if (!(mo1043c instanceof InterfaceC6464dx)) {
                    throw new C12554pI0("Supertype not a class: " + mo1043c);
                }
                Class m30382k = AbstractC11481il2.m30382k((InterfaceC6464dx) mo1043c);
                if (m30382k == null) {
                    throw new C12554pI0("Unsupported superclass of " + c10423cE0 + ": " + mo1043c);
                }
                Class cls = c10913fE0.f44836b;
                if (AbstractC10379bz0.m10859k(cls.getSuperclass(), m30382k)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    AbstractC10379bz0.m10862n(genericSuperclass);
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                AbstractC10379bz0.m10864p(interfaces, "getInterfaces(...)");
                int m32264B0 = AbstractC7626li.m32264B0(interfaces, m30382k);
                if (m32264B0 >= 0) {
                    Type type = cls.getGenericInterfaces()[m32264B0];
                    AbstractC10379bz0.m10862n(type);
                    return type;
                }
                throw new C12554pI0("No superclass of " + c10423cE0 + " in Java reflection for " + mo1043c);
        }
    }

    public C7650m2(AbstractC7864p2 abstractC7864p2, V02 v02, V81 v81) {
        this.f52031a = 0;
        this.f52034d = abstractC7864p2;
        this.f52032b = v02;
        this.f52033c = v81;
    }
}
